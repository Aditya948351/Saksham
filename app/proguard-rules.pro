# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# Jetpack Compose rules
-keepclassmembers class androidx.compose.runtime.internal.ComposableLambda {
    <methods>;
}
-keepclassmembers class androidx.compose.runtime.internal.ComposableLambdaImpl {
    <methods>;
}
-keepclassmembers class androidx.compose.runtime.Composer {
    <methods>;
}
-keepclassmembers class androidx.compose.runtime.Recomposer {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.Composer {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.Recomposer {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.snapshots.Snapshot {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.State {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.snapshots.MutableSnapshot {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.snapshots.SnapshotIdSet {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.snapshots.SnapshotMutationPolicy {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.runtime.tooling.InspectionTables {
    <methods>;
}
-keepclassmembers class * implements androidx.compose.ui.tooling.preview.PreviewParameterProvider {
    <methods>;
}

# Lottie rules
-keep class com.airbnb.lottie.** { *; }

# Navigation rules
-keep public class * extends androidx.navigation.NavType
-keep public class * implements androidx.navigation.NavArgument$Creator

# Okio / javax.annotation rules
-dontwarn javax.annotation.**
-dontwarn okio.**
