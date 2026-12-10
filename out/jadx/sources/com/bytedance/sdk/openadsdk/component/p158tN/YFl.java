package com.bytedance.sdk.openadsdk.component.p158tN;

import com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;

/* JADX INFO: loaded from: classes14.dex */
public class YFl implements InterfaceC6314Sg {
    private final PAGInterstitialAdInteractionListener YFl;

    public YFl(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.YFl = pAGInterstitialAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg
    /* JADX INFO: renamed from: Sg */
    public void mo58039Sg() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.YFl;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdDismissed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p154tN.InterfaceC6314Sg
    public void YFl() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.YFl;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdShowed();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener = this.YFl;
        if (pAGInterstitialAdInteractionListener != null) {
            pAGInterstitialAdInteractionListener.onAdClicked();
        }
    }
}
