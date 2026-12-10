package com.bykv.p040vk.openvk.preload.geckox.logger;

/* JADX INFO: loaded from: classes12.dex */
public class GeckoLogger {
    private static boolean DEBUG;
    private static Logger sLogger = new DefaultLogger();

    /* JADX INFO: renamed from: d */
    public static void m56087d(String str, Object... objArr) {
        Logger logger;
        if (!DEBUG || (logger = sLogger) == null) {
            return;
        }
        logger.mo56083d(str, objArr);
    }

    public static void disable() {
        DEBUG = false;
    }

    /* JADX INFO: renamed from: e */
    public static void m56088e(String str, String str2, Throwable th) {
        Logger logger;
        if (!DEBUG || (logger = sLogger) == null) {
            return;
        }
        logger.mo56084e(str, str2, th);
    }

    public static void enable() {
        DEBUG = true;
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public static void redirect(Logger logger) {
        sLogger = logger;
    }

    /* JADX INFO: renamed from: w */
    public static void m56089w(String str, String str2) {
        Logger logger;
        if (!DEBUG || (logger = sLogger) == null) {
            return;
        }
        logger.mo56085w(str, str2);
    }

    /* JADX INFO: renamed from: w */
    public static void m56090w(String str, String str2, Throwable th) {
        Logger logger;
        if (!DEBUG || (logger = sLogger) == null) {
            return;
        }
        logger.mo56086w(str, str2, th);
    }
}
