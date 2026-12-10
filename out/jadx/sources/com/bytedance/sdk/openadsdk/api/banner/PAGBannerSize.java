package com.bytedance.sdk.openadsdk.api.banner;

import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes14.dex */
public final class PAGBannerSize {

    /* JADX INFO: renamed from: Sg */
    private final int f65570Sg;
    private final int YFl;
    public static final PAGBannerSize BANNER_W_320_H_50 = new PAGBannerSize(320, 50);
    public static final PAGBannerSize BANNER_W_300_H_250 = new PAGBannerSize(300, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
    public static final PAGBannerSize BANNER_W_728_H_90 = new PAGBannerSize(728, 90);

    public PAGBannerSize(int i3, int i4) {
        this.YFl = i3;
        this.f65570Sg = i4;
    }

    public int getHeight() {
        return this.f65570Sg;
    }

    public int getWidth() {
        return this.YFl;
    }
}
