package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes14.dex */
final class xc2 implements oq1 {

    /* JADX INFO: renamed from: a */
    private final long f160840a;

    /* JADX INFO: renamed from: b */
    private final int f160841b;

    /* JADX INFO: renamed from: c */
    private final long f160842c;

    /* JADX INFO: renamed from: d */
    private final long f160843d;

    /* JADX INFO: renamed from: e */
    private final long f160844e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final long[] f160845f;

    private xc2(long j3, int i3, long j4, long j5, @Nullable long[] jArr) {
        this.f160840a = j3;
        this.f160841b = i3;
        this.f160842c = j4;
        this.f160845f = jArr;
        this.f160843d = j5;
        this.f160844e = j5 != -1 ? j3 + j5 : -1L;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static xc2 m142708a(long j3, long j4, ex0.C21573a c21573a, ca1 ca1Var) {
        int iM134786x;
        int i3 = c21573a.f152196g;
        int i4 = c21573a.f152193d;
        int iM134770h = ca1Var.m134770h();
        if ((iM134770h & 1) != 1 || (iM134786x = ca1Var.m134786x()) == 0) {
            return null;
        }
        long jM141287a = u12.m141287a(iM134786x, ((long) i3) * 1000000, i4);
        if ((iM134770h & 6) != 6) {
            return new xc2(j4, c21573a.f152192c, jM141287a, -1L, null);
        }
        long jM134784v = ca1Var.m134784v();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = ca1Var.m134782t();
        }
        if (j3 != -1) {
            long j5 = j4 + jM134784v;
            if (j3 != j5) {
                oo0.m139506d("XingSeeker", "XING data size mismatch: " + j3 + ", " + j5);
            }
        }
        return new xc2(j4, c21573a.f152192c, jM141287a, jM134784v, jArr);
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135682a() {
        return this.f160844e;
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135683a(long j3) {
        long j4 = j3 - this.f160840a;
        if (!mo133864b() || j4 <= this.f160841b) {
            return 0L;
        }
        long[] jArr = this.f160845f;
        if (jArr == null) {
            throw new IllegalStateException();
        }
        double d3 = (j4 * 256.0d) / this.f160843d;
        int iM141308b = u12.m141308b(jArr, (long) d3, true);
        long j5 = this.f160842c;
        long j6 = (((long) iM141308b) * j5) / 100;
        long j7 = jArr[iM141308b];
        int i3 = iM141308b + 1;
        long j8 = (j5 * ((long) i3)) / 100;
        long j9 = iM141308b == 99 ? 256L : jArr[i3];
        return Math.round((j7 == j9 ? 0.0d : (d3 - j7) / (j9 - j7)) * (j8 - j6)) + j6;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        if (!mo133864b()) {
            nq1 nq1Var = new nq1(0L, this.f160840a + ((long) this.f160841b));
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        long j4 = this.f160842c;
        int i3 = u12.f159069a;
        long jMax = Math.max(0L, Math.min(j3, j4));
        double d3 = (jMax * 100.0d) / this.f160842c;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i4 = (int) d3;
                long[] jArr = this.f160845f;
                if (jArr == null) {
                    throw new IllegalStateException();
                }
                double d5 = jArr[i4];
                d4 = d5 + (((i4 == 99 ? 256.0d : jArr[i4 + 1]) - d5) * (d3 - ((double) i4)));
            }
        }
        nq1 nq1Var2 = new nq1(jMax, this.f160840a + Math.max(this.f160841b, Math.min(Math.round((d4 / 256.0d) * this.f160843d), this.f160843d - 1)));
        return new lq1.C22016a(nq1Var2, nq1Var2);
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return this.f160845f != null;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f160842c;
    }
}
