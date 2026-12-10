package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class IndexSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final long[] f75311a;

    /* JADX INFO: renamed from: b */
    private final long[] f75312b;

    /* JADX INFO: renamed from: c */
    private final long f75313c;

    /* JADX INFO: renamed from: d */
    private final boolean f75314d;

    public IndexSeekMap(long[] jArr, long[] jArr2, long j3) {
        Assertions.m73582a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z2 = length > 0;
        this.f75314d = z2;
        if (!z2 || jArr2[0] <= 0) {
            this.f75311a = jArr;
            this.f75312b = jArr2;
        } else {
            int i3 = length + 1;
            long[] jArr3 = new long[i3];
            this.f75311a = jArr3;
            long[] jArr4 = new long[i3];
            this.f75312b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f75313c = j3;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public long getDurationUs() {
        return this.f75313c;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        if (!this.f75314d) {
            return new SeekMap.SeekPoints(SeekPoint.f75320c);
        }
        int iM74033i = Util.m74033i(this.f75312b, j3, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f75312b[iM74033i], this.f75311a[iM74033i]);
        if (seekPoint.f75321a == j3 || iM74033i == this.f75312b.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM74033i + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f75312b[i3], this.f75311a[i3]));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    public boolean isSeekable() {
        return this.f75314d;
    }
}
