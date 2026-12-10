package com.apm.insight.p022b;

import androidx.annotation.CallSuper;

/* JADX INFO: renamed from: com.apm.insight.b.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3907e {

    /* JADX INFO: renamed from: a */
    public static long f51927a;

    /* JADX INFO: renamed from: b */
    public static long f51928b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f51929c = false;

    @CallSuper
    /* JADX INFO: renamed from: a */
    public void mo44471a(String str) {
        this.f51929c = true;
    }

    /* JADX INFO: renamed from: a */
    public boolean mo44472a() {
        return false;
    }

    @CallSuper
    /* JADX INFO: renamed from: b */
    public void mo44473b(String str) {
        this.f51929c = false;
    }
}
