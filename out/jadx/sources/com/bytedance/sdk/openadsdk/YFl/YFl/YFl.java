package com.bytedance.sdk.openadsdk.YFl.YFl;

import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdLoadListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes2.dex */
public class YFl implements PAGBannerAdLoadListener {
    private final PAGBannerAdLoadListener YFl;

    public YFl(PAGBannerAdLoadListener pAGBannerAdLoadListener) {
        this.YFl = pAGBannerAdLoadListener;
    }

    public void YFl(final PAGBannerAd pAGBannerAd) {
        if (this.YFl == null) {
            return;
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.YFl.YFl.2
            @Override // java.lang.Runnable
            public void run() {
                YFl.this.YFl.onAdLoaded(pAGBannerAd);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener
    public /* synthetic */ void onAdLoaded(PAGBannerAd pAGBannerAd) {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGLoadListener, com.bytedance.sdk.openadsdk.common.InterfaceC6463wN
    public void onError(final int i3, final String str) {
        if (this.YFl == null) {
            return;
        }
        if (str == null) {
            str = "Unknown exception.";
        }
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.YFl.YFl.1
            @Override // java.lang.Runnable
            public void run() {
                YFl.this.YFl.onError(i3, str);
            }
        });
    }
}
