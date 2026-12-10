package com.bytedance.sdk.openadsdk.YFl.p153Sg;

import android.view.View;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.core.model.Wwa;

/* JADX INFO: loaded from: classes.dex */
public class AlY implements PAGNativeAdData {
    private final YFl YFl;

    public AlY(YFl yFl) {
        this.YFl = yFl;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdChoicesView() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.m58024eT();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public View getAdLogoView() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.m58025nc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getButtonText() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.m58027vc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getDescription() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.m58028wN();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGImageItem getIcon() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.m58026tN();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGNativeAdData.PAGNativeMediaType getMediaType() {
        return Wwa.m59383wN(this.YFl.YFl) ? PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeVideo : PAGNativeAdData.PAGNativeMediaType.PAGNativeMediaTypeImage;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public PAGMediaView getMediaView() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.DSW();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData
    public String getTitle() {
        YFl yFl = this.YFl;
        if (yFl != null) {
            return yFl.AlY();
        }
        return null;
    }
}
