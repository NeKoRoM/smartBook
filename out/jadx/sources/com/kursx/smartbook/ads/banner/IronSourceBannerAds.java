package com.kursx.smartbook.ads.banner;

import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.json.mediationsdk.ISBannerSize;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceBannerLayout;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.sdk.LevelPlayBannerListener;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.IronSourceAds;
import com.kursx.smartbook.ads.R;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BK\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010&¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/ads/banner/IronSourceBannerAds;", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/ads/IronSourceAds;", "ironSourceAds", "Lcom/kursx/smartbook/ads/banner/YandexBannerAds;", "yandexBannerAds", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/ads/Ads;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/ads/IronSourceAds;Lcom/kursx/smartbook/ads/banner/YandexBannerAds;)V", "Landroid/widget/FrameLayout;", "adView", "Lcom/ironsource/mediationsdk/IronSourceBannerLayout;", "banner", "", "h", "(Landroid/widget/FrameLayout;Lcom/ironsource/mediationsdk/IronSourceBannerLayout;)V", TtmlNode.TAG_LAYOUT, "", "avoidDemoPeriod", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/widget/FrameLayout;Z)V", "e", "Landroidx/fragment/app/FragmentActivity;", "f", "Lcom/kursx/smartbook/ads/Ads;", "g", "Lcom/kursx/smartbook/ads/IronSourceAds;", "Lcom/kursx/smartbook/ads/banner/YandexBannerAds;", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class IronSourceBannerAds extends BannerAds {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Ads ads;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final IronSourceAds ironSourceAds;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final YandexBannerAds yandexBannerAds;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronSourceBannerAds(FragmentActivity activity, Ads ads, NetworkManager networkManager, Preferences prefs, PurchasesChecker purchasesChecker, FirebaseRemoteConfig remoteConfig, IronSourceAds ironSourceAds, YandexBannerAds yandexBannerAds) {
        super(prefs, purchasesChecker, remoteConfig, networkManager);
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(ads, "ads");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(ironSourceAds, "ironSourceAds");
        Intrinsics.m151744j(yandexBannerAds, "yandexBannerAds");
        this.activity = activity;
        this.ads = ads;
        this.ironSourceAds = ironSourceAds;
        this.yandexBannerAds = yandexBannerAds;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m100098h(FrameLayout adView, IronSourceBannerLayout banner) {
        adView.getLayoutParams().height = -2;
        ViewParent parent = banner.getParent();
        FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
        if (frameLayout != null) {
            frameLayout.removeView(banner);
        }
        adView.addView(banner);
    }

    @Override // com.kursx.smartbook.ads.banner.BannerAds
    /* JADX INFO: renamed from: d */
    public void mo100095d(final FrameLayout layout, final boolean avoidDemoPeriod) {
        Intrinsics.m151744j(layout, "layout");
        this.ironSourceAds.m100088c();
        final FrameLayout frameLayout = (FrameLayout) layout.findViewById(R.id.f105694c);
        if (!getNetworkManager().m108359b() || !this.ads.getIronSourceInitialised()) {
            frameLayout.getLayoutParams().height = 0;
            frameLayout.requestLayout();
            return;
        }
        this.ads.m100070c();
        final IronSourceBannerLayout ironSourceBannerLayoutCreateBanner = TimeUnit.HOURS.convert((long) getPrefs().m104944e(SBKey.LAST_READAING_TIME.f112613c, 0), TimeUnit.MINUTES) > 10 ? IronSource.createBanner(this.activity, ISBannerSize.LARGE) : IronSource.createBanner(this.activity, ISBannerSize.SMART);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final IronSourceBannerLayout ironSourceBannerLayout = ironSourceBannerLayoutCreateBanner;
        ironSourceBannerLayoutCreateBanner.setLevelPlayBannerListener(new LevelPlayBannerListener() { // from class: com.kursx.smartbook.ads.banner.IronSourceBannerAds$initBanner$1
            @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
            public void onAdClicked(AdInfo adInfo) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
            public void onAdLeftApplication(AdInfo adInfo) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
            public void onAdLoadFailed(IronSourceError error) {
                Intrinsics.m151744j(error, "error");
                if (booleanRef.f175962b) {
                    return;
                }
                ironSourceBannerLayout.setLevelPlayBannerListener(null);
                this.yandexBannerAds.mo100095d(layout, avoidDemoPeriod);
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
            public void onAdLoaded(AdInfo adInfo) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
            public void onAdScreenDismissed(AdInfo adInfo) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
            public void onAdScreenPresented(AdInfo adInfo) {
            }
        });
        this.activity.getLifecycle().mo31327a(new DefaultLifecycleObserver() { // from class: com.kursx.smartbook.ads.banner.IronSourceBannerAds$initBanner$2
            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: K */
            public /* synthetic */ void mo17045K(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31504f(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: g */
            public /* synthetic */ void mo17047g(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31502d(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: i */
            public /* synthetic */ void mo17048i(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31501c(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: p */
            public void mo17052p(LifecycleOwner owner) {
                Intrinsics.m151744j(owner, "owner");
                if (ironSourceBannerLayoutCreateBanner.isDestroyed()) {
                    return;
                }
                IronSource.destroyBanner(ironSourceBannerLayoutCreateBanner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: q */
            public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31503e(this, lifecycleOwner);
            }

            @Override // androidx.p504lifecycle.DefaultLifecycleObserver
            /* JADX INFO: renamed from: r */
            public /* synthetic */ void mo17054r(LifecycleOwner lifecycleOwner) {
                AbstractC2380a.m31499a(this, lifecycleOwner);
            }
        });
        IronSource.loadBanner(ironSourceBannerLayoutCreateBanner);
    }
}
