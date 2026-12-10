package com.applovin.impl;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: renamed from: com.applovin.impl.iy */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC4490iy implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C4468ib.b f55312b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppLovinAd f55313c;

    public /* synthetic */ RunnableC4490iy(C4468ib.b bVar, AppLovinAd appLovinAd) {
        this.f55312b = bVar;
        this.f55313c = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f55312b.m48794a(this.f55313c);
    }
}
