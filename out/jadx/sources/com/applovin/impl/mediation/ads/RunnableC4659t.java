package com.applovin.impl.mediation.ads;

import com.applovin.mediation.MaxAd;

/* JADX INFO: renamed from: com.applovin.impl.mediation.ads.t */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC4659t implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MaxNativeAdLoaderImpl.C4639c f56486b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MaxAd f56487c;

    public /* synthetic */ RunnableC4659t(MaxNativeAdLoaderImpl.C4639c c4639c, MaxAd maxAd) {
        this.f56486b = c4639c;
        this.f56487c = maxAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f56486b.m49906a(this.f56487c);
    }
}
