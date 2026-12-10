package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.model.PAGErrorModel;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardItem;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;

/* JADX INFO: loaded from: classes2.dex */
public class NjR implements com.bytedance.sdk.openadsdk.YFl.p155wN.YFl {

    /* JADX INFO: renamed from: Sg */
    private final PAGRewardedAdInteractionCallback f65706Sg;
    private final PAGRewardedAdInteractionListener YFl;

    public NjR(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.f65706Sg = pAGRewardedAdInteractionCallback;
        this.YFl = null;
    }

    public NjR(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.YFl = pAGRewardedAdInteractionListener;
        this.f65706Sg = null;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p155wN.YFl
    /* JADX INFO: renamed from: Sg */
    public void mo58040Sg() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.YFl;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdDismissed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f65706Sg;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p155wN.YFl
    public void YFl() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.YFl;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdShowed();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f65706Sg;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p155wN.YFl
    public void YFl(boolean z2, int i3, String str, int i4, String str2) {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.YFl;
        if (pAGRewardedAdInteractionListener != null) {
            if (z2) {
                pAGRewardedAdInteractionListener.onUserEarnedReward(new PAGRewardItem(i3, str));
                return;
            } else {
                pAGRewardedAdInteractionListener.onUserEarnedRewardFail(i4, str2);
                return;
            }
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f65706Sg;
        if (pAGRewardedAdInteractionCallback != null) {
            if (z2) {
                pAGRewardedAdInteractionCallback.onUserEarnedReward(new PAGRewardItem(i3, str));
            } else {
                pAGRewardedAdInteractionCallback.onUserEarnedRewardFail(new PAGErrorModel(i4, str2));
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener = this.YFl;
        if (pAGRewardedAdInteractionListener != null) {
            pAGRewardedAdInteractionListener.onAdClicked();
            return;
        }
        PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback = this.f65706Sg;
        if (pAGRewardedAdInteractionCallback != null) {
            pAGRewardedAdInteractionCallback.onAdClicked();
        }
    }
}
