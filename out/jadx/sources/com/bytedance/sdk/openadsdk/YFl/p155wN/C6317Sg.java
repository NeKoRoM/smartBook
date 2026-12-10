package com.bytedance.sdk.openadsdk.YFl.p155wN;

import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.YFl.wN.Sg */
/* JADX INFO: loaded from: classes5.dex */
public class C6317Sg implements PAGRewardedAdLoadListener {
    private final PAGRewardedAdLoadListener YFl;

    public C6317Sg(PAGRewardedAdLoadListener pAGRewardedAdLoadListener) {
        this.YFl = pAGRewardedAdLoadListener;
    }

    public void YFl(final PAGRewardedAd pAGRewardedAd) {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.wN.Sg.2
            @Override // java.lang.Runnable
            public void run() {
                if (C6317Sg.this.YFl != null) {
                    C6317Sg.this.YFl.onAdLoaded(pAGRewardedAd);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGRewardedAd pAGRewardedAd) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    public void onError(final int i3, final String str) {
        if (this.YFl == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.wN.Sg.1
            @Override // java.lang.Runnable
            public void run() {
                if (C6317Sg.this.YFl != null) {
                    C6317Sg.this.YFl.onError(i3, str);
                }
            }
        });
    }
}
