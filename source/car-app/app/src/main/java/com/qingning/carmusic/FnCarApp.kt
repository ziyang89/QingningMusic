package com.qingning.carmusic

import android.app.Application
import android.graphics.Bitmap
import coil.Coil
import coil.ImageLoader
import coil.memory.MemoryCache
import com.qingning.carmusic.data.AudioCache
import com.qingning.carmusic.data.LibraryRepository
import com.qingning.carmusic.data.Net
import com.qingning.carmusic.data.OnlineAssets
import com.qingning.carmusic.playback.SoundEffects
import com.qingning.carmusic.update.AppUpdater

class FnCarApp : Application() {
    override fun onCreate() {
        super.onCreate()
        LibraryRepository.init(this)
        AudioCache.init(this)
        OnlineAssets.init(this)
        // 启动静默检查一次更新（24h 节流、失败无感），结果进设置页「应用更新」行
        AppUpdater.autoCheck(this)
        SoundEffects.init(this)
        // 封面走同一个自签容忍的 client，否则 NAS 的 https 封面会全部加载失败。
        // 内存：封面没有透明通道，RGB_565 比默认 ARGB_8888 少占一半位图内存；
        // 位图缓存从默认「堆的 25%」压到 8%，车机小内存上不会因为一堆封面把进程撑大/被系统杀掉。
        Coil.setImageLoader(
            ImageLoader.Builder(this)
                .okHttpClient(Net.insecureClient)
                .crossfade(180)
                .bitmapConfig(Bitmap.Config.RGB_565)
                .allowRgb565(true)
                .memoryCache {
                    MemoryCache.Builder(this)
                        .maxSizePercent(0.08)
                        .build()
                }
                .build()
        )
    }
}
