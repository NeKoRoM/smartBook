package com.json.adapters.mintegral;

import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.sdk.BannerSmashListener;

/* JADX INFO: renamed from: com.ironsource.adapters.mintegral.i */
/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class RunnableC12970i implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IronSourceBannerLayout f95851b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BannerSmashListener f95852c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ MintegralAdapter f95853d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f95854f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f95855g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ String f95856h;

    public /* synthetic */ RunnableC12970i(IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener, MintegralAdapter mintegralAdapter, String str, String str2, String str3) {
        this.f95851b = ironSourceBannerLayout;
        this.f95852c = bannerSmashListener;
        this.f95853d = mintegralAdapter;
        this.f95854f = str;
        this.f95855g = str2;
        this.f95856h = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MintegralAdapter.loadBannerForBidding$lambda$7(this.f95851b, this.f95852c, this.f95853d, this.f95854f, this.f95855g, this.f95856h);
    }
}
