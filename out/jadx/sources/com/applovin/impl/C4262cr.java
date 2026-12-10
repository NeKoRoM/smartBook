package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.cr */
/* JADX INFO: loaded from: classes11.dex */
public final class C4262cr {

    /* JADX INFO: renamed from: a */
    private final byte[] f53746a;

    /* JADX INFO: renamed from: b */
    private final int f53747b;

    /* JADX INFO: renamed from: c */
    private int f53748c;

    /* JADX INFO: renamed from: d */
    private int f53749d;

    public C4262cr(byte[] bArr) {
        this.f53746a = bArr;
        this.f53747b = bArr.length;
    }

    /* JADX INFO: renamed from: a */
    private void m47020a() {
        int i3;
        int i4 = this.f53748c;
        AbstractC4198b1.m46369b(i4 >= 0 && (i4 < (i3 = this.f53747b) || (i4 == i3 && this.f53749d == 0)));
    }

    /* JADX INFO: renamed from: a */
    public int m47021a(int i3) {
        int i4 = this.f53748c;
        int iMin = Math.min(i3, 8 - this.f53749d);
        int i5 = i4 + 1;
        int i6 = ((this.f53746a[i4] & 255) >> this.f53749d) & (255 >> (8 - iMin));
        while (iMin < i3) {
            i6 |= (this.f53746a[i5] & 255) << iMin;
            iMin += 8;
            i5++;
        }
        int i7 = i6 & ((-1) >>> (32 - i3));
        m47023b(i3);
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public int m47022b() {
        return (this.f53748c * 8) + this.f53749d;
    }

    /* JADX INFO: renamed from: b */
    public void m47023b(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f53748c + i4;
        this.f53748c = i5;
        int i6 = this.f53749d + (i3 - (i4 * 8));
        this.f53749d = i6;
        if (i6 > 7) {
            this.f53748c = i5 + 1;
            this.f53749d = i6 - 8;
        }
        m47020a();
    }

    /* JADX INFO: renamed from: c */
    public boolean m47024c() {
        boolean z2 = (((this.f53746a[this.f53748c] & 255) >> this.f53749d) & 1) == 1;
        m47023b(1);
        return z2;
    }
}
