package com.applovin.impl;

import okio.Segment;

/* JADX INFO: renamed from: com.applovin.impl.r8 */
/* JADX INFO: loaded from: classes9.dex */
abstract class AbstractC4904r8 {

    /* JADX INFO: renamed from: com.applovin.impl.r8$b */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final long[] f57762a;

        /* JADX INFO: renamed from: b */
        public final int[] f57763b;

        /* JADX INFO: renamed from: c */
        public final int f57764c;

        /* JADX INFO: renamed from: d */
        public final long[] f57765d;

        /* JADX INFO: renamed from: e */
        public final int[] f57766e;

        /* JADX INFO: renamed from: f */
        public final long f57767f;

        private b(long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
            this.f57762a = jArr;
            this.f57763b = iArr;
            this.f57764c = i3;
            this.f57765d = jArr2;
            this.f57766e = iArr2;
            this.f57767f = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m51187a(int i3, long[] jArr, int[] iArr, long j3) {
        int i4 = Segment.SIZE / i3;
        int iM53912a = 0;
        for (int i5 : iArr) {
            iM53912a += AbstractC5288xp.m53912a(i5, i4);
        }
        long[] jArr2 = new long[iM53912a];
        int[] iArr2 = new int[iM53912a];
        long[] jArr3 = new long[iM53912a];
        int[] iArr3 = new int[iM53912a];
        int i6 = 0;
        int i7 = 0;
        int iMax = 0;
        for (int i8 = 0; i8 < iArr.length; i8++) {
            int i9 = iArr[i8];
            long j4 = jArr[i8];
            while (i9 > 0) {
                int iMin = Math.min(i4, i9);
                jArr2[i7] = j4;
                int i10 = i3 * iMin;
                iArr2[i7] = i10;
                iMax = Math.max(iMax, i10);
                jArr3[i7] = ((long) i6) * j3;
                iArr3[i7] = 1;
                j4 += (long) iArr2[i7];
                i6 += iMin;
                i9 -= iMin;
                i7++;
            }
        }
        return new b(jArr2, iArr2, iMax, jArr3, iArr3, j3 * ((long) i6));
    }
}
