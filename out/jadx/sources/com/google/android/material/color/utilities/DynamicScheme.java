package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class DynamicScheme {

    /* JADX INFO: renamed from: a */
    public final int f83006a;

    /* JADX INFO: renamed from: b */
    public final Hct f83007b;

    /* JADX INFO: renamed from: c */
    public final Variant f83008c;

    /* JADX INFO: renamed from: d */
    public final boolean f83009d;

    /* JADX INFO: renamed from: e */
    public final double f83010e;

    /* JADX INFO: renamed from: f */
    public final TonalPalette f83011f;

    /* JADX INFO: renamed from: g */
    public final TonalPalette f83012g;

    /* JADX INFO: renamed from: h */
    public final TonalPalette f83013h;

    /* JADX INFO: renamed from: i */
    public final TonalPalette f83014i;

    /* JADX INFO: renamed from: j */
    public final TonalPalette f83015j;

    /* JADX INFO: renamed from: k */
    public final TonalPalette f83016k = TonalPalette.m76271c(25.0d, 84.0d);

    public DynamicScheme(Hct hct, Variant variant, boolean z2, double d3, TonalPalette tonalPalette, TonalPalette tonalPalette2, TonalPalette tonalPalette3, TonalPalette tonalPalette4, TonalPalette tonalPalette5) {
        this.f83006a = hct.m75975h();
        this.f83007b = hct;
        this.f83008c = variant;
        this.f83009d = z2;
        this.f83010e = d3;
        this.f83011f = tonalPalette;
        this.f83012g = tonalPalette2;
        this.f83013h = tonalPalette3;
        this.f83014i = tonalPalette4;
        this.f83015j = tonalPalette5;
    }
}
