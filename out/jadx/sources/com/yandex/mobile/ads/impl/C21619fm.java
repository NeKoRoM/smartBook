package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fm */
/* JADX INFO: loaded from: classes14.dex */
public final class C21619fm implements lq1 {

    /* JADX INFO: renamed from: a */
    public final int f152461a;

    /* JADX INFO: renamed from: b */
    public final int[] f152462b;

    /* JADX INFO: renamed from: c */
    public final long[] f152463c;

    /* JADX INFO: renamed from: d */
    public final long[] f152464d;

    /* JADX INFO: renamed from: e */
    public final long[] f152465e;

    /* JADX INFO: renamed from: f */
    private final long f152466f;

    public C21619fm(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f152462b = iArr;
        this.f152463c = jArr;
        this.f152464d = jArr2;
        this.f152465e = jArr3;
        int length = iArr.length;
        this.f152461a = length;
        if (length <= 0) {
            this.f152466f = 0L;
        } else {
            int i3 = length - 1;
            this.f152466f = jArr2[i3] + jArr3[i3];
        }
    }

    @Override // com.yandex.mobile.ads.impl.lq1
    /* JADX INFO: renamed from: b */
    public final lq1.C22016a mo133863b(long j3) {
        int iM141308b = u12.m141308b(this.f152465e, j3, true);
        long[] jArr = this.f152465e;
        long j4 = jArr[iM141308b];
        long[] jArr2 = this.f152463c;
        nq1 nq1Var = new nq1(j4, jArr2[iM141308b]);
        if (j4 >= j3 || iM141308b == this.f152461a - 1) {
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
        return this.f152466f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f152461a + ", sizes=" + Arrays.toString(this.f152462b) + ", offsets=" + Arrays.toString(this.f152463c) + ", timeUs=" + Arrays.toString(this.f152465e) + ", durationsUs=" + Arrays.toString(this.f152464d) + ")";
    }
}
