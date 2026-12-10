package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class LongArray {

    /* JADX INFO: renamed from: a */
    private int f80508a;

    /* JADX INFO: renamed from: b */
    private long[] f80509b;

    public LongArray() {
        this(32);
    }

    public LongArray(int i3) {
        this.f80509b = new long[i3];
    }

    /* JADX INFO: renamed from: a */
    public void m73748a(long j3) {
        int i3 = this.f80508a;
        long[] jArr = this.f80509b;
        if (i3 == jArr.length) {
            this.f80509b = Arrays.copyOf(jArr, i3 * 2);
        }
        long[] jArr2 = this.f80509b;
        int i4 = this.f80508a;
        this.f80508a = i4 + 1;
        jArr2[i4] = j3;
    }

    /* JADX INFO: renamed from: b */
    public long m73749b(int i3) {
        if (i3 >= 0 && i3 < this.f80508a) {
            return this.f80509b[i3];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i3 + ", size is " + this.f80508a);
    }

    /* JADX INFO: renamed from: c */
    public int m73750c() {
        return this.f80508a;
    }

    /* JADX INFO: renamed from: d */
    public long[] m73751d() {
        return Arrays.copyOf(this.f80509b, this.f80508a);
    }
}
