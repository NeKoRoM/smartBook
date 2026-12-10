package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes14.dex */
public final class a80 implements lq1 {

    /* JADX INFO: renamed from: a */
    private final b80 f149830a;

    /* JADX INFO: renamed from: b */
    private final long f149831b;

    public a80(b80 b80Var, long j3) {
        this.f149830a = b80Var;
        this.f149831b = j3;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        b80 b80Var = this.f149830a;
        b80.C21316a c21316a = b80Var.f150244k;
        if (c21316a == null) {
            throw new IllegalStateException();
        }
        long[] jArr = c21316a.f150246a;
        long[] jArr2 = c21316a.f150247b;
        int iM141308b = u12.m141308b(jArr, b80Var.m134241a(j3), false);
        long j4 = iM141308b == -1 ? 0L : jArr[iM141308b];
        long j5 = iM141308b != -1 ? jArr2[iM141308b] : 0L;
        long j6 = this.f149830a.f150238e;
        long j7 = (j4 * 1000000) / j6;
        long j8 = this.f149831b;
        nq1 nq1Var = new nq1(j7, j5 + j8);
        if (j7 == j3 || iM141308b == jArr.length - 1) {
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        int i3 = iM141308b + 1;
        return new lq1.C22016a(nq1Var, new nq1((jArr[i3] * 1000000) / j6, j8 + jArr2[i3]));
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return true;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f149830a.m134245b();
    }
}
