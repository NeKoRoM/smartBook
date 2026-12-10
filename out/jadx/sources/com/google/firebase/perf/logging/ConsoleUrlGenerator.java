package com.google.firebase.perf.logging;

/* JADX INFO: loaded from: classes4.dex */
public final class ConsoleUrlGenerator {
    /* JADX INFO: renamed from: a */
    public static String m85781a(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/DURATION_TRACE/%s?utm_source=%s&utm_medium=%s", m85784d(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    /* JADX INFO: renamed from: b */
    public static String m85782b(String str, String str2) {
        return String.format("%s/trends?utm_source=%s&utm_medium=%s", m85784d(str, str2), "perf-android-sdk", "android-ide");
    }

    /* JADX INFO: renamed from: c */
    public static String m85783c(String str, String str2, String str3) {
        return String.format("%s/troubleshooting/trace/SCREEN_TRACE/%s?utm_source=%s&utm_medium=%s", m85784d(str, str2), str3, "perf-android-sdk", "android-ide");
    }

    /* JADX INFO: renamed from: d */
    private static String m85784d(String str, String str2) {
        return String.format("%s/project/%s/performance/app/android:%s", "https://console.firebase.google.com", str, str2);
    }
}
