package com.yandex.mobile.ads.impl;

/* JADX INFO: loaded from: classes3.dex */
public final class cb2 {

    /* JADX INFO: renamed from: a */
    private final byte[] f150924a;

    /* JADX INFO: renamed from: b */
    private final int f150925b;

    /* JADX INFO: renamed from: c */
    private int f150926c;

    /* JADX INFO: renamed from: d */
    private int f150927d;

    public cb2(byte[] bArr) {
        this.f150924a = bArr;
        this.f150925b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public final int m134861a() {
        return (this.f150926c * 8) + this.f150927d;
    }

    /* JADX INFO: renamed from: a */
    public final int m134862a(int i3) {
        int i4 = this.f150926c;
        int iMin = Math.min(i3, 8 - this.f150927d);
        int i5 = i4 + 1;
        int i6 = ((this.f150924a[i4] & 255) >> this.f150927d) & (255 >> (8 - iMin));
        while (iMin < i3) {
            i6 |= (this.f150924a[i5] & 255) << iMin;
            iMin += 8;
            i5++;
        }
        int i7 = i6 & ((-1) >>> (32 - i3));
        m134863b(i3);
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public final void m134863b(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f150926c + i4;
        this.f150926c = i5;
        int i6 = (i3 - (i4 * 8)) + this.f150927d;
        this.f150927d = i6;
        if (i6 > 7) {
            this.f150926c = i5 + 1;
            this.f150927d = i6 - 8;
        }
        int i7 = this.f150926c;
        if (i7 >= 0) {
            int i8 = this.f150925b;
            if (i7 < i8) {
                return;
            }
            if (i7 == i8 && this.f150927d == 0) {
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m134864b() {
        boolean z2 = (((this.f150924a[this.f150926c] & 255) >> this.f150927d) & 1) == 1;
        m134863b(1);
        return z2;
    }
}
