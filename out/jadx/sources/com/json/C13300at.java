package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.sdk.LevelPlayBannerListener;
import com.json.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.at */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0002J(\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tH\u0002J\u0006\u0010\f\u001a\u00020\u0002J\u0006\u0010\u000b\u001a\u00020\u0002R\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000e¨\u0006\u0013"}, m150671d2 = {"Lcom/ironsource/at;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "", "callbackName", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "adUnit", "", "args", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/ss;", "Lcom/ironsource/ss;", "mJavaScriptEvaluator", "javaScriptEvaluator", "<init>", "(Lcom/ironsource/ss;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13300at {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14079ss mJavaScriptEvaluator;

    /* JADX INFO: renamed from: com.ironsource.at$a */
    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\r\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\u000e"}, m150671d2 = {"com/ironsource/at$a", "Lcom/ironsource/mediationsdk/sdk/LevelPlayInterstitialListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", C13337bt.f99454a, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C13337bt.f99455b, C13337bt.f99456c, C13337bt.f99457d, C13337bt.f99458e, C13337bt.f99459f, C13337bt.f99460g, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements LevelPlayInterstitialListener {
        a() {
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdClicked(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99459f, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdClosed(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99460g, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdLoadFailed(@Nullable IronSourceError error) {
            C13300at.this.m93598a(C13337bt.f99455b, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(error != null ? error.getErrorMessage() : null));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdOpened(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99456c, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdReady(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99454a, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdShowFailed(@Nullable IronSourceError error, @Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99458e, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(error != null ? error.getErrorMessage() : null, adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayInterstitialListener
        public void onAdShowSucceeded(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99457d, IronSource.AD_UNIT.INTERSTITIAL, C13454et.f100070a.m94497a(adInfo));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.at$b */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0012\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\n\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0012\u0010\f\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\r\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\u0010\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001c\u0010\u0011\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u0012\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0013"}, m150671d2 = {"com/ironsource/at$b", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoManualListener;", "Lcom/ironsource/mediationsdk/sdk/LevelPlayRewardedVideoListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", C13337bt.f99454a, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C13337bt.f99455b, C13337bt.f99461h, C13337bt.f99467n, C13337bt.f99456c, C13337bt.f99458e, "Lcom/ironsource/mediationsdk/model/Placement;", "placement", C13337bt.f99459f, C13337bt.f99462i, C13337bt.f99460g, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements LevelPlayRewardedVideoManualListener, LevelPlayRewardedVideoListener {
        b() {
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener
        public void onAdAvailable(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99461h, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdClicked(@Nullable Placement placement, @Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99459f, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(C14338zs.f104944a.m99238a(placement), adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdClosed(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99460g, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener
        public void onAdLoadFailed(@Nullable IronSourceError error) {
            C13300at.this.m93598a(C13337bt.f99455b, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(error != null ? error.getErrorMessage() : null));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdOpened(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99456c, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoManualListener
        public void onAdReady(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99454a, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdRewarded(@Nullable Placement placement, @Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99462i, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(C14338zs.f104944a.m99238a(placement), adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener
        public void onAdShowFailed(@Nullable IronSourceError error, @Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99458e, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(error != null ? error.getErrorMessage() : null, adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayRewardedVideoListener
        public void onAdUnavailable() {
            C13300at.this.m93598a(C13337bt.f99467n, IronSource.AD_UNIT.REWARDED_VIDEO, C13454et.f100070a.m94497a(new Object[0]));
        }
    }

    /* JADX INFO: renamed from: com.ironsource.at$c */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\n\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u000b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\f\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\r"}, m150671d2 = {"com/ironsource/at$c", "Lcom/ironsource/mediationsdk/sdk/LevelPlayBannerListener;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "", C13337bt.f99463j, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", C13337bt.f99455b, C13337bt.f99459f, C13337bt.f99464k, C13337bt.f99465l, C13337bt.f99466m, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c implements LevelPlayBannerListener {
        c() {
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdClicked(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99459f, IronSource.AD_UNIT.BANNER, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLeftApplication(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99464k, IronSource.AD_UNIT.BANNER, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLoadFailed(@Nullable IronSourceError error) {
            C13300at.this.m93598a(C13337bt.f99455b, IronSource.AD_UNIT.BANNER, C13454et.f100070a.m94497a(error != null ? error.getErrorMessage() : null));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdLoaded(@Nullable AdInfo adInfo) {
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdScreenDismissed(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99466m, IronSource.AD_UNIT.BANNER, C13454et.f100070a.m94497a(adInfo));
        }

        @Override // com.json.mediationsdk.sdk.LevelPlayBannerListener
        public void onAdScreenPresented(@Nullable AdInfo adInfo) {
            C13300at.this.m93598a(C13337bt.f99465l, IronSource.AD_UNIT.BANNER, C13454et.f100070a.m94497a(adInfo));
        }
    }

    public C13300at(@NotNull InterfaceC14079ss javaScriptEvaluator) {
        Intrinsics.m151744j(javaScriptEvaluator, "javaScriptEvaluator");
        this.mJavaScriptEvaluator = javaScriptEvaluator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m93598a(String callbackName, IronSource.AD_UNIT adUnit, List<? extends Object> args) {
        this.mJavaScriptEvaluator.mo94746a(callbackName, adUnit, args);
    }

    /* JADX INFO: renamed from: b */
    private final void m93599b() {
        C14338zs c14338zs = C14338zs.f104944a;
        c14338zs.m99246a((LevelPlayInterstitialListener) null);
        c14338zs.m99247a((LevelPlayRewardedVideoBaseListener) null);
        c14338zs.m99245a((LevelPlayBannerListener) null);
    }

    /* JADX INFO: renamed from: c */
    private final void m93600c() {
        C14338zs.f104944a.m99261i();
    }

    /* JADX INFO: renamed from: a */
    public final void m93601a() {
        m93599b();
        m93600c();
    }

    /* JADX INFO: renamed from: d */
    public final void m93602d() {
        C14338zs c14338zs = C14338zs.f104944a;
        c14338zs.m99246a(new a());
        c14338zs.m99247a(new b());
        c14338zs.m99245a(new c());
    }
}
