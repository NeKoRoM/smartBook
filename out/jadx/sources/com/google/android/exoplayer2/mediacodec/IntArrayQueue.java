package com.google.android.exoplayer2.mediacodec;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
final class IntArrayQueue {

    /* JADX INFO: renamed from: a */
    private int f76421a = 0;

    /* JADX INFO: renamed from: b */
    private int f76422b = -1;

    /* JADX INFO: renamed from: c */
    private int f76423c = 0;

    /* JADX INFO: renamed from: d */
    private int[] f76424d;

    /* JADX INFO: renamed from: e */
    private int f76425e;

    public IntArrayQueue() {
        int[] iArr = new int[16];
        this.f76424d = iArr;
        this.f76425e = iArr.length - 1;
    }

    /* JADX INFO: renamed from: c */
    private void m70104c() {
        int[] iArr = this.f76424d;
        int length = iArr.length << 1;
        if (length < 0) {
            throw new IllegalStateException();
        }
        int[] iArr2 = new int[length];
        int length2 = iArr.length;
        int i3 = this.f76421a;
        int i4 = length2 - i3;
        System.arraycopy(iArr, i3, iArr2, 0, i4);
        System.arraycopy(this.f76424d, 0, iArr2, i4, i3);
        this.f76421a = 0;
        this.f76422b = this.f76423c - 1;
        this.f76424d = iArr2;
        this.f76425e = iArr2.length - 1;
    }

    /* JADX INFO: renamed from: a */
    public void m70105a(int i3) {
        if (this.f76423c == this.f76424d.length) {
            m70104c();
        }
        int i4 = (this.f76422b + 1) & this.f76425e;
        this.f76422b = i4;
        this.f76424d[i4] = i3;
        this.f76423c++;
    }

    /* JADX INFO: renamed from: b */
    public void m70106b() {
        this.f76421a = 0;
        this.f76422b = -1;
        this.f76423c = 0;
    }

    /* JADX INFO: renamed from: d */
    public boolean m70107d() {
        return this.f76423c == 0;
    }

    /* JADX INFO: renamed from: e */
    public int m70108e() {
        int i3 = this.f76423c;
        if (i3 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f76424d;
        int i4 = this.f76421a;
        int i5 = iArr[i4];
        this.f76421a = (i4 + 1) & this.f76425e;
        this.f76423c = i3 - 1;
        return i5;
    }
}
