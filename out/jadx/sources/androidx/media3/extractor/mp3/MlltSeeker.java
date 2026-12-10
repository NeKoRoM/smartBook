package androidx.media3.extractor.mp3;

import android.util.Pair;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes.dex */
final class MlltSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long[] f44539a;

    /* JADX INFO: renamed from: b */
    private final long[] f44540b;

    /* JADX INFO: renamed from: c */
    private final long f44541c;

    private MlltSeeker(long[] jArr, long[] jArr2, long j3) {
        this.f44539a = jArr;
        this.f44540b = jArr2;
        this.f44541c = j3 == C16907C.TIME_UNSET ? Util.m32936G0(jArr2[jArr2.length - 1]) : j3;
    }

    /* JADX INFO: renamed from: b */
    public static MlltSeeker m37649b(long j3, MlltFrame mlltFrame, long j4) {
        int length = mlltFrame.f44347g.length;
        int i3 = length + 1;
        long[] jArr = new long[i3];
        long[] jArr2 = new long[i3];
        jArr[0] = j3;
        long j5 = 0;
        jArr2[0] = 0;
        for (int i4 = 1; i4 <= length; i4++) {
            int i5 = i4 - 1;
            j3 += (long) (mlltFrame.f44345d + mlltFrame.f44347g[i5]);
            j5 += (long) (mlltFrame.f44346f + mlltFrame.f44348h[i5]);
            jArr[i4] = j3;
            jArr2[i4] = j5;
        }
        return new MlltSeeker(jArr, jArr2, j4);
    }

    /* JADX INFO: renamed from: c */
    private static Pair m37650c(long j3, long[] jArr, long[] jArr2) {
        int iM32996h = Util.m32996h(jArr, j3, true, true);
        long j4 = jArr[iM32996h];
        long j5 = jArr2[iM32996h];
        int i3 = iM32996h + 1;
        if (i3 == jArr.length) {
            return Pair.create(Long.valueOf(j4), Long.valueOf(j5));
        }
        long j6 = jArr[i3];
        return Pair.create(Long.valueOf(j3), Long.valueOf(((long) ((j6 == j4 ? 0.0d : (j3 - j4) / (j6 - j4)) * (jArr2[i3] - j5))) + j5));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo37645a() {
        return -1L;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44541c;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        Pair pairM37650c = m37650c(Util.m33016n1(Util.m33022q(j3, 0L, this.f44541c)), this.f44540b, this.f44539a);
        return new SeekMap.SeekPoints(new SeekPoint(Util.m32936G0(((Long) pairM37650c.first).longValue()), ((Long) pairM37650c.second).longValue()));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        return Util.m32936G0(((Long) m37650c(j3, this.f44539a, this.f44540b).second).longValue());
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
