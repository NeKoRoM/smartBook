package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes12.dex */
@RestrictTo
public final class ContrastCurve {

    /* JADX INFO: renamed from: a */
    private final double f82992a;

    /* JADX INFO: renamed from: b */
    private final double f82993b;

    /* JADX INFO: renamed from: c */
    private final double f82994c;

    /* JADX INFO: renamed from: d */
    private final double f82995d;

    public ContrastCurve(double d3, double d4, double d5, double d6) {
        this.f82992a = d3;
        this.f82993b = d4;
        this.f82994c = d5;
        this.f82995d = d6;
    }

    /* JADX INFO: renamed from: a */
    public double m75957a(double d3) {
        if (d3 <= -1.0d) {
            return this.f82992a;
        }
        if (d3 < 0.0d) {
            return MathUtils.m76252c(this.f82992a, this.f82993b, (d3 - (-1.0d)) / 1.0d);
        }
        if (d3 < 0.5d) {
            return MathUtils.m76252c(this.f82993b, this.f82994c, (d3 - 0.0d) / 0.5d);
        }
        return d3 < 1.0d ? MathUtils.m76252c(this.f82994c, this.f82995d, (d3 - 0.5d) / 0.5d) : this.f82995d;
    }
}
