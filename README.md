# 儿童积分兑换（Android）

我已根据你之前给出的需求，从头补全并实现了一个可导入 Android Studio 的等价项目。

## 已实现需求
- 4 个积分档位：`30 / 50 / 100 / 200`
- 每个档位 20 个奖品（共 80 个）
- 点击「立即兑换」可登记，再点一次可「取消兑换」
- 竖屏手机界面，列表展示

## 项目结构
- `app/src/main/java/com/example/ertongjifen/MainActivity.kt`：主界面逻辑、档位筛选、兑换状态切换
- `app/src/main/java/com/example/ertongjifen/PrizeAdapter.kt`：奖品列表适配器
- `app/src/main/java/com/example/ertongjifen/Prize.kt`：奖品数据结构
- `app/src/main/res/layout/activity_main.xml`：主页面布局
- `app/src/main/res/layout/item_prize.xml`：单个奖品条目布局

## 本地打包 APK（推荐）
> 你本地有 Android Studio + Android SDK 时可直接打包。

1. 用 Android Studio 打开本仓库根目录
2. 等待 Gradle Sync 完成
3. 执行菜单：`Build > Build APK(s)`
4. 产物默认在：
   `app/build/outputs/apk/debug/app-debug.apk`

## 命令行构建（有 Android SDK 时）
```bash
gradle assembleDebug
```

## 说明
当前这个在线环境缺少 Android SDK，且无法拉取完整 Android 构建依赖，因此我不能在此环境直接产出可安装 APK 文件；但源码已经补全，你在本地可直接构建。
