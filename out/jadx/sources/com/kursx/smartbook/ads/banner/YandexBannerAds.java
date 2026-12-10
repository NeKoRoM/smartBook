package com.kursx.smartbook.ads.banner;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.banner.BannerAdSize;
import com.yandex.mobile.ads.banner.BannerAdView;
import com.yandex.mobile.ads.common.AdRequest;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.common.ImpressionData;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m150671d2 = {"Lcom/kursx/smartbook/ads/banner/YandexBannerAds;", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/ads/Ads;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "Landroid/widget/FrameLayout;", TtmlNode.TAG_LAYOUT, "", "avoidDemoPeriod", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/FrameLayout;Z)V", "e", "Landroidx/fragment/app/FragmentActivity;", "f", "Lcom/kursx/smartbook/ads/Ads;", "g", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "", "h", "I", "width", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class YandexBannerAds extends BannerAds {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Ads ads;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int width;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YandexBannerAds(FragmentActivity activity, Ads ads, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, FirebaseRemoteConfig remoteConfig, AnalyticsImpl analytics) {
        super(prefs, purchasesChecker, remoteConfig, networkManager);
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(ads, "ads");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(analytics, "analytics");
        this.activity = activity;
        this.ads = ads;
        this.analytics = analytics;
        this.width = ActivityExtensionsKt.m108702i(activity).width();
        ads.m100071d();
    }

    @Override // com.kursx.smartbook.ads.banner.BannerAds
    /* JADX INFO: renamed from: d */
    public void mo100095d(FrameLayout layout, boolean avoidDemoPeriod) {
        Object next;
        Intrinsics.m151744j(layout, "layout");
        this.ads.m100071d();
        Iterator f182958a = ViewGroupKt.m28099b(layout).getF180295a();
        do {
            if (!f182958a.hasNext()) {
                next = null;
                break;
            }
            next = f182958a.next();
        } while (!(((View) next) instanceof BannerAdView));
        final BannerAdView bannerAdView = next instanceof BannerAdView ? (BannerAdView) next : null;
        if (bannerAdView != null) {
            if (!getNetworkManager().m108359b() || !this.ads.m100073f()) {
                bannerAdView.getLayoutParams().height = 0;
                bannerAdView.requestLayout();
                return;
            }
            bannerAdView.setAdUnitId(getRemoteConfig().mo101051a("yandex_banner_ads"));
            BannerAdSize.Companion c21221a = BannerAdSize.INSTANCE;
            Context context = bannerAdView.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            bannerAdView.setAdSize(c21221a.stickySize(context, this.width));
            ViewExtensionsKt.m108797r(bannerAdView);
            bannerAdView.setBannerAdEventListener(new BannerAdEventListener() { // from class: com.kursx.smartbook.ads.banner.YandexBannerAds$initBanner$2$1
                @Override // com.yandex.mobile.ads.banner.BannerAdEventListener
                public void onAdClicked() {
                    bannerAdView.getLayoutParams().height = 0;
                    bannerAdView.destroy();
                    bannerAdView.requestLayout();
                }

                @Override // com.yandex.mobile.ads.banner.BannerAdEventListener
                public void onAdFailedToLoad(AdRequestError error) {
                    Intrinsics.m151744j(error, "error");
                }

                @Override // com.yandex.mobile.ads.banner.BannerAdEventListener
                public void onAdLoaded() {
                }

                @Override // com.yandex.mobile.ads.banner.BannerAdEventListener
                public void onImpression(ImpressionData impressionData) {
                }

                @Override // com.yandex.mobile.ads.banner.BannerAdEventListener
                public void onLeftApplication() {
                }

                @Override // com.yandex.mobile.ads.banner.BannerAdEventListener
                public void onReturnedToApplication() {
                }
            });
            bannerAdView.loadAd(new AdRequest.Builder().build());
            bannerAdView.getLayoutParams().height = -2;
        }
    }
}
