package androidx.media3.extractor.mp3;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes7.dex */
final class XingSeeker implements Seeker {

    /* JADX INFO: renamed from: a */
    private final long f44568a;

    /* JADX INFO: renamed from: b */
    private final int f44569b;

    /* JADX INFO: renamed from: c */
    private final long f44570c;

    /* JADX INFO: renamed from: d */
    private final long f44571d;

    /* JADX INFO: renamed from: e */
    private final long f44572e;

    /* JADX INFO: renamed from: f */
    private final long[] f44573f;

    private XingSeeker(long j3, int i3, long j4) {
        this(j3, i3, j4, -1L, null);
    }

    private XingSeeker(long j3, int i3, long j4, long j5, long[] jArr) {
        this.f44568a = j3;
        this.f44569b = i3;
        this.f44570c = j4;
        this.f44573f = jArr;
        this.f44571d = j5;
        this.f44572e = j5 != -1 ? j3 + j5 : -1L;
    }

    /* JADX INFO: renamed from: b */
    public static XingSeeker m37670b(long j3, long j4, MpegAudioUtil.Header header, ParsableByteArray parsableByteArray) {
        int iM32843L;
        int i3 = header.f44083g;
        int i4 = header.f44080d;
        int iM32867q = parsableByteArray.m32867q();
        if ((iM32867q & 1) != 1 || (iM32843L = parsableByteArray.m32843L()) == 0) {
            return null;
        }
        long jM32960S0 = Util.m32960S0(iM32843L, ((long) i3) * 1000000, i4);
        if ((iM32867q & 6) != 6) {
            return new XingSeeker(j4, header.f44079c, jM32960S0);
        }
        long jM32841J = parsableByteArray.m32841J();
        long[] jArr = new long[100];
        for (int i5 = 0; i5 < 100; i5++) {
            jArr[i5] = parsableByteArray.m32839H();
        }
        if (j3 != -1) {
            long j5 = j4 + jM32841J;
            if (j3 != j5) {
                Log.m32767i("XingSeeker", "XING data size mismatch: " + j3 + ", " + j5);
            }
        }
        return new XingSeeker(j4, header.f44079c, jM32960S0, jM32841J, jArr);
    }

    /* JADX INFO: renamed from: c */
    private long m37671c(int i3) {
        return (this.f44570c * ((long) i3)) / 100;
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    /* JADX INFO: renamed from: a */
    public long mo37645a() {
        return this.f44572e;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44570c;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        if (!isSeekable()) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f44568a + ((long) this.f44569b)));
        }
        long jM33022q = Util.m33022q(j3, 0L, this.f44570c);
        double d3 = (jM33022q * 100.0d) / this.f44570c;
        double d4 = 0.0d;
        if (d3 > 0.0d) {
            if (d3 >= 100.0d) {
                d4 = 256.0d;
            } else {
                int i3 = (int) d3;
                long[] jArr = (long[]) Assertions.m32648i(this.f44573f);
                double d5 = jArr[i3];
                d4 = d5 + ((d3 - ((double) i3)) * ((i3 == 99 ? 256.0d : jArr[i3 + 1]) - d5));
            }
        }
        return new SeekMap.SeekPoints(new SeekPoint(jM33022q, this.f44568a + Util.m33022q(Math.round((d4 / 256.0d) * this.f44571d), this.f44569b, this.f44571d - 1)));
    }

    @Override // androidx.media3.extractor.mp3.Seeker
    public long getTimeUs(long j3) {
        long j4 = j3 - this.f44568a;
        if (!isSeekable() || j4 <= this.f44569b) {
            return 0L;
        }
        long[] jArr = (long[]) Assertions.m32648i(this.f44573f);
        double d3 = (j4 * 256.0d) / this.f44571d;
        int iM32996h = Util.m32996h(jArr, (long) d3, true, true);
        long jM37671c = m37671c(iM32996h);
        long j5 = jArr[iM32996h];
        int i3 = iM32996h + 1;
        long jM37671c2 = m37671c(i3);
        long j6 = iM32996h == 99 ? 256L : jArr[i3];
        return jM37671c + Math.round((j5 == j6 ? 0.0d : (d3 - j5) / (j6 - j5)) * (jM37671c2 - jM37671c));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.f44573f != null;
    }
}
