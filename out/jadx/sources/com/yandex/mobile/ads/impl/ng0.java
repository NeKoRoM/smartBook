package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes14.dex */
public final class ng0 implements lq1 {

    /* JADX INFO: renamed from: a */
    private final long[] f155901a;

    /* JADX INFO: renamed from: b */
    private final long[] f155902b;

    /* JADX INFO: renamed from: c */
    private final long f155903c;

    /* JADX INFO: renamed from: d */
    private final boolean f155904d;

    public ng0(long j3, long[] jArr, long[] jArr2) {
        C21988le.m138531a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z2 = length > 0;
        this.f155904d = z2;
        if (!z2 || jArr2[0] <= 0) {
            this.f155901a = jArr;
            this.f155902b = jArr2;
        } else {
            int i3 = length + 1;
            long[] jArr3 = new long[i3];
            this.f155901a = jArr3;
            long[] jArr4 = new long[i3];
            this.f155902b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f155903c = j3;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        if (!this.f155904d) {
            nq1 nq1Var = nq1.f155986c;
            return new lq1.C22016a(nq1Var, nq1Var);
        }
        int iM141308b = u12.m141308b(this.f155902b, j3, true);
        long[] jArr = this.f155902b;
        long j4 = jArr[iM141308b];
        long[] jArr2 = this.f155901a;
        nq1 nq1Var2 = new nq1(j4, jArr2[iM141308b]);
        if (j4 == j3 || iM141308b == jArr.length - 1) {
            return new lq1.C22016a(nq1Var2, nq1Var2);
        }
        int i3 = iM141308b + 1;
        return new lq1.C22016a(nq1Var2, new nq1(jArr[i3], jArr2[i3]));
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final boolean mo133864b() {
        return this.f155904d;
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: c */
    public final long mo133865c() {
        return this.f155903c;
    }
}
