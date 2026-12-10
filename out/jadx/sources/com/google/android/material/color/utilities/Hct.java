package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public final class Hct {

    /* JADX INFO: renamed from: a */
    private double f83017a;

    /* JADX INFO: renamed from: b */
    private double f83018b;

    /* JADX INFO: renamed from: c */
    private double f83019c;

    /* JADX INFO: renamed from: d */
    private int f83020d;

    private Hct(int i3) {
        m75970g(i3);
    }

    /* JADX INFO: renamed from: a */
    public static Hct m75968a(double d3, double d4, double d5) {
        return new Hct(HctSolver.m75992q(d3, d4, d5));
    }

    /* JADX INFO: renamed from: b */
    public static Hct m75969b(int i3) {
        return new Hct(i3);
    }

    /* JADX INFO: renamed from: g */
    private void m75970g(int i3) {
        this.f83020d = i3;
        Cam16 cam16M75928a = Cam16.m75928a(i3);
        this.f83017a = cam16M75928a.m75932e();
        this.f83018b = cam16M75928a.m75931d();
        this.f83019c = ColorUtils.m75945k(i3);
    }

    /* JADX INFO: renamed from: c */
    public double m75971c() {
        return this.f83018b;
    }

    /* JADX INFO: renamed from: d */
    public double m75972d() {
        return this.f83017a;
    }

    /* JADX INFO: renamed from: e */
    public double m75973e() {
        return this.f83019c;
    }

    /* JADX INFO: renamed from: f */
    public Hct m75974f(ViewingConditions viewingConditions) {
        double[] dArrM75934g = Cam16.m75928a(m75975h()).m75934g(viewingConditions, null);
        Cam16 cam16M75930c = Cam16.m75930c(dArrM75934g[0], dArrM75934g[1], dArrM75934g[2], ViewingConditions.f83095k);
        return m75968a(cam16M75930c.m75932e(), cam16M75930c.m75931d(), ColorUtils.m75946l(dArrM75934g[1]));
    }

    /* JADX INFO: renamed from: h */
    public int m75975h() {
        return this.f83020d;
    }
}
