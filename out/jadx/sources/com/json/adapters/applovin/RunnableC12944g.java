package com.json.adapters.applovin;

import com.applovin.sdk.AppLovinAdSize;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.sdk.BannerSmashListener;

/* JADX INFO: renamed from: com.ironsource.adapters.applovin.g */
/* JADX INFO: loaded from: classes14.dex */
public final /* synthetic */ class RunnableC12944g implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AppLovinAdapter f95673b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IronSourceBannerLayout f95674c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BannerSmashListener f95675d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f95676f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AppLovinAdSize f95677g;

    public /* synthetic */ RunnableC12944g(AppLovinAdapter appLovinAdapter, IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener, String str, AppLovinAdSize appLovinAdSize) {
        this.f95673b = appLovinAdapter;
        this.f95674c = ironSourceBannerLayout;
        this.f95675d = bannerSmashListener;
        this.f95676f = str;
        this.f95677g = appLovinAdSize;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f95673b.lambda$loadBanner$4(this.f95674c, this.f95675d, this.f95676f, this.f95677g);
    }
}
