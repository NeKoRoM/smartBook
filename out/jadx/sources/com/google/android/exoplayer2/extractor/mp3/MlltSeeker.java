package com.google.android.exoplayer2.extractor.mp3;

import android.util.Pair;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class MlltSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long[] f75627a;

    /* JADX INFO: renamed from: b */
    private final long[] f75628b;

    /* JADX INFO: renamed from: c */
    private final long f75629c;

    private MlltSeeker(long[] jArr, long[] jArr2, long j3) {
        this.f75627a = jArr;
        this.f75628b = jArr2;
        this.f75629c = j3 == C16907C.TIME_UNSET ? Util.m73960B0(jArr2[jArr2.length - 1]) : j3;
    }

    /* JADX INFO: renamed from: b */
    public static MlltSeeker m69584b(long j3, MlltFrame mlltFrame, long j4) {
        int length = mlltFrame.f76627g.length;
        int i3 = length + 1;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        jArr[0] = j3;
        long j5 = 0;
        jArr2[0] = 0;
        for (int i4 = 1; i4 <= length; i4++) {
            int i5 = i4 - 1;
            j3 += (long) (mlltFrame.f76625d + mlltFrame.f76627g[i5]);
            j5 += (long) (mlltFrame.f76626f + mlltFrame.f76628h[i5]);
            jArr[i4] = j3;
            jArr2[i4] = j5;
        }
        return new MlltSeeker(jArr, jArr2, j4);
    }

    /* JADX INFO: renamed from: c */
    private static Pair m69585c(long j3, long[] jArr, long[] jArr2) {
        int iM74033i = Util.m74033i(jArr, j3, true, true);
        long j4 = jArr[iM74033i];
        long j5 = jArr2[iM74033i];
        int i3 = iM74033i + 1;
        if (i3 == jArr.length) {
            return Pair.create(Long.valueOf(j4), Long.valueOf(j5));
        }
        long j6 = jArr[i3];
        return Pair.create(Long.valueOf(j3), Long.valueOf(((long) ((j6 == j4 ? 0.0d : (j3 - j4) / (j6 - j4)) * (jArr2[i3] - j5))) + j5));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo69580a() {
        return -1L;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75629c;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        Pair pairM69585c = m69585c(Util.m74032h1(Util.m74052r(j3, 0L, this.f75629c)), this.f75628b, this.f75627a);
        return new SeekMap.SeekPoints(new SeekPoint(Util.m73960B0(((Long) pairM69585c.first).longValue()), ((Long) pairM69585c.second).longValue()));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return Util.m73960B0(((Long) m69585c(j3, this.f75627a, this.f75628b).second).longValue());
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
