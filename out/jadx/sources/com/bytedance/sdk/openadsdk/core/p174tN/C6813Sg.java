package com.bytedance.sdk.openadsdk.core.p174tN;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.qsH.C6766qO;
import com.bytedance.sdk.openadsdk.multipro.p179Sg.YFl;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.tN.Sg */
/* JADX INFO: loaded from: classes8.dex */
public class C6813Sg extends C6818tN {
    public C6813Sg(@NonNull Context context, Wwa wwa, AdSlot adSlot) {
        super(context, wwa, adSlot);
    }

    @Override // com.bytedance.sdk.openadsdk.core.p174tN.C6818tN
    protected void YFl() {
        com.bytedance.sdk.openadsdk.core.qsH.Wwa wwa = new com.bytedance.sdk.openadsdk.core.qsH.Wwa(this.YFl, this.f67054tN, this.AlY, this.f67055vc);
        this.f67053Sg = wwa;
        addView(wwa, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.f67056wN;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public YFl getVideoModel() {
        C6766qO c6766qO = this.f67053Sg;
        if (c6766qO != null) {
            return ((com.bytedance.sdk.openadsdk.core.qsH.Wwa) c6766qO).getVideoModel();
        }
        return null;
    }
}
