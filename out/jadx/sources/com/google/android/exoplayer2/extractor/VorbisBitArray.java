package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Assertions;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public final class VorbisBitArray {

    /* JADX INFO: renamed from: a */
    private final byte[] f75334a;

    /* JADX INFO: renamed from: b */
    private final int f75335b;

    /* JADX INFO: renamed from: c */
    private int f75336c;

    /* JADX INFO: renamed from: d */
    private int f75337d;

    public VorbisBitArray(byte[] bArr) {
        this.f75334a = bArr;
        this.f75335b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    private void m69383a() {
        int i3;
        int i4 = this.f75336c;
        Assertions.m73588g(i4 >= 0 && (i4 < (i3 = this.f75335b) || (i4 == i3 && this.f75337d == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m69384b() {
        return (this.f75336c * 8) + this.f75337d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m69385c() {
        boolean z2 = (((this.f75334a[this.f75336c] & 255) >> this.f75337d) & 1) == 1;
        m69387e(1);
        return z2;
    }

    /* JADX INFO: renamed from: d */
    public int m69386d(int i3) {
        int i4 = this.f75336c;
        int iMin = Math.min(i3, 8 - this.f75337d);
        int i5 = i4 + 1;
        int i6 = ((this.f75334a[i4] & 255) >> this.f75337d) & (255 >> (8 - iMin));
        while (iMin < i3) {
            i6 |= (this.f75334a[i5] & 255) << iMin;
            iMin += 8;
            i5++;
        }
        int i7 = i6 & ((-1) >>> (32 - i3));
        m69387e(i3);
        return i7;
    }

    /* JADX INFO: renamed from: e */
    public void m69387e(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f75336c + i4;
        this.f75336c = i5;
        int i6 = this.f75337d + (i3 - (i4 * 8));
        this.f75337d = i6;
        if (i6 > 7) {
            this.f75336c = i5 + 1;
            this.f75337d = i6 - 8;
        }
        m69383a();
    }
}
