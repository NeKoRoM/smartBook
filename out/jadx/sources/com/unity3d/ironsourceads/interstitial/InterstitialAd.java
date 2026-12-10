package com.unity3d.ironsourceads.interstitial;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13467f5;
import com.json.C13912ph;
import com.json.InterfaceC13949qh;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R$\u0010\u001f\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0011\u0010#\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006&"}, m150671d2 = {"Lcom/unity3d/ironsourceads/interstitial/InterstitialAd;", "Lcom/ironsource/qh;", "", "isReadyToShow", "Landroid/app/Activity;", "activity", "", C13467f5.f100134u, "onAdInstanceDidShow", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "onAdInstanceDidFailedToShow", "onAdInstanceDidBecomeVisible", "onAdInstanceDidClick", "onAdInstanceDidDismiss", "", "demandSourceId", "", "amount", "onAdInstanceDidReward", "Lcom/ironsource/ph;", "a", "Lcom/ironsource/ph;", "interstitialAdInternal", "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdListener;", "getListener", "()Lcom/unity3d/ironsourceads/interstitial/InterstitialAdListener;", "setListener", "(Lcom/unity3d/ironsourceads/interstitial/InterstitialAdListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ironsourceads/interstitial/InterstitialAdInfo;", "getAdInfo", "()Lcom/unity3d/ironsourceads/interstitial/InterstitialAdInfo;", "adInfo", "<init>", "(Lcom/ironsource/ph;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class InterstitialAd implements InterfaceC13949qh {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13912ph interstitialAdInternal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private InterstitialAdListener listener;

    public InterstitialAd(@NotNull C13912ph interstitialAdInternal) {
        Intrinsics.m151744j(interstitialAdInternal, "interstitialAdInternal");
        this.interstitialAdInternal = interstitialAdInternal;
        interstitialAdInternal.m97451a(this);
    }

    @NotNull
    public final InterstitialAdInfo getAdInfo() {
        return this.interstitialAdInternal.getAdInfo();
    }

    @Nullable
    public final InterstitialAdListener getListener() {
        return this.listener;
    }

    public final boolean isReadyToShow() {
        return this.interstitialAdInternal.m97455d();
    }

    @Override // com.json.InterfaceC13949qh
    public void onAdInstanceDidBecomeVisible() {
        InterstitialAdListener interstitialAdListener = this.listener;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdShown(this);
        }
    }

    @Override // com.json.InterfaceC13949qh
    public void onAdInstanceDidClick() {
        InterstitialAdListener interstitialAdListener = this.listener;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdClicked(this);
        }
    }

    @Override // com.json.InterfaceC13949qh
    public void onAdInstanceDidDismiss() {
        InterstitialAdListener interstitialAdListener = this.listener;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdDismissed(this);
        }
    }

    @Override // com.json.InterfaceC13949qh
    public void onAdInstanceDidFailedToShow(@NotNull IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        InterstitialAdListener interstitialAdListener = this.listener;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdFailedToShow(this, error);
        }
    }

    @Override // com.json.InterfaceC13949qh
    public void onAdInstanceDidReward(@Nullable String demandSourceId, int amount) {
    }

    @Override // com.json.InterfaceC13949qh
    public void onAdInstanceDidShow() {
        InterstitialAdListener interstitialAdListener = this.listener;
        if (interstitialAdListener != null) {
            interstitialAdListener.onInterstitialAdShown(this);
        }
    }

    public final void setListener(@Nullable InterstitialAdListener interstitialAdListener) {
        this.listener = interstitialAdListener;
    }

    public final void show(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.interstitialAdInternal.m97450a(activity);
    }
}
