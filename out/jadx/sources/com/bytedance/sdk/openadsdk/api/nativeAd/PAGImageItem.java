package com.bytedance.sdk.openadsdk.api.nativeAd;

/* JADX INFO: loaded from: classes2.dex */
public class PAGImageItem {
    private float AlY;

    /* JADX INFO: renamed from: Sg */
    private final int f65592Sg;
    private final int YFl;

    /* JADX INFO: renamed from: tN */
    private final String f65593tN;

    public PAGImageItem(int i3, int i4, String str) {
        this(i3, i4, str, 0.0f);
    }

    public PAGImageItem(int i3, int i4, String str, float f3) {
        this.YFl = i3;
        this.f65592Sg = i4;
        this.f65593tN = str;
        this.AlY = f3;
    }

    public float getDuration() {
        return this.AlY;
    }

    public int getHeight() {
        return this.YFl;
    }

    public String getImageUrl() {
        return this.f65593tN;
    }

    public int getWidth() {
        return this.f65592Sg;
    }
}
