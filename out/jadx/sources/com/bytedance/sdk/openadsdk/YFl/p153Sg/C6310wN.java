package com.bytedance.sdk.openadsdk.YFl.p153Sg;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.YFl.Sg.wN */
/* JADX INFO: loaded from: classes10.dex */
public class C6310wN implements PAGNativeAdLoadListener {
    private final PAGNativeAdLoadListener YFl;

    public C6310wN(PAGNativeAdLoadListener pAGNativeAdLoadListener) {
        this.YFl = pAGNativeAdLoadListener;
    }

    public void YFl(final PAGNativeAd pAGNativeAd) {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.wN.2
            @Override // java.lang.Runnable
            public void run() {
                C6310wN.this.YFl.onAdLoaded(pAGNativeAd);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGNativeAd pAGNativeAd) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    public void onError(final int i3, final String str) {
        if (this.YFl == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.wN.1
            @Override // java.lang.Runnable
            public void run() {
                C6310wN.this.YFl.onError(i3, str);
            }
        });
    }
}
