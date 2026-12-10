package com.unity3d.ironsourceads.rewarded;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13467f5;
import com.json.C14334zo;
import com.json.InterfaceC13296ap;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b \u0010!J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004J\b\u0010\b\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\b\u0010\r\u001a\u00020\u0006H\u0016J\b\u0010\u000e\u001a\u00020\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016R\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m150671d2 = {"Lcom/unity3d/ironsourceads/rewarded/RewardedAd;", "Lcom/ironsource/ap;", "", "isReadyToShow", "Landroid/app/Activity;", "activity", "", C13467f5.f100134u, "onRewardedAdShown", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "onRewardedAdFailedToShow", "onAdInstanceDidBecomeVisible", "onRewardedAdClicked", "onRewardedAdDismissed", "onUserEarnedReward", "Lcom/ironsource/zo;", "a", "Lcom/ironsource/zo;", "rewardedAdInternal", "Lcom/unity3d/ironsourceads/rewarded/RewardedAdListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/rewarded/RewardedAdListener;", "getListener", "()Lcom/unity3d/ironsourceads/rewarded/RewardedAdListener;", "setListener", "(Lcom/unity3d/ironsourceads/rewarded/RewardedAdListener;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/unity3d/ironsourceads/rewarded/RewardedAdInfo;", "getAdInfo", "()Lcom/unity3d/ironsourceads/rewarded/RewardedAdInfo;", "adInfo", "<init>", "(Lcom/ironsource/zo;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class RewardedAd implements InterfaceC13296ap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C14334zo rewardedAdInternal;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    private RewardedAdListener listener;

    public RewardedAd(@NotNull C14334zo rewardedAdInternal) {
        Intrinsics.m151744j(rewardedAdInternal, "rewardedAdInternal");
        this.rewardedAdInternal = rewardedAdInternal;
        rewardedAdInternal.m99219a(this);
    }

    @NotNull
    public final RewardedAdInfo getAdInfo() {
        return this.rewardedAdInternal.getAdInfo();
    }

    @Nullable
    public final RewardedAdListener getListener() {
        return this.listener;
    }

    public final boolean isReadyToShow() {
        return this.rewardedAdInternal.m99223d();
    }

    @Override // com.json.InterfaceC13296ap
    public void onAdInstanceDidBecomeVisible() {
        RewardedAdListener rewardedAdListener = this.listener;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdShown(this);
        }
    }

    @Override // com.json.InterfaceC13296ap
    public void onRewardedAdClicked() {
        RewardedAdListener rewardedAdListener = this.listener;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdClicked(this);
        }
    }

    @Override // com.json.InterfaceC13296ap
    public void onRewardedAdDismissed() {
        RewardedAdListener rewardedAdListener = this.listener;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdDismissed(this);
        }
    }

    @Override // com.json.InterfaceC13296ap
    public void onRewardedAdFailedToShow(@NotNull IronSourceError error) {
        Intrinsics.m151744j(error, "error");
        RewardedAdListener rewardedAdListener = this.listener;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdFailedToShow(this, error);
        }
    }

    @Override // com.json.InterfaceC13296ap
    public void onRewardedAdShown() {
        RewardedAdListener rewardedAdListener = this.listener;
        if (rewardedAdListener != null) {
            rewardedAdListener.onRewardedAdShown(this);
        }
    }

    @Override // com.json.InterfaceC13296ap
    public void onUserEarnedReward() {
        RewardedAdListener rewardedAdListener = this.listener;
        if (rewardedAdListener != null) {
            rewardedAdListener.onUserEarnedReward(this);
        }
    }

    public final void setListener(@Nullable RewardedAdListener rewardedAdListener) {
        this.listener = rewardedAdListener;
    }

    public final void show(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        this.rewardedAdInternal.m99218a(activity);
    }
}
