package com.google.android.exoplayer2.extractor;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class ConstantBitrateSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final long f75252a;

    /* JADX INFO: renamed from: b */
    private final long f75253b;

    /* JADX INFO: renamed from: c */
    private final int f75254c;

    /* JADX INFO: renamed from: d */
    private final long f75255d;

    /* JADX INFO: renamed from: e */
    private final int f75256e;

    /* JADX INFO: renamed from: f */
    private final long f75257f;

    /* JADX INFO: renamed from: g */
    private final boolean f75258g;

    public ConstantBitrateSeekMap(long j3, long j4, int i3, int i4, boolean z2) {
        this.f75252a = j3;
        this.f75253b = j4;
        this.f75254c = i4 == -1 ? 1 : i4;
        this.f75256e = i3;
        this.f75258g = z2;
        if (j3 == -1) {
            this.f75255d = -1L;
            this.f75257f = C16907C.TIME_UNSET;
        } else {
            this.f75255d = j3 - j4;
            this.f75257f = m69309d(j3, j4, i3);
        }
    }

    /* JADX INFO: renamed from: b */
    private long m69308b(long j3) {
        long j4 = (j3 * ((long) this.f75256e)) / 8000000;
        int i3 = this.f75254c;
        long jMin = (j4 / ((long) i3)) * ((long) i3);
        long j5 = this.f75255d;
        if (j5 != -1) {
            jMin = Math.min(jMin, j5 - ((long) i3));
        }
        return this.f75253b + Math.max(jMin, 0L);
    }

    /* JADX INFO: renamed from: d */
    private static long m69309d(long j3, long j4, int i3) {
        return (Math.max(0L, j3 - j4) * 8000000) / ((long) i3);
    }

    /* JADX INFO: renamed from: c */
    public long m69310c(long j3) {
        return m69309d(j3, this.f75253b, this.f75256e);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75257f;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        if (this.f75255d == -1 && !this.f75258g) {
            return new SeekMap.SeekPoints(new SeekPoint(0L, this.f75253b));
        }
        long jM69308b = m69308b(j3);
        long jM69310c = m69310c(jM69308b);
        SeekPoint seekPoint = new SeekPoint(jM69310c, jM69308b);
        if (this.f75255d != -1 && jM69310c < j3) {
            int i3 = this.f75254c;
            if (((long) i3) + jM69308b < this.f75252a) {
                long j4 = jM69308b + ((long) i3);
                return new SeekMap.SeekPoints(seekPoint, new SeekPoint(m69310c(j4), j4));
            }
        }
        return new SeekMap.SeekPoints(seekPoint);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return this.f75255d != -1 || this.f75258g;
    }
}
