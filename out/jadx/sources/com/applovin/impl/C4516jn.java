package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;

/* JADX INFO: renamed from: com.applovin.impl.jn */
/* JADX INFO: loaded from: classes9.dex */
public class C4516jn extends AbstractRunnableC5321yl {

    /* JADX INFO: renamed from: h */
    private final Runnable f55561h;

    public C4516jn(C5018j c5018j, String str, Runnable runnable) {
        this(c5018j, false, str, runnable);
    }

    public C4516jn(C5018j c5018j, boolean z2, String str, Runnable runnable) {
        super("TaskRunnable:" + str, c5018j, z2);
        this.f55561h = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f55561h.run();
    }
}
