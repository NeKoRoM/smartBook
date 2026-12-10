package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class ChunkIndex implements SeekMap {

    /* JADX INFO: renamed from: a */
    public final int f75246a;

    /* JADX INFO: renamed from: b */
    public final int[] f75247b;

    /* JADX INFO: renamed from: c */
    public final long[] f75248c;

    /* JADX INFO: renamed from: d */
    public final long[] f75249d;

    /* JADX INFO: renamed from: e */
    public final long[] f75250e;

    /* JADX INFO: renamed from: f */
    private final long f75251f;

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f75247b = iArr;
        this.f75248c = jArr;
        this.f75249d = jArr2;
        this.f75250e = jArr3;
        int length = iArr.length;
        this.f75246a = length;
        if (length > 0) {
            this.f75251f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f75251f = 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m69307b(long j3) {
        return Util.m74033i(this.f75250e, j3, true, true);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75251f;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        int iM69307b = m69307b(j3);
        SeekPoint seekPoint = new SeekPoint(this.f75250e[iM69307b], this.f75248c[iM69307b]);
        if (seekPoint.f75321a >= j3 || iM69307b == this.f75246a - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM69307b + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f75250e[i3], this.f75248c[i3]));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f75246a + ", sizes=" + Arrays.toString(this.f75247b) + ", offsets=" + Arrays.toString(this.f75248c) + ", timeUs=" + Arrays.toString(this.f75250e) + ", durationsUs=" + Arrays.toString(this.f75249d) + ")";
    }
}
