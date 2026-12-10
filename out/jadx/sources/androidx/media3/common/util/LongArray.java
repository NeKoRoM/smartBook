package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public final class LongArray {

    /* JADX INFO: renamed from: a */
    private int f39896a;

    /* JADX INFO: renamed from: b */
    private long[] f39897b;

    public LongArray() {
        this(32);
    }

    public LongArray(int i3) {
        this.f39897b = new long[i3];
    }

    /* JADX INFO: renamed from: a */
    public void m32773a(long j3) {
        int i3 = this.f39896a;
        long[] jArr = this.f39897b;
        if (i3 == jArr.length) {
            this.f39897b = Arrays.copyOf(jArr, i3 * 2);
        }
        long[] jArr2 = this.f39897b;
        int i4 = this.f39896a;
        this.f39896a = i4 + 1;
        jArr2[i4] = j3;
    }

    /* JADX INFO: renamed from: b */
    public long m32774b(int i3) {
        if (i3 >= 0 && i3 < this.f39896a) {
            return this.f39897b[i3];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i3 + ", size is " + this.f39896a);
    }

    /* JADX INFO: renamed from: c */
    public int m32775c() {
        return this.f39896a;
    }
}
