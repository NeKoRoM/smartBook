package com.kursx.smartbook.ads.video;

import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.AbstractC2380a;
import androidx.p504lifecycle.DefaultLifecycleObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.IronSourceAds;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import dagger.hilt.android.scopes.ActivityScoped;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR*\u0010!\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010\u0011¨\u0006\""}, m150671d2 = {"Lcom/kursx/smartbook/ads/video/IronSourceVideoAds;", "Lcom/kursx/smartbook/ads/video/VideoAds;", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/ads/IronSourceAds;", "ironSourceAds", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/ads/Ads;Lcom/kursx/smartbook/ads/IronSourceAds;)V", "", "g", "()Z", "Lkotlin/Function0;", "", "callback", "i", "(Lkotlin/jvm/functions/Function0;)V", "forceReload", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Z)V", "Landroidx/fragment/app/FragmentActivity;", "c", "Lcom/kursx/smartbook/ads/IronSourceAds;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "videoInitialized", "e", "Lkotlin/jvm/functions/Function0;", "rewardCallback", "f", "()Lkotlin/jvm/functions/Function0;", "h", "availableCallback", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class IronSourceVideoAds extends VideoAds {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final IronSourceAds ironSourceAds;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean videoInitialized;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Function0 rewardCallback;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private Function0 availableCallback;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IronSourceVideoAds(FragmentActivity activity, Ads ads, IronSourceAds ironSourceAds) {
        super(ads);
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(ads, "ads");
        Intrinsics.m151744j(ironSourceAds, "ironSourceAds");
        this.activity = activity;
        this.ironSourceAds = ironSourceAds;
        IronSource.setLevelPlayRewardedVideoListener(new LevelPlayRewardedVideoListener() { // from class: com.kursx.smartbook.ads.video.IronSourceVideoAds.1
            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener
            public void onAdAvailable(AdInfo p2) {
                Function0 availableCallback = IronSourceVideoAds.this.getAvailableCallback();
                if (availableCallback != null) {
                    availableCallback.invoke();
                }
                IronSource.loadRewardedVideo();
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
            public void onAdClicked(Placement p2, AdInfo p3) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
            public void onAdClosed(AdInfo p2) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
            public void onAdOpened(AdInfo p2) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
            public void onAdRewarded(Placement p2, AdInfo p3) {
                Function0 function0 = IronSourceVideoAds.this.rewardCallback;
                if (function0 != null) {
                    function0.invoke();
                }
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
            public void onAdShowFailed(IronSourceError p2, AdInfo p3) {
            }

            @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener
            public void onAdUnavailable() {
            }
        });
    }

    @Override // com.kursx.smartbook.ads.video.VideoAds
    /* JADX INFO: renamed from: b */
    public void mo100110b(boolean forceReload) {
        if (!this.videoInitialized) {
            this.ironSourceAds.m100088c();
            this.activity.getLifecycle().mo31327a(new DefaultLifecycleObserver() { // from class: com.kursx.smartbook.ads.video.IronSourceVideoAds$load$1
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
                public /* synthetic */ void mo17052p(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31500b(this, lifecycleOwner);
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: q */
                public /* synthetic */ void mo17053q(LifecycleOwner lifecycleOwner) {
                    AbstractC2380a.m31503e(this, lifecycleOwner);
                }

                @Override // androidx.p504lifecycle.DefaultLifecycleObserver
                /* JADX INFO: renamed from: r */
                public void mo17054r(LifecycleOwner owner) {
                    Intrinsics.m151744j(owner, "owner");
                    if (this.f105748b.getAds().m100073f()) {
                        IronSource.init(this.f105748b.activity, "18613de05", IronSource.AD_UNIT.REWARDED_VIDEO);
                    }
                }
            });
            this.videoInitialized = true;
        }
        if (getAds().getIronSourceInitialised()) {
            IronSource.loadRewardedVideo();
        }
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public Function0 getAvailableCallback() {
        return this.availableCallback;
    }

    /* JADX INFO: renamed from: g */
    public boolean m100112g() {
        return IronSource.isRewardedVideoAvailable();
    }

    /* JADX INFO: renamed from: h */
    public void m100113h(Function0 function0) {
        this.availableCallback = function0;
    }

    /* JADX INFO: renamed from: i */
    public void m100114i(Function0 callback) {
        Intrinsics.m151744j(callback, "callback");
        this.ironSourceAds.m100088c();
        if (getAds().getIronSourceInitialised()) {
            this.rewardCallback = callback;
            IronSource.showRewardedVideo();
        }
    }
}
