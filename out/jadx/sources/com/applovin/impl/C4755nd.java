package com.applovin.impl;

import android.view.Surface;

/* JADX INFO: renamed from: com.applovin.impl.nd */
/* JADX INFO: loaded from: classes4.dex */
public class C4755nd extends C4470id {

    /* JADX INFO: renamed from: c */
    public final int f56911c;

    /* JADX INFO: renamed from: d */
    public final boolean f56912d;

    public C4755nd(Throwable th, C4506jd c4506jd, Surface surface) {
        super(th, c4506jd);
        this.f56911c = System.identityHashCode(surface);
        this.f56912d = surface == null || surface.isValid();
    }
}
