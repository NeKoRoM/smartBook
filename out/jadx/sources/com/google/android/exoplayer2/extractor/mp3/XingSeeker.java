package com.google.android.exoplayer2.extractor.mp3;

import com.google.android.exoplayer2.audio.MpegAudioUtil;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class XingSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long f75656a;

    /* JADX INFO: renamed from: b */
    private final int f75657b;

    /* JADX INFO: renamed from: c */
    private final long f75658c;

    /* JADX INFO: renamed from: d */
    private final long f75659d;

    /* JADX INFO: renamed from: e */
    private final long f75660e;

    /* JADX INFO: renamed from: f */
    private final long[] f75661f;

    private XingSeeker(long j3, int i3, long j4) {
        this(j3, i3, j4, -1L, null);
    }

    private XingSeeker(long j3, int i3, long j4, long j5, long[] jArr) {
        this.f75656a = j3;
        this.f75657b = i3;
        this.f75658c = j4;
        this.f75661f = jArr;
        this.f75659d = j5;
        this.f75660e = j5 != -1 ? j3 + j5 : -1L;
    }

    /* JADX INFO: renamed from: b */
    public static XingSeeker m69605b(long j3, long j4, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int iM73844L;
        int i3 = header.f74874g;
        int i4 = header.f74871d;
        int iM73868q = parsableByteArray.m73868q();
        if ((iM73868q & 1) != 1 || (iM73844L = parsableByteArray.m73844L()) == 0) {
            return null;
        }
        long jM73986O0 = Util.m73986O0(iM73844L, ((long) i3) * 1000000, i4);
        if ((iM73868q & 6) != 6) {
            return new XingSeeker(j4, header.f74870c, jM73986O0);
        }
        long jM73842J = parsableByteArray.m73842J();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = parsableByteArray.m73840H();
        }
        if (j3 != -1) {
            long j5 = j4 + jM73842J;
            if (j3 != j5) {
                Log.m73742i("XingSeeker", "XING data size mismatch: " + j3 + ", " + j5);
            }
        }
        return new XingSeeker(j4, header.f74870c, jM73986O0, jM73842J, jArr);
    }

    /* JADX INFO: renamed from: c */
    private long m69606c(int i3) {
        return (this.f75658c * ((long) i3)) / 100;
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo69580a() {
        return this.f75660e;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75658c;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        if (!isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f75656a + ((long) this.f75657b)));
        }
        long jM74052r = Util.m74052r(j3, 0L, this.f75658c);
        double d3 = (jM74052r * 100.0d) / this.f75658c;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i3 = (int) d3;
                long[] jArr = (long[]) Assertions.m73590i(this.f75661f);
                double d5 = jArr[i3];
                d4 = d5 + ((d3 - ((double) i3)) * ((i3 == 99 ? 256.0d : jArr[i3 + 1]) - d5));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jM74052r, this.f75656a + Util.m74052r(Math.round((d4 / 256.0d) * this.f75659d), this.f75657b, this.f75659d - 1)));
    }

    @Override // com.google.android.exoplayer2.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        long j4 = j3 - this.f75656a;
        if (!isSeekable() || j4 <= this.f75657b) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.m73590i(this.f75661f);
        double d3 = (j4 * 256.0d) / this.f75659d;
        int iM74033i = Util.m74033i(jArr, (long) d3, true, true);
        long jM69606c = m69606c(iM74033i);
        long j5 = jArr[iM74033i];
        int i3 = iM74033i + 1;
        long jM69606c2 = m69606c(i3);
        long j6 = iM74033i == 99 ? 256L : jArr[i3];
        return jM69606c + Math.round((j5 == j6 ? 0.0d : (d3 - j5) / (j6 - j5)) * (jM69606c2 - jM69606c));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return this.f75661f != null;
    }
}
