package com.yandex.mobile.ads.impl;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
public final class ba1 {

    /* JADX INFO: renamed from: a */
    public byte[] f150263a;

    /* JADX INFO: renamed from: b */
    private int f150264b;

    /* JADX INFO: renamed from: c */
    private int f150265c;

    /* JADX INFO: renamed from: d */
    private int f150266d;

    public ba1() {
        this.f150263a = u12.f159074f;
    }

    public ba1(int i3, byte[] bArr) {
        this.f150263a = bArr;
        this.f150266d = i3;
    }

    public ba1(byte[] bArr) {
        this(bArr.length, bArr);
    }

    /* JADX INFO: renamed from: a */
    private void m134263a() {
        int i3 = this.f150264b;
        if (i3 >= 0) {
            int i4 = this.f150266d;
            if (i3 < i4) {
                return;
            }
            if (i3 == i4 && this.f150265c == 0) {
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public final String m134264a(int i3, Charset charset) {
        byte[] bArr = new byte[i3];
        m134270b(bArr, i3);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: a */
    public final void m134265a(int i3) {
        int i4 = i3 & 16383;
        int iMin = Math.min(8 - this.f150265c, 14);
        int i5 = this.f150265c;
        int i6 = (8 - i5) - iMin;
        byte[] bArr = this.f150263a;
        int i7 = this.f150264b;
        byte b3 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr[i7]);
        bArr[i7] = b3;
        int i8 = 14 - iMin;
        bArr[i7] = (byte) (b3 | ((i4 >>> i8) << i6));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.f150263a[i9] = (byte) (i4 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.f150263a;
        byte b4 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b4;
        bArr2[i9] = (byte) (((i4 & ((1 << i8) - 1)) << i10) | b4);
        m134274d(14);
        m134263a();
    }

    /* JADX INFO: renamed from: a */
    public final void m134266a(int i3, byte[] bArr) {
        this.f150263a = bArr;
        this.f150264b = 0;
        this.f150265c = 0;
        this.f150266d = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m134267a(byte[] bArr, int i3) {
        int i4 = i3 >> 3;
        for (int i5 = 0; i5 < i4; i5++) {
            byte[] bArr2 = this.f150263a;
            int i6 = this.f150264b;
            int i7 = i6 + 1;
            this.f150264b = i7;
            byte b3 = bArr2[i6];
            int i8 = this.f150265c;
            byte b4 = (byte) (b3 << i8);
            bArr[i5] = b4;
            bArr[i5] = (byte) (((255 & bArr2[i7]) >> (8 - i8)) | b4);
        }
        int i9 = i3 & 7;
        if (i9 == 0) {
            return;
        }
        byte b5 = (byte) (bArr[i4] & (255 >> i9));
        bArr[i4] = b5;
        int i10 = this.f150265c;
        if (i10 + i9 > 8) {
            byte[] bArr3 = this.f150263a;
            int i11 = this.f150264b;
            this.f150264b = i11 + 1;
            bArr[i4] = (byte) (b5 | ((bArr3[i11] & 255) << i10));
            this.f150265c = i10 - 8;
        }
        int i12 = this.f150265c + i9;
        this.f150265c = i12;
        byte[] bArr4 = this.f150263a;
        int i13 = this.f150264b;
        bArr[i4] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i9))) | bArr[i4]);
        if (i12 == 8) {
            this.f150265c = 0;
            this.f150264b = i13 + 1;
        }
        m134263a();
    }

    /* JADX INFO: renamed from: b */
    public final int m134268b() {
        return ((this.f150266d - this.f150264b) * 8) - this.f150265c;
    }

    /* JADX INFO: renamed from: b */
    public final int m134269b(int i3) {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        this.f150265c += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f150265c;
            if (i4 <= 8) {
                break;
            }
            int i6 = i4 - 8;
            this.f150265c = i6;
            byte[] bArr = this.f150263a;
            int i7 = this.f150264b;
            this.f150264b = i7 + 1;
            i5 |= (bArr[i7] & 255) << i6;
        }
        byte[] bArr2 = this.f150263a;
        int i8 = this.f150264b;
        int i9 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i8] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f150265c = 0;
            this.f150264b = i8 + 1;
        }
        m134263a();
        return i9;
    }

    /* JADX INFO: renamed from: b */
    public final void m134270b(byte[] bArr, int i3) {
        if (this.f150265c != 0) {
            throw new IllegalStateException();
        }
        System.arraycopy(this.f150263a, this.f150264b, bArr, 0, i3);
        this.f150264b += i3;
        m134263a();
    }

    /* JADX INFO: renamed from: c */
    public final void m134271c() {
        if (this.f150265c == 0) {
            return;
        }
        this.f150265c = 0;
        this.f150264b++;
        m134263a();
    }

    /* JADX INFO: renamed from: c */
    public final void m134272c(int i3) {
        int i4 = i3 / 8;
        this.f150264b = i4;
        this.f150265c = i3 - (i4 * 8);
        m134263a();
    }

    /* JADX INFO: renamed from: d */
    public final int m134273d() {
        if (this.f150265c == 0) {
            return this.f150264b;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: d */
    public final void m134274d(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f150264b + i4;
        this.f150264b = i5;
        int i6 = (i3 - (i4 * 8)) + this.f150265c;
        this.f150265c = i6;
        if (i6 > 7) {
            this.f150264b = i5 + 1;
            this.f150265c = i6 - 8;
        }
        m134263a();
    }

    /* JADX INFO: renamed from: e */
    public final int m134275e() {
        return (this.f150264b * 8) + this.f150265c;
    }

    /* JADX INFO: renamed from: e */
    public final void m134276e(int i3) {
        if (this.f150265c != 0) {
            throw new IllegalStateException();
        }
        this.f150264b += i3;
        m134263a();
    }

    /* JADX INFO: renamed from: f */
    public final boolean m134277f() {
        boolean z2 = (this.f150263a[this.f150264b] & (128 >> this.f150265c)) != 0;
        m134279h();
        return z2;
    }

    /* JADX INFO: renamed from: g */
    public final long m134278g() {
        int iM134269b = m134269b(4);
        int iM134269b2 = m134269b(32);
        int i3 = u12.f159069a;
        return ((((long) iM134269b) & 4294967295L) << 32) | (((long) iM134269b2) & 4294967295L);
    }

    /* JADX INFO: renamed from: h */
    public final void m134279h() {
        int i3 = this.f150265c + 1;
        this.f150265c = i3;
        if (i3 == 8) {
            this.f150265c = 0;
            this.f150264b++;
        }
        m134263a();
    }
}
