package com.applovin.impl;

import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.qc */
/* JADX INFO: loaded from: classes8.dex */
public final class C4871qc {

    /* JADX INFO: renamed from: a */
    private int f57535a;

    /* JADX INFO: renamed from: b */
    private long[] f57536b;

    public C4871qc() {
        this(32);
    }

    public C4871qc(int i3) {
        this.f57536b = new long[i3];
    }

    /* JADX INFO: renamed from: a */
    public int m50833a() {
        return this.f57535a;
    }

    /* JADX INFO: renamed from: a */
    public long m50834a(int i3) {
        if (i3 >= 0 && i3 < this.f57535a) {
            return this.f57536b[i3];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i3 + ", size is " + this.f57535a);
    }

    /* JADX INFO: renamed from: a */
    public void m50835a(long j3) {
        int i3 = this.f57535a;
        long[] jArr = this.f57536b;
        if (i3 == jArr.length) {
            this.f57536b = Arrays.copyOf(jArr, i3 * 2);
        }
        long[] jArr2 = this.f57536b;
        int i4 = this.f57535a;
        this.f57535a = i4 + 1;
        jArr2[i4] = j3;
    }

    /* JADX INFO: renamed from: b */
    public long[] m50836b() {
        return Arrays.copyOf(this.f57536b, this.f57535a);
    }
}
