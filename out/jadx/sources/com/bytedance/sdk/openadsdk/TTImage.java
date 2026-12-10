package com.bytedance.sdk.openadsdk;

/* JADX INFO: loaded from: classes5.dex */
public class TTImage {
    private double AlY;

    /* JADX INFO: renamed from: Sg */
    private final int f65254Sg;
    private final int YFl;

    /* JADX INFO: renamed from: tN */
    private final String f65255tN;

    public TTImage(int i3, int i4, String str) {
        this(i3, i4, str, 0.0d);
    }

    public TTImage(int i3, int i4, String str, double d3) {
        this.YFl = i3;
        this.f65254Sg = i4;
        this.f65255tN = str;
        this.AlY = d3;
    }

    public double getDuration() {
        return this.AlY;
    }

    public int getHeight() {
        return this.YFl;
    }

    public String getImageUrl() {
        return this.f65255tN;
    }

    public int getWidth() {
        return this.f65254Sg;
    }

    public boolean isValid() {
        String str;
        return this.YFl > 0 && this.f65254Sg > 0 && (str = this.f65255tN) != null && str.length() > 0;
    }
}
