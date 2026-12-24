# BYD Lite 2.0 未启用 minify；此文件为后续启用时预留。

# 反射/序列化相关（启用 minify 前必须整理）
-keepattributes Signature, *Annotation*, InnerClasses, EnclosingMethod

# 外部调用入口（ContentProvider / Service / Activity 通过组件名调用）
-keep class com.byd.lite.RemoteControlProvider { *; }
-keep class com.byd.lite.RemoteControlService { *; }
-keep class com.byd.lite.RemoteControlActivity { *; }
-keep class com.byd.lite.InternalControlReceiver { *; }

# 小组件与磁贴通过 manifest 组件名加载
-keep class com.byd.lite.widget.** { *; }
-keep class com.byd.lite.qs.** { *; }
-keep class com.byd.lite.charge.** { *; }
-keep class com.byd.lite.ui.ac.** { *; }
