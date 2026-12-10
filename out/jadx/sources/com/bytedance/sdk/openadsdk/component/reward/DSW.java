package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes14.dex */
public class DSW implements PAGRewardedAdLoadListener {
    final PAGRewardedAdLoadListener YFl;

    public DSW(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.YFl = pAGRewardedAdLoadListener;
    }

    public void YFl(final PAGRewardedAd pAGRewardedAd) {
        if (this.YFl != null) {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.DSW.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = DSW.this.YFl;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onAdLoaded(pAGRewardedAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    public void onError(final int i3, final String str) {
        if (this.YFl != null) {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.DSW.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGRewardedAdLoadListener pAGRewardedAdLoadListener = DSW.this.YFl;
                    if (pAGRewardedAdLoadListener != null) {
                        pAGRewardedAdLoadListener.onError(i3, str);
                    }
                }
            });
        }
    }
}
