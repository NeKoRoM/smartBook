package com.unity3d.scar.adapter.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes7.dex */
public class Utils {
    /* JADX INFO: renamed from: a */
    public static void m119761a(Runnable runnable) {
        m119762b(runnable, 0L);
    }

    /* JADX INFO: renamed from: b */
    public static void m119762b(Runnable runnable, long j3) {
        new Handler(Looper.getMainLooper()).postDelayed(runnable, j3);
    }
}
