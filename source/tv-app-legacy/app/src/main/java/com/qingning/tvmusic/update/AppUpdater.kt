package com.qingning.tvmusic.update

import android.content.Context
import android.content.Intent
import android.content.pm.PackageInfo
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.FileProvider
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONObject
import java.io.File
import java.util.concurrent.TimeUnit

/**
 * 应用内更新（走 GitHub Release 合集，不走 GitHub API）：
 *
 *  1. 检查：GET versions.json → 取本通道的 versionCode，与本机比
 *  2. 下载：GET <asset> → filesDir/update/<asset>（带进度）
 *  3. 安装：FileProvider 暴露 apk → ACTION_VIEW 拉起系统安装器；Android 8+ 先引导「允许安装未知来源应用」
 *
 * 网络：国内直连 github.com 的 443 经常超时，所以按 [BASES] 顺序回退：
 *   ① GitHub 直连（境外/有代理最快） ② gh-proxy 镜像（国内实测可达）
 * 检查成功后记住可用源，下载复用同一源；全部失败则报错。直链始终指向 latest，无需鉴权、不计 API 配额。
 */
object AppUpdater {
    private val BASES: List<String> = listOf(
        "https://github.com/ziyang89/QingningMusic/releases/latest/download/",
        "https://gh-proxy.com/https://github.com/ziyang89/QingningMusic/releases/latest/download/",
    )
    private const val VERSIONS_FILE = "versions.json"

    /** versions.json 里本包对应的键：TV 主版 = "tv"；TV 兼容版工程改成 "tvLegacy" */
    private const val CHANNEL = "tvLegacy"

    enum class Phase { IDLE, CHECKING, UP_TO_DATE, AVAILABLE, DOWNLOADING, READY, ERROR }

    data class State(
        val phase: Phase = Phase.IDLE,
        val latestVersion: String = "",
        val asset: String = "",
        val progress: Int = -1,
        val message: String = "",
        val apkPath: String = "",
    )

    var state by mutableStateOf(State())
        private set

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val client = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(12, TimeUnit.SECONDS)
        .build()

    private var busy = false
    private var activeBase: String = BASES[0]

    private class Latest(val versionCode: Long, val versionName: String, val asset: String)

    fun currentVersionName(ctx: Context): String = versionInfo(ctx).second

    private fun versionInfo(ctx: Context): Pair<Long, String> {
        return try {
            val pi: PackageInfo = ctx.packageManager.getPackageInfo(ctx.packageName, 0)
            val code = if (Build.VERSION.SDK_INT >= 28) {
                pi.longVersionCode
            } else {
                @Suppress("DEPRECATION")
                pi.versionCode.toLong()
            }
            code to (pi.versionName ?: "")
        } catch (e: Exception) {
            0L to ""
        }
    }

    /** 启动时静默检查：24 小时内只查一次；失败不留痕（保持 IDLE），不打扰播放 */
    fun autoCheck(ctx: Context) {
        val app = ctx.applicationContext
        val sp = app.getSharedPreferences("qn_update", Context.MODE_PRIVATE)
        val now = System.currentTimeMillis()
        if (now - sp.getLong("last_auto", 0L) < 24L * 3600 * 1000) {
            return
        }
        sp.edit().putLong("last_auto", now).apply()
        check(app, silent = true)
    }

    fun check(ctx: Context, silent: Boolean = false) {
        if (busy || state.phase == Phase.DOWNLOADING) {
            return
        }
        busy = true
        val app = ctx.applicationContext
        if (!silent) {
            state = State(phase = Phase.CHECKING)
        }
        scope.launch {
            try {
                val latest = withContext(Dispatchers.IO) { fetchLatest() }
                val (code, name) = withContext(Dispatchers.IO) { versionInfo(app) }
                state = if (latest.versionCode > code) {
                    State(phase = Phase.AVAILABLE, latestVersion = latest.versionName, asset = latest.asset)
                } else if (silent) {
                    State()
                } else {
                    State(phase = Phase.UP_TO_DATE, latestVersion = name)
                }
            } catch (e: Exception) {
                state = if (silent) {
                    State()
                } else {
                    State(phase = Phase.ERROR, message = e.message ?: "网络异常")
                }
            } finally {
                busy = false
            }
        }
    }

    /** 依次尝试各个源，成功即记住 [activeBase] */
    private fun fetchLatest(): Latest {
        var lastErr: Exception? = null
        val order = listOf(activeBase) + BASES.filter { it != activeBase }
        for (base in order) {
            try {
                val req = Request.Builder().url(base + VERSIONS_FILE).build()
                client.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) {
                        throw IllegalStateException("HTTP ${resp.code}")
                    }
                    val text = resp.body?.string() ?: throw IllegalStateException("空响应")
                    val obj = JSONObject(text).optJSONObject(CHANNEL)
                        ?: throw IllegalStateException("版本信息缺失")
                    activeBase = base
                    return Latest(
                        versionCode = obj.optLong("versionCode", 0L),
                        versionName = obj.optString("versionName", ""),
                        asset = obj.optString("asset", ""),
                    )
                }
            } catch (e: Exception) {
                lastErr = e
            }
        }
        throw lastErr ?: IllegalStateException("网络异常")
    }

    fun download(ctx: Context) {
        if (state.phase != Phase.AVAILABLE || state.asset.isEmpty()) {
            return
        }
        val app = ctx.applicationContext
        val asset = state.asset
        val version = state.latestVersion
        state = state.copy(phase = Phase.DOWNLOADING, progress = 0, message = "")
        scope.launch {
            try {
                val target = withContext(Dispatchers.IO) { downloadApk(app, asset, version) }
                state = State(
                    phase = Phase.READY,
                    latestVersion = version,
                    asset = asset,
                    progress = 100,
                    apkPath = target,
                )
            } catch (e: Exception) {
                state = state.copy(
                    phase = Phase.ERROR,
                    progress = -1,
                    message = e.message ?: "下载失败",
                )
            }
        }
    }

    /** 下载安装包：从记住的源开始，失败换下一个源重试 */
    private fun downloadApk(app: Context, asset: String, version: String): String {
        val dir = File(app.filesDir, "update")
        if (!dir.exists()) {
            dir.mkdirs()
        }
        val tmp = File(dir, "$asset.part")
        val dst = File(dir, asset)
        var lastErr: Exception? = null
        val order = listOf(activeBase) + BASES.filter { it != activeBase }
        for (base in order) {
            try {
                val req = Request.Builder().url(base + asset).build()
                client.newCall(req).execute().use { resp ->
                    if (!resp.isSuccessful) {
                        throw IllegalStateException("HTTP ${resp.code}")
                    }
                    val body = resp.body ?: throw IllegalStateException("空响应")
                    val total = body.contentLength()
                    body.byteStream().use { input ->
                        tmp.outputStream().use { out ->
                            val buf = ByteArray(64 * 1024)
                            var read = 0L
                            var lastPct = -1
                            while (true) {
                                val n = input.read(buf)
                                if (n <= 0) {
                                    break
                                }
                                out.write(buf, 0, n)
                                read += n
                                if (total > 0) {
                                    val pct = ((read * 100) / total).toInt().coerceIn(0, 100)
                                    if (pct != lastPct) {
                                        lastPct = pct
                                        onProgress(version, pct)
                                    }
                                }
                            }
                        }
                    }
                }
                if (tmp.length() <= 0L) {
                    tmp.delete()
                    throw IllegalStateException("下载内容为空")
                }
                if (dst.exists()) {
                    dst.delete()
                }
                if (!tmp.renameTo(dst)) {
                    throw IllegalStateException("保存安装包失败")
                }
                activeBase = base
                return dst.absolutePath
            } catch (e: Exception) {
                lastErr = e
                tmp.delete()
            }
        }
        throw lastErr ?: IllegalStateException("下载失败")
    }

    private fun onProgress(version: String, pct: Int) {
        scope.launch {
            if (state.phase == Phase.DOWNLOADING) {
                state = state.copy(latestVersion = version, progress = pct)
            }
        }
    }

    /** 拉起系统安装器；Android 8+ 未授权「安装未知应用」时先跳到授权页 */
    fun install(ctx: Context) {
        if (state.phase != Phase.READY || state.apkPath.isEmpty()) {
            return
        }
        val file = File(state.apkPath)
        if (!file.exists()) {
            state = state.copy(phase = Phase.ERROR, message = "安装包不存在，请重新下载")
            return
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && !ctx.packageManager.canRequestPackageInstalls()) {
            try {
                val intent = Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:${ctx.packageName}"),
                )
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                ctx.startActivity(intent)
                state = state.copy(message = "请开启「允许安装未知应用」，返回后再点一次安装")
            } catch (e: Exception) {
                state = state.copy(phase = Phase.ERROR, message = "无法打开安装权限设置")
            }
            return
        }
        try {
            val uri = FileProvider.getUriForFile(ctx, "${ctx.packageName}.fileprovider", file)
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, "application/vnd.android.package-archive")
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            ctx.startActivity(intent)
        } catch (e: Exception) {
            state = state.copy(phase = Phase.ERROR, message = "无法调起安装器：${e.message}")
        }
    }

    /** 调试/测试用：清掉已下载包与状态 */
    fun resetDownload(ctx: Context) {
        try {
            File(ctx.filesDir, "update").listFiles()?.forEach { it.delete() }
        } catch (e: Exception) {
            // ignore
        }
        if (state.phase == Phase.READY || state.phase == Phase.ERROR) {
            state = State()
        }
    }
}
