package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.zB */
/* JADX INFO: loaded from: classes10.dex */
public class C6987zB {

    /* JADX INFO: renamed from: Sg */
    private long f67580Sg;
    public long YFl;

    private C6987zB(boolean z2) {
        if (z2) {
            AlY();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static C6987zB m60194Sg() {
        return new C6987zB(false);
    }

    public static C6987zB YFl() {
        return new C6987zB(true);
    }

    public void AlY() {
        this.YFl = System.currentTimeMillis();
        this.f67580Sg = SystemClock.elapsedRealtime();
    }

    public long YFl(C6987zB c6987zB) {
        return Math.abs(c6987zB.f67580Sg - this.f67580Sg);
    }

    /* JADX INFO: renamed from: tN */
    public long m60195tN() {
        return SystemClock.elapsedRealtime() - this.f67580Sg;
    }

    public String toString() {
        return String.valueOf(this.YFl);
    }

    /* JADX INFO: renamed from: wN */
    public boolean m60196wN() {
        return this.f67580Sg > 0;
    }
}
