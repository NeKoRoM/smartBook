package com.bytedance.sdk.openadsdk.YFl.p154tN;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes10.dex */
public class YFl implements PAGInterstitialAdLoadListener {
    private final PAGInterstitialAdLoadListener YFl;

    public YFl(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.YFl = pAGInterstitialAdLoadListener;
    }

    public void YFl(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.tN.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.YFl != null) {
                    YFl.this.YFl.onAdLoaded(pAGInterstitialAd);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    public void onError(final int i3, final String str) {
        if (this.YFl == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.tN.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                if (YFl.this.YFl != null) {
                    YFl.this.YFl.onError(i3, str);
                }
            }
        });
    }
}
