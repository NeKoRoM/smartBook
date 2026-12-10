package com.facebook.ads.redexgen.core;

import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.CX */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7825CX {
    public static C7824CW A00(int i3, long[] jArr, int[] iArr, long j3) {
        int chunkSamplesRemaining = Segment.SIZE / i3;
        int iA04 = 0;
        for (int i4 : iArr) {
            iA04 += AbstractC8161IK.A04(i4, chunkSamplesRemaining);
        }
        long[] jArr2 = new long[iA04];
        int[] iArr2 = new int[iA04];
        int originalSampleIndex = 0;
        long[] timestamps = new long[iA04];
        int[] flags = new int[iA04];
        int i5 = 0;
        int bufferSampleCount = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int rechunkedSampleCount = iArr[i6];
            long j4 = jArr[i6];
            while (rechunkedSampleCount > 0) {
                int iMin = Math.min(chunkSamplesRemaining, rechunkedSampleCount);
                jArr2[bufferSampleCount] = j4;
                iArr2[bufferSampleCount] = i3 * iMin;
                originalSampleIndex = Math.max(originalSampleIndex, iArr2[bufferSampleCount]);
                timestamps[bufferSampleCount] = ((long) i5) * j3;
                flags[bufferSampleCount] = 1;
                j4 += (long) iArr2[bufferSampleCount];
                i5 += iMin;
                rechunkedSampleCount -= iMin;
                bufferSampleCount++;
            }
        }
        return new C7824CW(jArr2, iArr2, originalSampleIndex, timestamps, flags, j3 * ((long) i5));
    }
}
