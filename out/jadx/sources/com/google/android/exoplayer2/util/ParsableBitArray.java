package com.google.android.exoplayer2.util;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class ParsableBitArray {

    /* JADX INFO: renamed from: a */
    public byte[] f80562a;

    /* JADX INFO: renamed from: b */
    private int f80563b;

    /* JADX INFO: renamed from: c */
    private int f80564c;

    /* JADX INFO: renamed from: d */
    private int f80565d;

    public ParsableBitArray() {
        this.f80562a = Util.f80622f;
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i3) {
        this.f80562a = bArr;
        this.f80565d = i3;
    }

    /* JADX INFO: renamed from: a */
    private void m73810a() {
        int i3;
        int i4 = this.f80563b;
        Assertions.m73588g(i4 >= 0 && (i4 < (i3 = this.f80565d) || (i4 == i3 && this.f80564c == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m73811b() {
        return ((this.f80565d - this.f80563b) * 8) - this.f80564c;
    }

    /* JADX INFO: renamed from: c */
    public void m73812c() {
        if (this.f80564c == 0) {
            return;
        }
        this.f80564c = 0;
        this.f80563b++;
        m73810a();
    }

    /* JADX INFO: renamed from: d */
    public int m73813d() {
        Assertions.m73588g(this.f80564c == 0);
        return this.f80563b;
    }

    /* JADX INFO: renamed from: e */
    public int m73814e() {
        return (this.f80563b * 8) + this.f80564c;
    }

    /* JADX INFO: renamed from: f */
    public void m73815f(int i3, int i4) {
        if (i4 < 32) {
            i3 &= (1 << i4) - 1;
        }
        int iMin = Math.min(8 - this.f80564c, i4);
        int i5 = this.f80564c;
        int i6 = (8 - i5) - iMin;
        byte[] bArr = this.f80562a;
        int i7 = this.f80563b;
        byte b3 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr[i7]);
        bArr[i7] = b3;
        int i8 = i4 - iMin;
        bArr[i7] = (byte) (b3 | ((i3 >>> i8) << i6));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.f80562a[i9] = (byte) (i3 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.f80562a;
        byte b4 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b4;
        bArr2[i9] = (byte) (((i3 & ((1 << i8) - 1)) << i10) | b4);
        m73827r(i4);
        m73810a();
    }

    /* JADX INFO: renamed from: g */
    public boolean m73816g() {
        boolean z2 = (this.f80562a[this.f80563b] & (128 >> this.f80564c)) != 0;
        m73826q();
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public int m73817h(int i3) {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        this.f80564c += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f80564c;
            if (i4 <= 8) {
                break;
            }
            int i6 = i4 - 8;
            this.f80564c = i6;
            byte[] bArr = this.f80562a;
            int i7 = this.f80563b;
            this.f80563b = i7 + 1;
            i5 |= (bArr[i7] & 255) << i6;
        }
        byte[] bArr2 = this.f80562a;
        int i8 = this.f80563b;
        int i9 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i8] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f80564c = 0;
            this.f80563b = i8 + 1;
        }
        m73810a();
        return i9;
    }

    /* JADX INFO: renamed from: i */
    public void m73818i(byte[] bArr, int i3, int i4) {
        int i5 = (i4 >> 3) + i3;
        while (i3 < i5) {
            byte[] bArr2 = this.f80562a;
            int i6 = this.f80563b;
            int i7 = i6 + 1;
            this.f80563b = i7;
            byte b3 = bArr2[i6];
            int i8 = this.f80564c;
            byte b4 = (byte) (b3 << i8);
            bArr[i3] = b4;
            bArr[i3] = (byte) (((255 & bArr2[i7]) >> (8 - i8)) | b4);
            i3++;
        }
        int i9 = i4 & 7;
        if (i9 == 0) {
            return;
        }
        byte b5 = (byte) (bArr[i5] & (255 >> i9));
        bArr[i5] = b5;
        int i10 = this.f80564c;
        if (i10 + i9 > 8) {
            byte[] bArr3 = this.f80562a;
            int i11 = this.f80563b;
            this.f80563b = i11 + 1;
            bArr[i5] = (byte) (b5 | ((bArr3[i11] & 255) << i10));
            this.f80564c = i10 - 8;
        }
        int i12 = this.f80564c + i9;
        this.f80564c = i12;
        byte[] bArr4 = this.f80562a;
        int i13 = this.f80563b;
        bArr[i5] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i9))) | bArr[i5]);
        if (i12 == 8) {
            this.f80564c = 0;
            this.f80563b = i13 + 1;
        }
        m73810a();
    }

    /* JADX INFO: renamed from: j */
    public long m73819j(int i3) {
        return i3 <= 32 ? Util.m74026f1(m73817h(i3)) : Util.m74023e1(m73817h(i3 - 32), m73817h(32));
    }

    /* JADX INFO: renamed from: k */
    public void m73820k(byte[] bArr, int i3, int i4) {
        Assertions.m73588g(this.f80564c == 0);
        System.arraycopy(this.f80562a, this.f80563b, bArr, i3, i4);
        this.f80563b += i4;
        m73810a();
    }

    /* JADX INFO: renamed from: l */
    public String m73821l(int i3, Charset charset) {
        byte[] bArr = new byte[i3];
        m73820k(bArr, 0, i3);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: m */
    public void m73822m(ParsableByteArray parsableByteArray) {
        m73824o(parsableByteArray.m73858e(), parsableByteArray.m73860g());
        m73825p(parsableByteArray.m73859f() * 8);
    }

    /* JADX INFO: renamed from: n */
    public void m73823n(byte[] bArr) {
        m73824o(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: o */
    public void m73824o(byte[] bArr, int i3) {
        this.f80562a = bArr;
        this.f80563b = 0;
        this.f80564c = 0;
        this.f80565d = i3;
    }

    /* JADX INFO: renamed from: p */
    public void m73825p(int i3) {
        int i4 = i3 / 8;
        this.f80563b = i4;
        this.f80564c = i3 - (i4 * 8);
        m73810a();
    }

    /* JADX INFO: renamed from: q */
    public void m73826q() {
        int i3 = this.f80564c + 1;
        this.f80564c = i3;
        if (i3 == 8) {
            this.f80564c = 0;
            this.f80563b++;
        }
        m73810a();
    }

    /* JADX INFO: renamed from: r */
    public void m73827r(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f80563b + i4;
        this.f80563b = i5;
        int i6 = this.f80564c + (i3 - (i4 * 8));
        this.f80564c = i6;
        if (i6 > 7) {
            this.f80563b = i5 + 1;
            this.f80564c = i6 - 8;
        }
        m73810a();
    }

    /* JADX INFO: renamed from: s */
    public void m73828s(int i3) {
        Assertions.m73588g(this.f80564c == 0);
        this.f80563b += i3;
        m73810a();
    }
}
