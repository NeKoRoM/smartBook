package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Util;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
final class FixedSampleSizeRechunker {

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Results {

        /* JADX INFO: renamed from: a */
        public final long[] f44612a;

        /* JADX INFO: renamed from: b */
        public final int[] f44613b;

        /* JADX INFO: renamed from: c */
        public final int f44614c;

        /* JADX INFO: renamed from: d */
        public final long[] f44615d;

        /* JADX INFO: renamed from: e */
        public final int[] f44616e;

        /* JADX INFO: renamed from: f */
        public final long f44617f;

        private Results(long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
            this.f44612a = jArr;
            this.f44613b = iArr;
            this.f44614c = i3;
            this.f44615d = jArr2;
            this.f44616e = iArr2;
            this.f44617f = j3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Results m37720a(int i3, long[] jArr, int[] iArr, long j3) {
        int i4 = Segment.SIZE / i3;
        int iM33005k = 0;
        for (int i5 : iArr) {
            iM33005k += Util.m33005k(i5, i4);
        }
        long[] jArr2 = new long[iM33005k];
        int[] iArr2 = new int[iM33005k];
        long[] jArr3 = new long[iM33005k];
        int[] iArr3 = new int[iM33005k];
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
