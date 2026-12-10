package androidx.media3.extractor.wav;

import androidx.media3.common.util.Util;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;

/* JADX INFO: loaded from: classes3.dex */
final class WavSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final WavFormat f45617a;

    /* JADX INFO: renamed from: b */
    private final int f45618b;

    /* JADX INFO: renamed from: c */
    private final long f45619c;

    /* JADX INFO: renamed from: d */
    private final long f45620d;

    /* JADX INFO: renamed from: e */
    private final long f45621e;

    public WavSeekMap(WavFormat wavFormat, int i3, long j3, long j4) {
        this.f45617a = wavFormat;
        this.f45618b = i3;
        this.f45619c = j3;
        long j5 = (j4 - j3) / ((long) wavFormat.f45612e);
        this.f45620d = j5;
        this.f45621e = m38467b(j5);
    }

    /* JADX INFO: renamed from: b */
    private long m38467b(long j3) {
        return Util.m32960S0(j3 * ((long) this.f45618b), 1000000L, this.f45617a.f45610c);
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f45621e;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        long jM33022q = Util.m33022q((((long) this.f45617a.f45610c) * j3) / (((long) this.f45618b) * 1000000), 0L, this.f45620d - 1);
        long j4 = this.f45619c + (((long) this.f45617a.f45612e) * jM33022q);
        long jM38467b = m38467b(jM33022q);
        SeekPoint seekPoint = new SeekPoint(jM38467b, j4);
        if (jM38467b >= j3 || jM33022q == this.f45620d - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j5 = jM33022q + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m38467b(j5), this.f45619c + (((long) this.f45617a.f45612e) * j5)));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
