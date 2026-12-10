package com.bytedance.sdk.openadsdk.YFl.p153Sg;

import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.utils.C6979mn;

/* JADX INFO: loaded from: classes11.dex */
public class DSW implements InterfaceC6309vc {
    private final PAGNativeAdInteractionListener YFl;

    public DSW(PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        this.YFl = pAGNativeAdInteractionListener;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6309vc
    /* JADX INFO: renamed from: Sg */
    public boolean mo58017Sg() {
        return this.YFl != null;
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6309vc
    public void YFl() {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.DSW.3
            @Override // java.lang.Runnable
            public void run() {
                if (DSW.this.YFl != null) {
                    DSW.this.YFl.onAdDismissed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.YFl.p153Sg.InterfaceC6309vc
    public void YFl(PAGNativeAd pAGNativeAd) {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.DSW.2
            @Override // java.lang.Runnable
            public void run() {
                if (DSW.this.YFl != null) {
                    DSW.this.YFl.onAdShowed();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
    public void onAdClicked() {
        C6979mn.YFl(new Runnable() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.DSW.1
            @Override // java.lang.Runnable
            public void run() {
                if (DSW.this.YFl != null) {
                    DSW.this.YFl.onAdClicked();
                }
            }
        });
    }
}
