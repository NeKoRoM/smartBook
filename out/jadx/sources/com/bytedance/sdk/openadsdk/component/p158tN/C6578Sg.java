package com.bytedance.sdk.openadsdk.component.p158tN;

import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.component.tN.Sg */
/* JADX INFO: loaded from: classes11.dex */
public class C6578Sg implements PAGInterstitialAdLoadListener {
    final PAGInterstitialAdLoadListener YFl;

    public C6578Sg(PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener) {
        this.YFl = pAGInterstitialAdLoadListener;
    }

    public void YFl(final PAGInterstitialAd pAGInterstitialAd) {
        if (this.YFl != null) {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.tN.Sg.2
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = C6578Sg.this.YFl;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onAdLoaded(pAGInterstitialAd);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGInterstitialAd pAGInterstitialAd) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    public void onError(final int i3, final String str) {
        if (this.YFl != null) {
            C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.tN.Sg.1
                @Override // java.lang.Runnable
                public void run() {
                    PAGInterstitialAdLoadListener pAGInterstitialAdLoadListener = C6578Sg.this.YFl;
                    if (pAGInterstitialAdLoadListener != null) {
                        pAGInterstitialAdLoadListener.onError(i3, str);
                    }
                }
            });
        }
    }
}
