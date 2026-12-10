package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo
public final class TonalPalette {

    /* JADX INFO: renamed from: a */
    Map f83071a = new HashMap();

    /* JADX INFO: renamed from: b */
    Hct f83072b;

    /* JADX INFO: renamed from: c */
    double f83073c;

    /* JADX INFO: renamed from: d */
    double f83074d;

    private TonalPalette(double d3, double d4, Hct hct) {
        this.f83073c = d3;
        this.f83074d = d4;
        this.f83072b = hct;
    }

    /* JADX INFO: renamed from: a */
    private static Hct m76269a(double d3, double d4) {
        Hct hctM75968a = Hct.m75968a(d3, d4, 50.0d);
        Hct hct = hctM75968a;
        double dAbs = Math.abs(hctM75968a.m75971c() - d4);
        for (double d5 = 1.0d; d5 < 50.0d && Math.round(d4) != Math.round(hct.m75971c()); d5 += 1.0d) {
            Hct hctM75968a2 = Hct.m75968a(d3, d4, 50.0d + d5);
            double dAbs2 = Math.abs(hctM75968a2.m75971c() - d4);
            if (dAbs2 < dAbs) {
                hct = hctM75968a2;
                dAbs = dAbs2;
            }
            Hct hctM75968a3 = Hct.m75968a(d3, d4, 50.0d - d5);
            double dAbs3 = Math.abs(hctM75968a3.m75971c() - d4);
            if (dAbs3 < dAbs) {
                hct = hctM75968a3;
                dAbs = dAbs3;
            }
        }
        return hct;
    }

    /* JADX INFO: renamed from: b */
    public static TonalPalette m76270b(Hct hct) {
        return new TonalPalette(hct.m75972d(), hct.m75971c(), hct);
    }

    /* JADX INFO: renamed from: c */
    public static TonalPalette m76271c(double d3, double d4) {
        return new TonalPalette(d3, d4, m76269a(d3, d4));
    }

    /* JADX INFO: renamed from: d */
    public double m76272d() {
        return this.f83074d;
    }

    /* JADX INFO: renamed from: e */
    public Hct m76273e(double d3) {
        return Hct.m75968a(this.f83073c, this.f83074d, d3);
    }

    /* JADX INFO: renamed from: f */
    public double m76274f() {
        return this.f83073c;
    }
}
