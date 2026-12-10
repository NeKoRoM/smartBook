package com.applovin.impl;

import android.os.Trace;

/* JADX INFO: renamed from: com.applovin.impl.ko */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC4554ko {
    /* JADX INFO: renamed from: a */
    public static void m49325a() {
        if (AbstractC5288xp.f60487a >= 18) {
            m49327b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m49326a(String str) {
        if (AbstractC5288xp.f60487a >= 18) {
            m49328b(str);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m49327b() {
        Trace.endSection();
    }

    /* JADX INFO: renamed from: b */
    private static void m49328b(String str) {
        Trace.beginSection(str);
    }
}
