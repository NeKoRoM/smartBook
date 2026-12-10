package androidx.media3.extractor;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes3.dex */
@UnstableApi
public final class IndexSeekMap implements SeekMap {

    /* JADX INFO: renamed from: a */
    private final long[] f44066a;

    /* JADX INFO: renamed from: b */
    private final long[] f44067b;

    /* JADX INFO: renamed from: c */
    private final long f44068c;

    /* JADX INFO: renamed from: d */
    private final boolean f44069d;

    public IndexSeekMap(long[] jArr, long[] jArr2, long j3) {
        Assertions.m32640a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z2 = length > 0;
        this.f44069d = z2;
        if (!z2 || jArr2[0] <= 0) {
            this.f44066a = jArr;
            this.f44067b = jArr2;
        } else {
            int i3 = length + 1;
            long[] jArr3 = new long[i3];
            this.f44066a = jArr3;
            long[] jArr4 = new long[i3];
            this.f44067b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.f44068c = j3;
    }

    @Override // androidx.media3.extractor.SeekMap
    public long getDurationUs() {
        return this.f44068c;
    }

    @Override // androidx.media3.extractor.SeekMap
    public SeekMap.SeekPoints getSeekPoints(long j3) {
        if (!this.f44069d) {
            return new SeekMap.SeekPoints(SeekPoint.f44089c);
        }
        int iM32996h = Util.m32996h(this.f44067b, j3, true, true);
        SeekPoint seekPoint = new SeekPoint(this.f44067b[iM32996h], this.f44066a[iM32996h]);
        if (seekPoint.f44090a == j3 || iM32996h == this.f44067b.length - 1) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        int i3 = iM32996h + 1;
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(this.f44067b[i3], this.f44066a[i3]));
    }

    @Override // androidx.media3.extractor.SeekMap
    public boolean isSeekable() {
        return this.f44069d;
    }
}
