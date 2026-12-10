package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class DSW {
    private static volatile Handler YFl;

    /* JADX INFO: renamed from: Sg */
    public static Handler m57468Sg() {
        if (YFl == null) {
            synchronized (DSW.class) {
                try {
                    if (YFl == null) {
                        YFl = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    public static Handler YFl() {
        return com.bytedance.sdk.component.qsH.YFl.YFl.YFl().m57418Sg();
    }
}
