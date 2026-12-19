# 青柠音乐 · QingNing Music

[![GitHub Release](https://img.shields.io/github/v/release/ziyang89/QingningMusic?label=release)](https://github.com/ziyang89/QingningMusic/releases)
[![Downloads](https://img.shields.io/github/downloads/ziyang89/QingningMusic/total)](https://github.com/ziyang89/QingningMusic/releases)
[![License: CC BY-SA 4.0](https://img.shields.io/badge/License-CC%20BY--SA%204.0-lightgrey.svg)](https://creativecommons.org/licenses/by-sa/4.0/)
[![Platform](https://img.shields.io/badge/Platform-Android%205.0%2B%20%7C%20TV%20%7C%20Car%20%7C%20Tablet-3DDC84?logo=android&logoColor=white)](https://github.com/ziyang89/QingningMusic/releases)
[![Kotlin](https://img.shields.io/badge/Kotlin-2.0.21-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-1.7-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![GitHub stars](https://img.shields.io/github/stars/ziyang89/QingningMusic?style=social)](https://github.com/ziyang89/QingningMusic)

一款连接你的**飞牛 NAS** 的本地音乐播放器，把整曲库搬上大屏。同一套曲库、同一套推荐与歌词，提供**车机版**、**TV 版**（含老电视兼容版）与**平板 HD 版**三类独立应用，各自针对屏幕与操作方式深度适配。

- **车机版**：横屏大按钮、方向盘按键、驾驶模式，行驶中也能盲操
- **TV 版**：遥控器操作、顶栏导航 + 左侧播放侧、播放页即歌词页，客厅大屏沉浸听歌
- **平板 HD 版**：大屏平板专属，横屏顶栏导航 + 左侧播放侧；点歌词或封面进入沉浸歌词页（7 行大字歌词 + CD 转盘封面）

各版本共用同一个账号、同一套 NAS 曲库，收藏与播放记录各自保存在本机，互不干扰。

---

## 下载安装

| 版本 | 适用设备 | 安装包 |
| --- | --- | --- |
| **车机版** | 安卓车机 / 平板（横屏，Android 7.0+，建议 1280×720+） | [`QingNingMusic-Car-0.9.28.apk`](car/QingNingMusic-Car-0.9.28.apk) |
| **TV 版** | 安卓电视 / 电视盒子（遥控器，1080p，Android 7.0+） | [`QingNingMusic-TV-1.7.1.apk`](tv/QingNingMusic-TV-1.7.1.apk) |
| **TV 兼容版** | 老款安卓电视（Android 5.0–6.0，如小米电视 4X） | [`QingNingMusic-TV-1.7.1-legacy.apk`](tv/QingNingMusic-TV-1.7.1-legacy.apk) |
| **平板 HD 版** | 安卓平板（Android 7.0+，横屏大屏，如 2560×1600） | [`QingNingMusic-HD-1.0.1.apk`](pad/QingNingMusic-HD-1.0.1.apk) |

全部安装包也同步发布在 [Releases](https://github.com/ziyang89/QingningMusic/releases) 页面的合集里。

首次打开填入飞牛 NAS 地址和账号即可（支持扫码登录）。Android 13 及以上会请求通知权限，车机版点「始终允许」——车机媒体中心需要它才能显示曲目信息。

---

## 车机版

一款为**安卓车机 / 平板**设计的本地音乐播放器：连接飞牛 NAS，把整曲库搬上车，支持歌词、封面、方向盘按键和驾驶模式。界面为横屏大按钮设计，戴手套或行驶中也能盲操。

![车机版首页](car/screenshots/v915-home.png)

**主要功能**

- **连接飞牛 NAS**：曲目、歌手、专辑、歌词、封面全部直连读取，不经过任何第三方服务器
- **全库随机播放**：打开即播，每次随机洗牌
- **For You 推荐**：根据收藏和播放记录自动推荐，首页卡片实时跟随正在听的歌
- **滚动歌词**：原文 + 译文双行显示，当前行高亮居中
- **封面在线补全**：NAS 里没有封面的歌自动从公开接口补上并缓存
- **分类播放**：首页「全部歌曲 / 最近添加 / 收藏」三张卡片，点封面直接播整类
- **驾驶模式**：大字号歌词 + 专辑封面，行驶时一眼看清
- **方向盘按键**：播放 / 暂停 / 上一首 / 下一首 / 停止全部可用
- **后台不换歌**：退到桌面、息屏再回来，还在放同一首
- **本地缓存**：听过的歌自动缓存，断网也能继续放
- **歌曲信息面板**：格式、码率、采样率、位深、声道、文件大小一目了然

**车机适配**：固定横屏，适配 1280×720 等常见车机分辨率，大按钮触控区；支持纯方向盘操作；标准媒体通知，车机媒体中心 / 仪表盘可读取曲目信息；媒体键与系统媒体控制走同一条链路，息屏、后台都不断线。

| 播放页 | 驾驶模式 |
| --- | --- |
| ![播放页](car/screenshots/v917-player-normal2.png) | ![驾驶模式](car/screenshots/v914-driving.png) |

| 设置 | 播放队列 |
| --- | --- |
| ![设置](car/screenshots/v918-settings.png) | ![队列](car/screenshots/v914-queue.png) |

源码见 [`source/car-app`](source/car-app)。

---

## TV 版

一款为**安卓电视 / 电视盒子**设计的本地音乐播放器，采用遥控器操作与沉浸式大屏布局：顶栏导航 + 左侧常驻播放侧，播放页即歌词页。

![TV 版首页](tv/screenshots/v170-home.png)

**主要功能**

- **遥控器全操作**：焦点清晰、方向键导航，纯遥控即可完成选歌、切歌、调队列
- **顶栏导航 + 左侧播放侧**：上方「推荐 / 音乐库」切换，左侧常驻封面、歌名、收藏与传输键
- **播放页即歌词页**：进入播放页满屏歌词，停留 15 秒无操作控件自动隐藏，变 7 行沉浸滚动歌词
- **连续形变动画**：控件收拢与歌词展开平滑过渡，不生硬
- **为你推荐自动轮播**：首页大卡每 10 秒自动切一首，随时预览推荐
- **滚动歌词 + 译文**：原文与译文双行完整显示，当前行高亮居中
- **九宫格搜索**：遥控器数字键首字母搜索，`zjl → 周杰伦`
- **播放队列**：播放页一键调出队列，焦点定位当前曲
- **返回键分层**：非首页先回首页，首页再按退出桌面；播放页内先唤回控件再退出

| 播放页（歌词） | 音乐库 |
| --- | --- |
| ![播放页](tv/screenshots/v170-player.png) | ![音乐库](tv/screenshots/v170-library.png) |

| 沉浸歌词 | 播放队列 |
| --- | --- |
| ![沉浸歌词](tv/screenshots/v170-lyrics.png) | ![队列](tv/screenshots/v170-queue.png) |

| 九宫格搜索 | 设置 |
| --- | --- |
| ![搜索](tv/screenshots/v170-search.png) | ![设置](tv/screenshots/v170-settings.png) |

**老电视兼容版**：Android 5.0–6.0 的老款电视（如小米电视 4X 的 Android 6.0.1）请下载 `QingNingMusic-TV-1.7.1-legacy.apk` —— 与 TV 版同包名、同签名、同功能，最低系统降到 Android 5.0，可直接覆盖安装。

源码见 [`source/tv-app`](source/tv-app)；老电视兼容版（minSdk 21）源码见 [`source/tv-app-legacy`](source/tv-app-legacy)，与主版本同包名同签名，可直接覆盖安装。

---

## 平板 HD 版

一款为**大屏平板**设计的本地音乐播放器：横屏顶栏导航 + 左侧常驻播放侧 + 右侧内容区；播放页点歌词或封面即可进入**沉浸歌词页**——7 行大字号滚动歌词（原文 + 译文）配右侧类 CD 转盘封面缓慢旋转，播放时转、暂停即停。

![平板版首页](pad/screenshots/v100-home.png)

**主要功能**

- **横屏大屏布局**：顶栏「推荐 / 音乐库」切换，左侧常驻封面、歌名、收藏与传输键，右侧内容区
- **沉浸歌词页**：播放页点歌词或封面进入；歌名/歌手在歌词上方，7 行大字号滚动歌词（原文 + 译文），右侧 CD 转盘封面 12 秒一圈缓慢旋转，暂停即停
- **过渡动画**：播放页 ↔ 沉浸歌词页为缩放盖页动画，不闪首页、不穿透底层列表
- **外文歌歌词**：日文/英文歌原文 + 中文译文双行完整显示，行内译文与同时间戳译文行都能识别
- **推荐与播放**：For You 推荐、全库随机播放、播放模式切换、播放队列
- **搜索**：按歌名 / 歌手即时过滤，支持按歌手浏览
- **封面与缓存**：NAS 缺封面时在线补全并缓存；歌曲信息面板展示格式 / 码率 / 采样率 / 位深 / 声道 / 文件大小；听过的歌可本地缓存

| 播放页（歌词） | 沉浸歌词页 |
| --- | --- |
| ![播放页](pad/screenshots/v100-player.png) | ![沉浸歌词](pad/screenshots/v100-lyrics.png) |

| 音乐库 | 设置 |
| --- | --- |
| ![音乐库](pad/screenshots/v100-library.png) | ![设置](pad/screenshots/v100-settings.png) |

| 搜索 |
| --- |
| ![搜索](pad/screenshots/v100-search.png) |

源码见 [`source/pad-app`](source/pad-app)。

---

## 推荐算法（各版本共用）

完全在本地用规则打分，不联网、不做训练、不依赖协同过滤，每次生成 30 首：

- **信号**：本地播放记录（7 天半衰期时间衰减 + 次数开平方，防刷榜）、收藏（权重最高）、最近会话、服务端播放历史
- **打分**：`0.55·偏好 + 0.10·会话 + 0.15·新鲜度 + 0.20·探索`，歌手/曲风按 IDF 折扣，避免常见歌手霸榜
- **探索**：UCB1 归一化 + 随机抖动，没听过的歌也有机会出现，「换一批」每次都有变化
- **过滤**：已收藏、2 小时内听过、同曲不同版本去重
- **多样性重排**：MMR（λ=0.62）逐首贪心挑选，同一歌手最多 3 首

---

## 说明

- 应用不收集任何数据，所有内容只在你自己的飞牛 NAS 和本机之间传输
- 歌词 / 封面补全使用公开接口，仅在 NAS 缺失时触发，结果只缓存在本机
- 需要安卓 7.0 及以上（TV 兼容版支持 Android 5.0+）
- 发布安装包均使用正式发布证书签名（v1 + v2 双签），首次从旧版（debug 签名）升级需先卸载旧版

---

## 源码与开源

四个版本源码均已开源，许可协议为 **CC BY-SA 4.0**（知识共享 署名-相同方式共享 4.0 国际，允许商业使用）：

- 车机版：[`source/car-app`](source/car-app)
- TV 版：[`source/tv-app`](source/tv-app)
- TV 兼容版：[`source/tv-app-legacy`](source/tv-app-legacy)
- 平板 HD 版：[`source/pad-app`](source/pad-app)

用 Android Studio 打开对应目录即可编译。需自备 Android SDK，并新建 `local.properties` 指向 SDK 路径。

**许可要点（CC BY-SA 4.0）** · Copyright (c) 2026 ziyang89（青柠音乐）：

- **署名（BY）**：使用时必须显著标注原作者「青柠音乐 / ziyang89」并保留版权声明；任何改版、二开、二次分发或衍生作品，必须在其分发物中注明「基于青柠音乐（作者 ziyang89）修改」或同等含义的署名说明，不得删除或掩盖原作者署名
- **允许商业使用**：可将本软件及其衍生作品用于商业目的
- **相同方式共享（SA）**：基于本软件修改、改编或再创作的作品，必须以相同的 CC BY-SA 4.0 协议发布

完整条款见 [LICENSE](LICENSE) 或 [知识共享官方文本](https://creativecommons.org/licenses/by-sa/4.0/legalcode.zh-hans)。

---

## 音乐版权与品牌声明

- **音乐版权**：本软件只是本地音乐播放器，不提供、不托管、不分发任何音乐作品；曲库来自用户自己的 NAS，音乐作品著作权归各权利人所有。NAS 缺失时在线补全的封面 / 歌词仅供个人欣赏，权利归原作者；用户应确保音源来源合法
- **品牌说明**：「青柠音乐 / QingNing Music」为个人开发者 ziyang89 独立发起的开源项目，与腾讯音乐娱乐集团、QQ 音乐、网易云音乐、酷狗音乐、Apple Music 等任何音乐平台及公司无关，未获授权、赞助或背书；文档中提及的第三方名称与商标（飞牛 fnOS、Android、HarmonyOS 等）归各自权利人所有
- **免责**：软件按「原样」提供，不附带任何明示或默示担保；因第三方接口、服务变化导致的不可用不承担责任

完整声明见 [NOTICE.md](NOTICE.md)。

---

## 版本记录

**车机版**
- **0.9.28**：改用正式发布签名（v1 + v2 双签），功能同 0.9.27
- **0.9.27**：全面优化内存与性能，切歌、滚动歌词更流畅，冷启动更快
- **0.9.25**：驾驶模式封面放大，去掉中心孔
- **0.9.22**：播放页左右留白加大，进度条更紧凑
- **0.9.20**：媒体通知增强，车机媒体中心 / 仪表可读取曲目信息
- **0.9.19**：播放页封面与时长行对齐
- **0.9.18**：取消全屏选项（固定显示系统栏），歌词 3 行半、控件上移
- **0.9.17**：修复矮屏播放页底部控件缩小的问题
- **0.9.16**：启动秒开（本地曲库快照）、降低内存占用与卡顿
- **0.9.15**：三宫格播放键、音乐库「播放全部」
- **0.9.14**：代码精简
- **0.9.13**：驾驶态时间 + 音量条居中
- **0.9.12**：退后台不换歌、清除缓存、右上角时间胶囊
- **0.9.11**：更名为青柠音乐

**TV 版**
- **1.7.1-legacy**：兼容版（minSdk 21，Android 5.0–6.0 老电视可装，如小米电视 4X 的 Android 6.0.1）；版本号与 1.7.1 相同，功能一致，同包名同签名可覆盖安装
- **1.7.1**：改用正式发布签名（v1 + v2 双签），兼容只认 v1 签名的旧版小米电视固件；功能同 1.7.0
- **1.7.0**：返回键分层（非首页先回首页）、首页推荐自动轮播、设置页文案精简、移除音效
- **1.6.x**：播放页控件隐藏变歌词页、歌词译文完整显示、队列页抖动修复、搜索页精简

**平板 HD 版**
- **1.0.1**：改用正式发布签名（v1 + v2 双签），功能同 1.0.0
- **1.0.0**：平板 HD 版首发 —— 沉浸歌词页（CD 转盘封面）、点歌词或封面进入、外文歌译文完整显示、播放页与歌词页缩放过渡
