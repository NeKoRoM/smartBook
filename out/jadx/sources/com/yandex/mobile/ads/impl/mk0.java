package com.yandex.mobile.ads.impl;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes9.dex */
final class mk0 {

    /* JADX INFO: renamed from: a */
    private int f155562a = 0;

    /* JADX INFO: renamed from: b */
    private int f155563b = -1;

    /* JADX INFO: renamed from: c */
    private int f155564c = 0;

    /* JADX INFO: renamed from: d */
    private int[] f155565d = new int[16];

    /* JADX INFO: renamed from: e */
    private int f155566e = 15;

    /* JADX INFO: renamed from: a */
    public final void m138901a() {
        this.f155562a = 0;
        this.f155563b = -1;
        this.f155564c = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m138902a(int i3) {
        int i4 = this.f155564c;
        int[] iArr = this.f155565d;
        if (i4 == iArr.length) {
            int length = iArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            int[] iArr2 = new int[length];
            int length2 = iArr.length;
            int i5 = this.f155562a;
            int i6 = length2 - i5;
            System.arraycopy(iArr, i5, iArr2, 0, i6);
            System.arraycopy(this.f155565d, 0, iArr2, i6, i5);
            this.f155562a = 0;
            this.f155563b = this.f155564c - 1;
            this.f155565d = iArr2;
            this.f155566e = length - 1;
        }
        int i7 = (this.f155563b + 1) & this.f155566e;
        this.f155563b = i7;
        this.f155565d[i7] = i3;
        this.f155564c++;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m138903b() {
        return this.f155564c == 0;
    }

    /* JADX INFO: renamed from: c */
    public final int m138904c() {
        int i3 = this.f155564c;
        if (i3 == 0) {
            throw new NoSuchElementException();
        }
        int[] iArr = this.f155565d;
        int i4 = this.f155562a;
        int i5 = iArr[i4];
        this.f155562a = (i4 + 1) & this.f155566e;
        this.f155564c = i3 - 1;
        return i5;
    }
}
