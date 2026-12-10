package p013b0;

import com.json.adapters.yandex.banner.YandexBannerAdapter;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.sdk.BannerSmashListener;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdRequest;

/* JADX INFO: renamed from: b0.a */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3748a implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ IronSourceBannerLayout f49655b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ BannerSmashListener f49656c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ YandexBannerAdapter f49657d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ BannerAdView f49658f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ AdRequest f49659g;

    public /* synthetic */ RunnableC3748a(IronSourceBannerLayout ironSourceBannerLayout, BannerSmashListener bannerSmashListener, YandexBannerAdapter yandexBannerAdapter, BannerAdView bannerAdView, AdRequest adRequest) {
        this.f49655b = ironSourceBannerLayout;
        this.f49656c = bannerSmashListener;
        this.f49657d = yandexBannerAdapter;
        this.f49658f = bannerAdView;
        this.f49659g = adRequest;
    }

    @Override // java.lang.Runnable
    public final void run() {
        YandexBannerAdapter.loadBannerForBidding$lambda$0(this.f49655b, this.f49656c, this.f49657d, this.f49658f, this.f49659g);
    }
}
