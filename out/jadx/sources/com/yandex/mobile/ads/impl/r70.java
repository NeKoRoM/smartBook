package com.yandex.mobile.ads.impl;

import okio.Segment;

/* JADX INFO: loaded from: classes14.dex */
final class r70 {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.r70$a */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C22359a {

        /* JADX INFO: renamed from: a */
        public final long[] f157582a;

        /* JADX INFO: renamed from: b */
        public final int[] f157583b;

        /* JADX INFO: renamed from: c */
        public final int f157584c;

        /* JADX INFO: renamed from: d */
        public final long[] f157585d;

        /* JADX INFO: renamed from: e */
        public final int[] f157586e;

        /* JADX INFO: renamed from: f */
        public final long f157587f;

        private C22359a(long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
            this.f157582a = jArr;
            this.f157583b = iArr;
            this.f157584c = i3;
            this.f157585d = jArr2;
            this.f157586e = iArr2;
            this.f157587f = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C22359a m140266a(int i3, long[] jArr, int[] iArr, long j3) {
        int i4 = 1;
        int i5 = Segment.SIZE / i3;
        int i6 = 0;
        for (int i7 : iArr) {
            int i8 = u12.f159069a;
            i6 += ((i7 + i5) - 1) / i5;
        }
        long[] jArr2 = new long[i6];
        int[] iArr2 = new int[i6];
        long[] jArr3 = new long[i6];
        int[] iArr3 = new int[i6];
        int i9 = 0;
        int i10 = 0;
        int iMax = 0;
        for (int i11 = 0; i11 < iArr.length; i11 += i4) {
            int i12 = iArr[i11];
            long j4 = jArr[i11];
            while (i12 > 0) {
                int iMin = Math.min(i5, i12);
                jArr2[i10] = j4;
                int i13 = i3 * iMin;
                iArr2[i10] = i13;
                iMax = Math.max(iMax, i13);
                jArr3[i10] = ((long) i9) * j3;
                iArr3[i10] = 1;
                j4 += (long) iArr2[i10];
                i9 += iMin;
                i12 -= iMin;
                i4 = 1;
                i10++;
                i5 = i5;
            }
        }
        return new C22359a(jArr2, iArr2, iMax, jArr3, iArr3, j3 * ((long) i9));
    }
}
