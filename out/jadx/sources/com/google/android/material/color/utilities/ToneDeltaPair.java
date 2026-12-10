package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes11.dex */
@RestrictTo
public final class ToneDeltaPair {

    /* JADX INFO: renamed from: a */
    private final DynamicColor f83075a;

    /* JADX INFO: renamed from: b */
    private final DynamicColor f83076b;

    /* JADX INFO: renamed from: c */
    private final double f83077c;

    /* JADX INFO: renamed from: d */
    private final TonePolarity f83078d;

    /* JADX INFO: renamed from: e */
    private final boolean f83079e;

    public ToneDeltaPair(DynamicColor dynamicColor, DynamicColor dynamicColor2, double d3, TonePolarity tonePolarity, boolean z2) {
        this.f83075a = dynamicColor;
        this.f83076b = dynamicColor2;
        this.f83077c = d3;
        this.f83078d = tonePolarity;
        this.f83079e = z2;
    }

    /* JADX INFO: renamed from: a */
    public double m76275a() {
        return this.f83077c;
    }

    /* JADX INFO: renamed from: b */
    public TonePolarity m76276b() {
        return this.f83078d;
    }

    /* JADX INFO: renamed from: c */
    public DynamicColor m76277c() {
        return this.f83075a;
    }

    /* JADX INFO: renamed from: d */
    public DynamicColor m76278d() {
        return this.f83076b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m76279e() {
        return this.f83079e;
    }
}
