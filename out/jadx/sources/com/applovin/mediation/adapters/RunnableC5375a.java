package com.applovin.mediation.adapters;

import com.applovin.sdk.AppLovinAd;

/* JADX INFO: renamed from: com.applovin.mediation.adapters.a */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RunnableC5375a implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppLovinAdapterAdViewListener f60974b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AppLovinAd f60975c;

    public /* synthetic */ RunnableC5375a(AppLovinAdapterAdViewListener appLovinAdapterAdViewListener, AppLovinAd appLovinAd) {
        this.f60974b = appLovinAdapterAdViewListener;
        this.f60975c = appLovinAd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f60974b.lambda$adReceived$0(this.f60975c);
    }
}
