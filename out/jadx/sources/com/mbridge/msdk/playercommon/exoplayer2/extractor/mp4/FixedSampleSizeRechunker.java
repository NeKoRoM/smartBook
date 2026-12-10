package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import com.mbridge.msdk.playercommon.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes7.dex */
final class FixedSampleSizeRechunker {
    private static final int MAX_SAMPLE_SIZE = 8192;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Results {
        public final long duration;
        public final int[] flags;
        public final int maximumSize;
        public final long[] offsets;
        public final int[] sizes;
        public final long[] timestamps;

        private Results(long[] jArr, int[] iArr, int i3, long[] jArr2, int[] iArr2, long j3) {
            this.offsets = jArr;
            this.sizes = iArr;
            this.maximumSize = i3;
            this.timestamps = jArr2;
            this.flags = iArr2;
            this.duration = j3;
        }
    }

    private FixedSampleSizeRechunker() {
    }

    public static Results rechunk(int i3, long[] jArr, int[] iArr, long j3) {
        int i4 = 8192 / i3;
        int iCeilDivide = 0;
        for (int i5 : iArr) {
            iCeilDivide += Util.ceilDivide(i5, i4);
        }
        long[] jArr2 = new long[iCeilDivide];
        int[] iArr2 = new int[iCeilDivide];
        long[] jArr3 = new long[iCeilDivide];
        int[] iArr3 = new int[iCeilDivide];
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
