package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Util;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
final class FixedSampleSizeRechunker {

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Results {

        /* JADX INFO: renamed from: a */
        public final long[] f75705a;

        /* JADX INFO: renamed from: b */
        public final int[] f75706b;

        /* JADX INFO: renamed from: c */
        public final int f75707c;

        /* JADX INFO: renamed from: d */
        public final long[] f75708d;

        /* JADX INFO: renamed from: e */
        public final int[] f75709e;

        /* JADX INFO: renamed from: f */
        public final long f75710f;

        private Results(long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
            this.f75705a = jArr;
            this.f75706b = iArr;
            this.f75707c = i3;
            this.f75708d = jArr2;
            this.f75709e = iArr2;
            this.f75710f = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Results m69655a(int i3, long[] jArr, int[] iArr, long j3) {
        int i4 = Segment.SIZE / i3;
        int iM74040l = 0;
        for (int i5 : iArr) {
            iM74040l += Util.m74040l(i5, i4);
        }
        long[] jArr2 = new long[iM74040l];
        int[] iArr2 = new int[iM74040l];
        long[] jArr3 = new long[iM74040l];
        int[] iArr3 = new int[iM74040l];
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
        return new Results(jArr2, iArr2, iMax, jArr3, iArr3, j3 * ((long) i6));
    }
}
