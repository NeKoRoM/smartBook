package com.json.adapters.pangle;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerRequest;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.sdk.BannerSmashListener;

/* JADX INFO: renamed from: com.ironsource.adapters.pangle.i */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RunnableC12985i implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IronSourceBannerLayout f95972b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BannerSmashListener f95973c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f95974d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ PAGBannerRequest f95975f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ PangleBannerAdListener f95976g;

    public /* synthetic */ RunnableC12985i(IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener, String str, PAGBannerRequest pAGBannerRequest, PangleBannerAdListener pangleBannerAdListener) {
        this.f95972b = ironSourceBannerLayout;
        this.f95973c = bannerSmashListener;
        this.f95974d = str;
        this.f95975f = pAGBannerRequest;
        this.f95976g = pangleBannerAdListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        PangleAdapter.loadBannerForBidding$lambda$13(this.f95972b, this.f95973c, this.f95974d, this.f95975f, this.f95976g);
    }
}
