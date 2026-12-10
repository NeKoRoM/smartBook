package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class ChunkIndex implements SeekMap {

    /* JADX INFO: renamed from: a */
    public final int f43980a;

    /* JADX INFO: renamed from: b */
    public final int[] f43981b;

    /* JADX INFO: renamed from: c */
    public final long[] f43982c;

    /* JADX INFO: renamed from: d */
    public final long[] f43983d;

    /* JADX INFO: renamed from: e */
    public final long[] f43984e;

    /* JADX INFO: renamed from: f */
    private final long f43985f;

    public ChunkIndex(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f43981b = iArr;
        this.f43982c = jArr;
        this.f43983d = jArr2;
        this.f43984e = jArr3;
        int length = iArr.length;
        this.f43980a = length;
        if (length > 0) {
            this.f43985f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f43985f = 0L;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m37226b(long j3) {
        return Util.m32996h(this.f43984e, j3, true, true);
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f43985f;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        int iM37226b = m37226b(j3);
        SeekPoint seekPoint = new SeekPoint(this.f43984e[iM37226b], this.f43982c[iM37226b]);
        if (seekPoint.f44090a >= j3 || iM37226b == this.f43980a - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM37226b + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f43984e[i3], this.f43982c[i3]));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return true;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f43980a + ", sizes=" + Arrays.toString(this.f43981b) + ", offsets=" + Arrays.toString(this.f43982c) + ", timeUs=" + Arrays.toString(this.f43984e) + ", durationsUs=" + Arrays.toString(this.f43983d) + ")";
    }
}
