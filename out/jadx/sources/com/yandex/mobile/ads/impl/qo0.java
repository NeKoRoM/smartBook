package com.yandex.mobile.ads.impl;

import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public final class qo0 {

    /* JADX INFO: renamed from: a */
    private int f157376a;

    /* JADX INFO: renamed from: b */
    private long[] f157377b;

    public qo0() {
        this(0);
    }

    public qo0(int i3) {
        this.f157377b = new long[32];
    }

    /* JADX INFO: renamed from: a */
    public final int m140104a() {
        return this.f157376a;
    }

    /* JADX INFO: renamed from: a */
    public final long m140105a(int i3) {
        if (i3 >= 0 && i3 < this.f157376a) {
            return this.f157377b[i3];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i3 + ", size is " + this.f157376a);
    }

    /* JADX INFO: renamed from: a */
    public final void m140106a(long j3) {
        int i3 = this.f157376a;
        long[] jArr = this.f157377b;
        if (i3 == jArr.length) {
            this.f157377b = Arrays.copyOf(jArr, i3 * 2);
        }
        long[] jArr2 = this.f157377b;
        int i4 = this.f157376a;
        this.f157376a = i4 + 1;
        jArr2[i4] = j3;
    }

    /* JADX INFO: renamed from: b */
    public final long[] m140107b() {
        return Arrays.copyOf(this.f157377b, this.f157376a);
    }
}
