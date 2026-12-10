package com.airbnb.lottie.utils;

import com.airbnb.lottie.LottieLogger;

/* JADX INFO: loaded from: classes8.dex */
public class Logger {

    /* JADX INFO: renamed from: a */
    private static LottieLogger f51804a = new LogcatLogger();

    /* JADX INFO: renamed from: a */
    public static void m44307a(String str) {
        f51804a.mo43768b(str);
    }

    /* JADX INFO: renamed from: b */
    public static void m44308b(String str, Throwable th) {
        f51804a.mo43767a(str, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m44309c(String str) {
        f51804a.mo43769c(str);
    }

    /* JADX INFO: renamed from: d */
    public static void m44310d(String str, Throwable th) {
        f51804a.mo43770d(str, th);
    }
}
