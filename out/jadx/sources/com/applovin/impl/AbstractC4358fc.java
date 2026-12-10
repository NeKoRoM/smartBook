package com.applovin.impl;

import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinAdViewDisplayErrorCode;
import com.applovin.adview.AppLovinAdViewEventListener;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAd;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdEventListener;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdExpirationListener;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdListener;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.json.C13337bt;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.fc */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4358fc {

    /* JADX INFO: renamed from: a */
    private static boolean f54427a = true;

    /* JADX INFO: renamed from: b */
    private static boolean f54428b = true;

    /* JADX INFO: renamed from: a */
    private static AppLovinAd m47833a(AppLovinAd appLovinAd) {
        AppLovinAdImpl appLovinAdImpl = (AppLovinAdImpl) appLovinAd;
        return appLovinAdImpl.getDummyAd() != null ? appLovinAdImpl.getDummyAd() : appLovinAd;
    }

    /* JADX INFO: renamed from: a */
    public static void m47834a(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.qv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47912d(appLovinAdViewEventListener, appLovinAd, appLovinAdView);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47835a(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView, final AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.nv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47880b(appLovinAdViewEventListener, appLovinAd, appLovinAdView, appLovinAdViewDisplayErrorCode);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47836a(AppLovinNativeAdEventListener appLovinNativeAdEventListener, AppLovinNativeAd appLovinNativeAd) {
        try {
            appLovinNativeAdEventListener.onNativeAdClicked(appLovinNativeAd);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad click", th);
            m47909c("nativeAdClicked", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47837a(AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, AppLovinError appLovinError) {
        try {
            appLovinNativeAdLoadListener.onNativeAdLoadFailed(appLovinError);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify native ad event listener about ad failing to load", th);
            m47909c("nativeAdLoadFailed", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47838a(final MaxAdExpirationListener maxAdExpirationListener, final MaxAd maxAd, final MaxAd maxAd2, final boolean z2) {
        if (maxAd == null || maxAd2 == null || maxAdExpirationListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.dw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47869a(z2, maxAdExpirationListener, maxAd, maxAd2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47839a(MaxAdListener maxAdListener, MaxAd maxAd) {
        m47844a(maxAdListener, maxAd, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m47840a(MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        m47841a(maxAdListener, maxAd, maxError, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m47841a(final MaxAdListener maxAdListener, final MaxAd maxAd, final MaxError maxError, final boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.yv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47871a(z2, maxAdListener, maxAd, maxError);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47842a(MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        m47843a(maxAdListener, maxAd, maxReward, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m47843a(final MaxAdListener maxAdListener, final MaxAd maxAd, final MaxReward maxReward, final boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxRewardedAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.iv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47872a(z2, maxAdListener, maxAd, maxReward);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47844a(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.zv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47870a(z2, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47845a(MaxAdListener maxAdListener, String str, MaxError maxError) {
        m47846a(maxAdListener, str, maxError, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m47846a(final MaxAdListener maxAdListener, final String str, final MaxError maxError, final boolean z2) {
        if (str == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.lw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47873a(z2, maxAdListener, str, maxError);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47847a(MaxAdRequestListener maxAdRequestListener, String str) {
        m47848a(maxAdRequestListener, str, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m47848a(final MaxAdRequestListener maxAdRequestListener, final String str, final boolean z2) {
        if (str == null || maxAdRequestListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.kv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47874a(z2, maxAdRequestListener, str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47849a(MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        m47850a(maxAdRevenueListener, maxAd, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m47850a(final MaxAdRevenueListener maxAdRevenueListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxAdRevenueListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.hv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47875a(z2, maxAdRevenueListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47851a(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        try {
            maxAdReviewListener.onCreativeIdGenerated(str, maxAd);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify Ad Review creative id generated", th);
            m47909c("adReviewCreativeIdGenerated", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47852a(final MaxAdReviewListener maxAdReviewListener, final String str, final MaxAd maxAd, boolean z2) {
        if (maxAdReviewListener != null) {
            AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.nw
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47851a(maxAdReviewListener, str, maxAd);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47853a(final MaxNativeAdListener maxNativeAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.pw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47876a(z2, maxNativeAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47854a(final MaxNativeAdListener maxNativeAdListener, final MaxNativeAdView maxNativeAdView, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.jv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47877a(z2, maxNativeAdListener, maxNativeAdView, maxAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47855a(final MaxNativeAdListener maxNativeAdListener, final String str, final MaxError maxError, final boolean z2) {
        if (str == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.lv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47878a(z2, maxNativeAdListener, str, maxError);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47856a(final AppLovinAdClickListener appLovinAdClickListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdClickListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.iw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47887b(appLovinAdClickListener, appLovinAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47857a(final AppLovinAdDisplayListener appLovinAdDisplayListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47906c(appLovinAdDisplayListener, appLovinAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47858a(final AppLovinAdDisplayListener appLovinAdDisplayListener, final String str) {
        if (appLovinAdDisplayListener instanceof InterfaceC4827pb) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.mv
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47889b(appLovinAdDisplayListener, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47859a(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final int i3) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.fw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47890b(appLovinAdRewardListener, appLovinAd, i3);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47860a(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.gw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47917d(appLovinAdRewardListener, appLovinAd, map);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47861a(final AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.rw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47892b(appLovinAdVideoPlaybackListener, appLovinAd);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47862a(final AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, final AppLovinAd appLovinAd, final double d3, final boolean z2) {
        if (appLovinAd == null || appLovinAdVideoPlaybackListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.wv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47893b(appLovinAdVideoPlaybackListener, appLovinAd, d3, z2);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m47863a(final AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, final String str) {
        if (appLovinBidTokenCollectionListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.jw
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47908c(appLovinBidTokenCollectionListener, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47864a(final AppLovinPostbackListener appLovinPostbackListener, final String str) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.xv
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47895b(appLovinPostbackListener, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47865a(final AppLovinPostbackListener appLovinPostbackListener, final String str, final int i3) {
        if (appLovinPostbackListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ew
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47896b(appLovinPostbackListener, str, i3);
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m47866a(String str, Throwable th) {
        C5030n.m52218b("ListenerCallbackInvoker", "Error in internal callback '" + str + "'", th);
    }

    /* JADX INFO: renamed from: a */
    private static void m47867a(String str, Throwable th, boolean z2) {
        if (z2) {
            m47897b(str, th);
        } else {
            m47866a(str, th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m47868a(boolean z2) {
        f54428b = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47869a(boolean z2, MaxAdExpirationListener maxAdExpirationListener, MaxAd maxAd, MaxAd maxAd2) {
        if (!m47911c(z2)) {
            maxAdExpirationListener.onExpiredAdReloaded(maxAd, maxAd2);
            return;
        }
        try {
            maxAdExpirationListener.onExpiredAdReloaded(maxAd, maxAd2);
        } catch (Throwable th) {
            m47867a("onExpiredAdReloaded", th, z2);
            m47909c("maxExpiredAdReloaded", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47870a(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxAdListener.onAdClicked(maxAd);
            return;
        }
        try {
            maxAdListener.onAdClicked(maxAd);
        } catch (Throwable th) {
            m47867a(C13337bt.f99459f, th, z2);
            m47909c("maxAdClicked", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47871a(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd, MaxError maxError) {
        if (!m47911c(z2)) {
            maxAdListener.onAdDisplayFailed(maxAd, maxError);
            return;
        }
        try {
            maxAdListener.onAdDisplayFailed(maxAd, maxError);
        } catch (Throwable th) {
            m47867a("onAdDisplayFailed", th, z2);
            m47909c("maxAdDisplayFailed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47872a(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd, MaxReward maxReward) {
        if (!m47911c(z2)) {
            ((MaxRewardedAdListener) maxAdListener).onUserRewarded(maxAd, maxReward);
            return;
        }
        try {
            ((MaxRewardedAdListener) maxAdListener).onUserRewarded(maxAd, maxReward);
        } catch (Throwable th) {
            m47867a("onUserRewarded", th, z2);
            m47909c("maxRewardedUser", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47873a(boolean z2, MaxAdListener maxAdListener, String str, MaxError maxError) {
        if (!m47911c(z2)) {
            maxAdListener.onAdLoadFailed(str, maxError);
            return;
        }
        try {
            maxAdListener.onAdLoadFailed(str, maxError);
        } catch (Throwable th) {
            m47867a(C13337bt.f99455b, th, z2);
            m47909c("maxAdLoadFailed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47874a(boolean z2, MaxAdRequestListener maxAdRequestListener, String str) {
        if (!m47911c(z2)) {
            maxAdRequestListener.onAdRequestStarted(str);
            return;
        }
        try {
            maxAdRequestListener.onAdRequestStarted(str);
        } catch (Throwable th) {
            m47867a("onAdRequestStarted", th, z2);
            m47909c("maxAdRequestStarted", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47875a(boolean z2, MaxAdRevenueListener maxAdRevenueListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxAdRevenueListener.onAdRevenuePaid(maxAd);
            return;
        }
        try {
            maxAdRevenueListener.onAdRevenuePaid(maxAd);
        } catch (Throwable th) {
            m47867a("onAdRevenuePaid", th, z2);
            m47909c("maxAdPaidRevenue", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47876a(boolean z2, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxNativeAdListener.onNativeAdClicked(maxAd);
            return;
        }
        try {
            maxNativeAdListener.onNativeAdClicked(maxAd);
        } catch (Throwable th) {
            m47867a("onNativeAdClicked", th, z2);
            m47909c("maxNativeAdClicked", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47877a(boolean z2, MaxNativeAdListener maxNativeAdListener, MaxNativeAdView maxNativeAdView, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxNativeAdListener.onNativeAdLoaded(maxNativeAdView, maxAd);
            return;
        }
        try {
            maxNativeAdListener.onNativeAdLoaded(maxNativeAdView, maxAd);
        } catch (Throwable th) {
            m47867a("onNativeAdLoaded", th, z2);
            m47909c("maxNativeAdLoaded", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m47878a(boolean z2, MaxNativeAdListener maxNativeAdListener, String str, MaxError maxError) {
        if (!m47911c(z2)) {
            maxNativeAdListener.onNativeAdLoadFailed(str, maxError);
            return;
        }
        try {
            maxNativeAdListener.onNativeAdLoadFailed(str, maxError);
        } catch (Throwable th) {
            m47867a("onNativeAdLoadFailed", th, z2);
            m47909c("maxNativeAdLoadFailed", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47879b(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.qw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47920e(appLovinAdViewEventListener, appLovinAd, appLovinAdView);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47880b(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView, AppLovinAdViewDisplayErrorCode appLovinAdViewDisplayErrorCode) {
        try {
            appLovinAdViewEventListener.adFailedToDisplay(m47833a(appLovinAd), appLovinAdView, appLovinAdViewDisplayErrorCode);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about display failed event", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47881b(final AppLovinNativeAdEventListener appLovinNativeAdEventListener, final AppLovinNativeAd appLovinNativeAd) {
        if (appLovinNativeAdEventListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.hw
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47836a(appLovinNativeAdEventListener, appLovinNativeAd);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47882b(final AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, final AppLovinError appLovinError) {
        if (appLovinNativeAdLoadListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sv
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47837a(appLovinNativeAdLoadListener, appLovinError);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47883b(MaxAdListener maxAdListener, MaxAd maxAd) {
        m47884b(maxAdListener, maxAd, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m47884b(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxAdViewAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.ov
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47900b(z2, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m47885b(MaxAdReviewListener maxAdReviewListener, String str, MaxAd maxAd) {
        m47852a(maxAdReviewListener, str, maxAd, false);
    }

    /* JADX INFO: renamed from: b */
    public static void m47886b(final MaxNativeAdListener maxNativeAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxNativeAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.rv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47901b(z2, maxNativeAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47887b(AppLovinAdClickListener appLovinAdClickListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdClickListener.adClicked(m47833a(appLovinAd));
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being clicked", th);
            m47909c("adClicked", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47888b(final AppLovinAdDisplayListener appLovinAdDisplayListener, final AppLovinAd appLovinAd) {
        if (appLovinAd == null || appLovinAdDisplayListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.kw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47915d(appLovinAdDisplayListener, appLovinAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47889b(AppLovinAdDisplayListener appLovinAdDisplayListener, String str) {
        ((InterfaceC4827pb) appLovinAdDisplayListener).onAdDisplayFailed(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47890b(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, int i3) {
        try {
            appLovinAdRewardListener.validationRequestFailed(m47833a(appLovinAd), i3);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request failing", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47891b(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.tv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47923e(appLovinAdRewardListener, appLovinAd, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47892b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdVideoPlaybackListener.videoPlaybackBegan(m47833a(appLovinAd));
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback began", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47893b(AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener, AppLovinAd appLovinAd, double d3, boolean z2) {
        try {
            appLovinAdVideoPlaybackListener.videoPlaybackEnded(m47833a(appLovinAd), d3, z2);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad playback ended", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m47894b(final AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, final String str) {
        if (appLovinBidTokenCollectionListener != null) {
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.aw
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC4358fc.m47918d(appLovinBidTokenCollectionListener, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47895b(AppLovinPostbackListener appLovinPostbackListener, String str) {
        try {
            appLovinPostbackListener.onPostbackSuccess(str);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + str + ") executed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47896b(AppLovinPostbackListener appLovinPostbackListener, String str, int i3) {
        try {
            appLovinPostbackListener.onPostbackFailure(str, i3);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify AppLovinPostbackListener about postback URL (" + str + ") failing to execute with error code (" + i3 + "):", th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m47897b(String str, Throwable th) {
        C5030n.m52220c("ListenerCallbackInvoker", "Error in publisher callback '" + str + "'", th);
    }

    /* JADX INFO: renamed from: b */
    public static void m47898b(boolean z2) {
        f54427a = z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47900b(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            ((MaxAdViewAdListener) maxAdListener).onAdCollapsed(maxAd);
            return;
        }
        try {
            ((MaxAdViewAdListener) maxAdListener).onAdCollapsed(maxAd);
        } catch (Throwable th) {
            m47867a("onAdCollapsed", th, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m47901b(boolean z2, MaxNativeAdListener maxNativeAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxNativeAdListener.onNativeAdExpired(maxAd);
            return;
        }
        try {
            maxNativeAdListener.onNativeAdExpired(maxAd);
        } catch (Throwable th) {
            m47867a("onNativeAdExpired", th, z2);
            m47909c("maxNativeAdExpired", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m47902c(final AppLovinAdViewEventListener appLovinAdViewEventListener, final AppLovinAd appLovinAd, final AppLovinAdView appLovinAdView) {
        if (appLovinAd == null || appLovinAdViewEventListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.ow
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47925f(appLovinAdViewEventListener, appLovinAd, appLovinAdView);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m47904c(MaxAdListener maxAdListener, MaxAd maxAd) {
        m47905c(maxAdListener, maxAd, false);
    }

    /* JADX INFO: renamed from: c */
    public static void m47905c(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.cw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47910c(z2, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m47906c(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdDisplayListener.adDisplayed(m47833a(appLovinAd));
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being displayed", th);
            m47909c("adDisplayed", th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m47907c(final AppLovinAdRewardListener appLovinAdRewardListener, final AppLovinAd appLovinAd, final Map map) {
        if (appLovinAd == null || appLovinAdRewardListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.bw
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47928f(appLovinAdRewardListener, appLovinAd, map);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m47908c(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        try {
            appLovinBidTokenCollectionListener.onBidTokenCollected(str);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify bid token listener about successful bid token collection", th);
            m47909c("onBidTokenCollected", th);
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m47909c(String str, Throwable th) {
        C5018j c5018j = C5018j.f58287u0;
        if (c5018j != null) {
            c5018j.m51997D().m49517a("ListenerCallbackInvoker", str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m47910c(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxAdListener.onAdDisplayed(maxAd);
            return;
        }
        try {
            maxAdListener.onAdDisplayed(maxAd);
        } catch (Throwable th) {
            m47867a("onAdDisplayed", th, z2);
            m47909c("maxAdDisplayed", th);
        }
    }

    /* JADX INFO: renamed from: c */
    private static boolean m47911c(boolean z2) {
        return z2 ? f54427a : f54428b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m47912d(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adClosedFullscreen(m47833a(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen closed event", th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m47913d(MaxAdListener maxAdListener, MaxAd maxAd) {
        m47914d(maxAdListener, maxAd, false);
    }

    /* JADX INFO: renamed from: d */
    public static void m47914d(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || !(maxAdListener instanceof MaxAdViewAdListener)) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.uv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47919d(z2, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m47915d(AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAd appLovinAd) {
        try {
            appLovinAdDisplayListener.adHidden(m47833a(appLovinAd));
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about ad being hidden", th);
            m47909c("adHidden", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m47917d(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userRewardRejected(m47833a(appLovinAd), map);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad reward listener about reward validation request being rejected", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m47918d(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener, String str) {
        try {
            appLovinBidTokenCollectionListener.onBidTokenCollectionFailed(str);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify bid token listener about bid token collection failure", th);
            m47909c("onBidTokenCollectionFailed", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m47919d(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            ((MaxAdViewAdListener) maxAdListener).onAdExpanded(maxAd);
            return;
        }
        try {
            ((MaxAdViewAdListener) maxAdListener).onAdExpanded(maxAd);
        } catch (Throwable th) {
            m47867a("onAdExpanded", th, z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m47920e(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adLeftApplication(m47833a(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about application leave event", th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m47921e(MaxAdListener maxAdListener, MaxAd maxAd) {
        m47922e(maxAdListener, maxAd, false);
    }

    /* JADX INFO: renamed from: e */
    public static void m47922e(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.pv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47924e(z2, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m47923e(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userOverQuota(m47833a(appLovinAd), map);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad reward listener about exceeding quota", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m47924e(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxAdListener.onAdHidden(maxAd);
            return;
        }
        try {
            maxAdListener.onAdHidden(maxAd);
        } catch (Throwable th) {
            m47867a("onAdHidden", th, z2);
            m47909c("maxAdHidden", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m47925f(AppLovinAdViewEventListener appLovinAdViewEventListener, AppLovinAd appLovinAd, AppLovinAdView appLovinAdView) {
        try {
            appLovinAdViewEventListener.adOpenedFullscreen(m47833a(appLovinAd), appLovinAdView);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad event listener about fullscreen opened event", th);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m47926f(MaxAdListener maxAdListener, MaxAd maxAd) {
        m47927f(maxAdListener, maxAd, false);
    }

    /* JADX INFO: renamed from: f */
    public static void m47927f(final MaxAdListener maxAdListener, final MaxAd maxAd, final boolean z2) {
        if (maxAd == null || maxAdListener == null) {
            return;
        }
        AppLovinSdkUtils.runOnUiThread(z2, new Runnable() { // from class: com.applovin.impl.vv
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC4358fc.m47929f(z2, maxAdListener, maxAd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m47928f(AppLovinAdRewardListener appLovinAdRewardListener, AppLovinAd appLovinAd, Map map) {
        try {
            appLovinAdRewardListener.userRewardVerified(m47833a(appLovinAd), map);
        } catch (Throwable th) {
            C5030n.m52220c("ListenerCallbackInvoker", "Unable to notify ad reward listener about successful reward validation request", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m47929f(boolean z2, MaxAdListener maxAdListener, MaxAd maxAd) {
        if (!m47911c(z2)) {
            maxAdListener.onAdLoaded(maxAd);
            return;
        }
        try {
            maxAdListener.onAdLoaded(maxAd);
        } catch (Throwable th) {
            m47867a(C13337bt.f99463j, th, z2);
            m47909c("maxAdLoaded", th);
        }
    }
}
