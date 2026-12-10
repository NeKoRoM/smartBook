package com.bytedance.sdk.openadsdk.api.reward;

import android.app.Activity;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.api.PAGClientBidding;
import com.bytedance.sdk.openadsdk.api.PangleAd;
import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;

/* JADX INFO: loaded from: classes12.dex */
public abstract class PAGRewardedAd implements PAGClientBidding, PangleAd {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd$1 */
    /* JADX INFO: loaded from: classes10.dex */
    static class C64471 implements PAGRewardedAdLoadListener {
        final /* synthetic */ PAGRewardedAdLoadCallback YFl;

        C64471(PAGRewardedAdLoadCallback pAGRewardedAdLoadCallback) {
            this.YFl = pAGRewardedAdLoadCallback;
        }

        /* JADX INFO: renamed from: onAdLoaded, reason: avoid collision after fix types in other method */
        public void onAdLoaded2(PAGRewardedAd pAGRewardedAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
        public /* bridge */ /* synthetic */ void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
        }

        @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
        public void onError(int i3, String str) {
            this.YFl.onError(new PAGErrorModel(i3, str));
        }
    }

    public static void loadAd(@NonNull String str, @NonNull PAGRewardedRequest pAGRewardedRequest, @NonNull PAGRewardedAdLoadCallback pAGRewardedAdLoadCallback) {
    }

    public static void loadAd(@NonNull String str, @NonNull PAGRewardedRequest pAGRewardedRequest, @NonNull PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
    }

    public abstract void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback);

    public abstract void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener);

    @MainThread
    public abstract void show(@Nullable Activity activity);
}
