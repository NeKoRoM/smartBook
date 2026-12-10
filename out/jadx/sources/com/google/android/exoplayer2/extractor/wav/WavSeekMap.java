package com.google.android.exoplayer2.extractor.wav;

import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class WavSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final WavFormat f76317a;

    /* JADX INFO: renamed from: b */
    private final int f76318b;

    /* JADX INFO: renamed from: c */
    private final long f76319c;

    /* JADX INFO: renamed from: d */
    private final long f76320d;

    /* JADX INFO: renamed from: e */
    private final long f76321e;

    public WavSeekMap(WavFormat wavFormat, int i3, long j3, long j4) {
        this.f76317a = wavFormat;
        this.f76318b = i3;
        this.f76319c = j3;
        long j5 = (j4 - j3) / ((long) wavFormat.f76312e);
        this.f76320d = j5;
        this.f76321e = m70029b(j5);
    }

    /* JADX INFO: renamed from: b */
    private long m70029b(long j3) {
        return Util.m73986O0(j3 * ((long) this.f76318b), 1000000L, this.f76317a.f76310c);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f76321e;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        long jM74052r = Util.m74052r((((long) this.f76317a.f76310c) * j3) / (((long) this.f76318b) * 1000000), 0L, this.f76320d - 1);
        long j4 = this.f76319c + (((long) this.f76317a.f76312e) * jM74052r);
        long jM70029b = m70029b(jM74052r);
        SeekPoint seekPoint = new SeekPoint(jM70029b, j4);
        if (jM70029b >= j3 || jM74052r == this.f76320d - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        long j5 = jM74052r + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m70029b(j5), this.f76319c + (((long) this.f76317a.f76312e) * j5)));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }
}
