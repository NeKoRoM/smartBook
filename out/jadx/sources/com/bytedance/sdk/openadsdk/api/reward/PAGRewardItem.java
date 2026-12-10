package com.bytedance.sdk.openadsdk.api.reward;

/* JADX INFO: loaded from: classes2.dex */
public class PAGRewardItem {

    /* JADX INFO: renamed from: Sg */
    private final String f65597Sg;
    private final int YFl;

    public PAGRewardItem(int i3, String str) {
        this.YFl = i3;
        this.f65597Sg = str;
    }

    public int getRewardAmount() {
        return this.YFl;
    }

    public String getRewardName() {
        return this.f65597Sg;
    }
}
