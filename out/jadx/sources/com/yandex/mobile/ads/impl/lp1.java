package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.CustomizableMediaView;

/* JADX INFO: loaded from: classes13.dex */
final class lp1 implements Runnable {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ ps0 f155203b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ CustomizableMediaView f155204c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ ms0 f155205d;

    lp1(ps0 ps0Var, CustomizableMediaView customizableMediaView, ms0 ms0Var) {
        this.f155203b = ps0Var;
        this.f155204c = customizableMediaView;
        this.f155205d = ms0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f155203b.mo133956b(this.f155204c, this.f155205d);
    }
}
