package p364e0;

import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.ads.nativead.LevelPlayNativeAd;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;

/* JADX INFO: renamed from: e0.e */
/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class RunnableC23030e implements Runnable {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ LevelPlayNativeAd f162412b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AdapterNativeAdData f162413c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AdapterNativeAdViewBinder f162414d;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ AdInfo f162415f;

    public /* synthetic */ RunnableC23030e(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        this.f162412b = levelPlayNativeAd;
        this.f162413c = adapterNativeAdData;
        this.f162414d = adapterNativeAdViewBinder;
        this.f162415f = adInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LevelPlayNativeAd.m96190a(this.f162412b, this.f162413c, this.f162414d, this.f162415f);
    }
}
