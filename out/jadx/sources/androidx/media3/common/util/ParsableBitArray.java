package androidx.media3.common.util;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class ParsableBitArray {

    /* JADX INFO: renamed from: a */
    public byte[] f39910a;

    /* JADX INFO: renamed from: b */
    private int f39911b;

    /* JADX INFO: renamed from: c */
    private int f39912c;

    /* JADX INFO: renamed from: d */
    private int f39913d;

    public ParsableBitArray() {
        this.f39910a = Util.f39948f;
    }

    public ParsableBitArray(byte[] bArr) {
        this(bArr, bArr.length);
    }

    public ParsableBitArray(byte[] bArr, int i3) {
        this.f39910a = bArr;
        this.f39913d = i3;
    }

    /* JADX INFO: renamed from: a */
    private void m32809a() {
        int i3;
        int i4 = this.f39911b;
        Assertions.m32646g(i4 >= 0 && (i4 < (i3 = this.f39913d) || (i4 == i3 && this.f39912c == 0)));
    }

    /* JADX INFO: renamed from: b */
    public int m32810b() {
        return ((this.f39913d - this.f39911b) * 8) - this.f39912c;
    }

    /* JADX INFO: renamed from: c */
    public void m32811c() {
        if (this.f39912c == 0) {
            return;
        }
        this.f39912c = 0;
        this.f39911b++;
        m32809a();
    }

    /* JADX INFO: renamed from: d */
    public int m32812d() {
        Assertions.m32646g(this.f39912c == 0);
        return this.f39911b;
    }

    /* JADX INFO: renamed from: e */
    public int m32813e() {
        return (this.f39911b * 8) + this.f39912c;
    }

    /* JADX INFO: renamed from: f */
    public void m32814f(int i3, int i4) {
        if (i4 < 32) {
            i3 &= (1 << i4) - 1;
        }
        int iMin = Math.min(8 - this.f39912c, i4);
        int i5 = this.f39912c;
        int i6 = (8 - i5) - iMin;
        byte[] bArr = this.f39910a;
        int i7 = this.f39911b;
        byte b3 = (byte) (((65280 >> i5) | ((1 << i6) - 1)) & bArr[i7]);
        bArr[i7] = b3;
        int i8 = i4 - iMin;
        bArr[i7] = (byte) (b3 | ((i3 >>> i8) << i6));
        int i9 = i7 + 1;
        while (i8 > 8) {
            this.f39910a[i9] = (byte) (i3 >>> (i8 - 8));
            i8 -= 8;
            i9++;
        }
        int i10 = 8 - i8;
        byte[] bArr2 = this.f39910a;
        byte b4 = (byte) (bArr2[i9] & ((1 << i10) - 1));
        bArr2[i9] = b4;
        bArr2[i9] = (byte) (((i3 & ((1 << i8) - 1)) << i10) | b4);
        m32826r(i4);
        m32809a();
    }

    /* JADX INFO: renamed from: g */
    public boolean m32815g() {
        boolean z2 = (this.f39910a[this.f39911b] & (128 >> this.f39912c)) != 0;
        m32825q();
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public int m32816h(int i3) {
        int i4;
        if (i3 == 0) {
            return 0;
        }
        this.f39912c += i3;
        int i5 = 0;
        while (true) {
            i4 = this.f39912c;
            if (i4 <= 8) {
                break;
            }
            int i6 = i4 - 8;
            this.f39912c = i6;
            byte[] bArr = this.f39910a;
            int i7 = this.f39911b;
            this.f39911b = i7 + 1;
            i5 |= (bArr[i7] & 255) << i6;
        }
        byte[] bArr2 = this.f39910a;
        int i8 = this.f39911b;
        int i9 = ((-1) >>> (32 - i3)) & (i5 | ((bArr2[i8] & 255) >> (8 - i4)));
        if (i4 == 8) {
            this.f39912c = 0;
            this.f39911b = i8 + 1;
        }
        m32809a();
        return i9;
    }

    /* JADX INFO: renamed from: i */
    public void m32817i(byte[] bArr, int i3, int i4) {
        int i5 = (i4 >> 3) + i3;
        while (i3 < i5) {
            byte[] bArr2 = this.f39910a;
            int i6 = this.f39911b;
            int i7 = i6 + 1;
            this.f39911b = i7;
            byte b3 = bArr2[i6];
            int i8 = this.f39912c;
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
        int i10 = this.f39912c;
        if (i10 + i9 > 8) {
            byte[] bArr3 = this.f39910a;
            int i11 = this.f39911b;
            this.f39911b = i11 + 1;
            bArr[i5] = (byte) (b5 | ((bArr3[i11] & 255) << i10));
            this.f39912c = i10 - 8;
        }
        int i12 = this.f39912c + i9;
        this.f39912c = i12;
        byte[] bArr4 = this.f39910a;
        int i13 = this.f39911b;
        bArr[i5] = (byte) (((byte) (((255 & bArr4[i13]) >> (8 - i12)) << (8 - i9))) | bArr[i5]);
        if (i12 == 8) {
            this.f39912c = 0;
            this.f39911b = i13 + 1;
        }
        m32809a();
    }

    /* JADX INFO: renamed from: j */
    public long m32818j(int i3) {
        return i3 <= 32 ? Util.m33010l1(m32816h(i3)) : Util.m33007k1(m32816h(i3 - 32), m32816h(32));
    }

    /* JADX INFO: renamed from: k */
    public void m32819k(byte[] bArr, int i3, int i4) {
        Assertions.m32646g(this.f39912c == 0);
        System.arraycopy(this.f39910a, this.f39911b, bArr, i3, i4);
        this.f39911b += i4;
        m32809a();
    }

    /* JADX INFO: renamed from: l */
    public String m32820l(int i3, Charset charset) {
        byte[] bArr = new byte[i3];
        m32819k(bArr, 0, i3);
        return new String(bArr, charset);
    }

    /* JADX INFO: renamed from: m */
    public void m32821m(ParsableByteArray parsableByteArray) {
        m32823o(parsableByteArray.m32857e(), parsableByteArray.m32859g());
        m32824p(parsableByteArray.m32858f() * 8);
    }

    /* JADX INFO: renamed from: n */
    public void m32822n(byte[] bArr) {
        m32823o(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: o */
    public void m32823o(byte[] bArr, int i3) {
        this.f39910a = bArr;
        this.f39911b = 0;
        this.f39912c = 0;
        this.f39913d = i3;
    }

    /* JADX INFO: renamed from: p */
    public void m32824p(int i3) {
        int i4 = i3 / 8;
        this.f39911b = i4;
        this.f39912c = i3 - (i4 * 8);
        m32809a();
    }

    /* JADX INFO: renamed from: q */
    public void m32825q() {
        int i3 = this.f39912c + 1;
        this.f39912c = i3;
        if (i3 == 8) {
            this.f39912c = 0;
            this.f39911b++;
        }
        m32809a();
    }

    /* JADX INFO: renamed from: r */
    public void m32826r(int i3) {
        int i4 = i3 / 8;
        int i5 = this.f39911b + i4;
        this.f39911b = i5;
        int i6 = this.f39912c + (i3 - (i4 * 8));
        this.f39912c = i6;
        if (i6 > 7) {
            this.f39911b = i5 + 1;
            this.f39912c = i6 - 8;
        }
        m32809a();
    }

    /* JADX INFO: renamed from: s */
    public void m32827s(int i3) {
        Assertions.m32646g(this.f39912c == 0);
        this.f39911b += i3;
        m32809a();
    }
}
