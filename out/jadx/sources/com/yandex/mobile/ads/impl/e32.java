package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes14.dex */
final class e32 implements oq1 {

    /* JADX INFO: renamed from: a */
    private final long[] f151813a;

    /* JADX INFO: renamed from: b */
    private final long[] f151814b;

    /* JADX INFO: renamed from: c */
    private final long f151815c;

    /* JADX INFO: renamed from: d */
    private final long f151816d;

    private e32(long[] jArr, long[] jArr2, long j3, long j4) {
        this.f151813a = jArr;
        this.f151814b = jArr2;
        this.f151815c = j3;
        this.f151816d = j4;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static e32 m135681a(long j3, long j4, ex0.C21573a c21573a, ca1 ca1Var) {
        int iM134782t;
        ca1Var.m134768f(10);
        int iM134770h = ca1Var.m134770h();
        if (iM134770h <= 0) {
            return null;
        }
        int i3 = c21573a.f152193d;
        long jM141287a = u12.m141287a(iM134770h, ((long) (i3 >= 32000 ? 1152 : 576)) * 1000000, i3);
        int iM134788z = ca1Var.m134788z();
        int iM134788z2 = ca1Var.m134788z();
        int iM134788z3 = ca1Var.m134788z();
        ca1Var.m134768f(2);
        long j5 = j4 + ((long) c21573a.f152192c);
        long[] jArr = new long[iM134788z];
        long[] jArr2 = new long[iM134788z];
        int i4 = 0;
        long j6 = j4;
        while (i4 < iM134788z) {
            int i5 = iM134788z2;
            long j7 = j5;
            jArr[i4] = (((long) i4) * jM141287a) / ((long) iM134788z);
            jArr2[i4] = Math.max(j6, j7);
            if (iM134788z3 == 1) {
                iM134782t = ca1Var.m134782t();
            } else if (iM134788z3 == 2) {
                iM134782t = ca1Var.m134788z();
            } else if (iM134788z3 == 3) {
                iM134782t = ca1Var.m134785w();
            } else {
                if (iM134788z3 != 4) {
                    return null;
                }
                iM134782t = ca1Var.m134786x();
            }
            j6 += ((long) iM134782t) * ((long) i5);
            i4++;
            jArr = jArr;
            iM134788z2 = i5;
            j5 = j7;
        }
        long[] jArr3 = jArr;
        if (j3 != -1 && j3 != j6) {
            oo0.m139506d("VbriSeeker", "VBRI data size mismatch: " + j3 + ", " + j6);
        }
        return new e32(jArr3, jArr2, jM141287a, j6);
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135682a() {
        return this.f151816d;
    }

    @Override // com.yandex.mobile.ads.impl.oq1
    /* JADX INFO: renamed from: a */
    public final long mo135683a(long j3) {
        return this.f151813a[u12.m141308b(this.f151814b, j3, true)];
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        int iM141308b = u12.m141308b(this.f151813a, j3, true);
        long[] jArr = this.f151813a;
        long j4 = jArr[iM141308b];
        long[] jArr2 = this.f151814b;
        nq1 nq1Var = new nq1(j4, jArr2[iM141308b]);
        if (j4 >= j3 || iM141308b == jArr.length - 1) {
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        int i3 = iM141308b + 1;
        return new lq1.C22016a(nq1Var, new nq1(jArr[i3], jArr2[i3]));
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f151815c;
    }
}
