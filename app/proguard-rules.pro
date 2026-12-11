# Intentionally minimal for v1. Room schema classes and kotlinx.serialization
# generated code are kept through regular references.

# Enum constant names are persisted in DataStore and intent extras
# (ThemeMode, ArabicFontFamily, RepeatableReminderPattern, ReminderKind, ... all in
# core.model), so they must survive obfuscation.
-keepclassmembers enum com.yasir.hisnalmuslim.core.model.** {
    <fields>;
}

# Glance renders widgets through WorkManager, which instantiates input mergers and workers
# reflectively. Without these, R8 strips the constructors and release widgets never load
# ("OverwritingInputMerger has no zero argument constructor").
-keep class * extends androidx.work.InputMerger {
    public <init>();
}
-keep class * extends androidx.work.ListenableWorker {
    public <init>(android.content.Context, androidx.work.WorkerParameters);
}
