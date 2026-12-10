package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes13.dex */
class StreamManipulator {

    /* JADX INFO: renamed from: a */
    private byte[] f183905a;

    /* JADX INFO: renamed from: b */
    private int f183906b = 0;

    /* JADX INFO: renamed from: c */
    private int f183907c = 0;

    /* JADX INFO: renamed from: d */
    private int f183908d = 0;

    /* JADX INFO: renamed from: e */
    private int f183909e = 0;

    /* JADX INFO: renamed from: a */
    public int m161680a(byte[] bArr, int i3, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException("length negative");
        }
        if ((this.f183909e & 7) != 0) {
            throw new IllegalStateException("Bit buffer is not aligned!");
        }
        int i5 = 0;
        while (true) {
            int i6 = this.f183909e;
            if (i6 <= 0 || i4 <= 0) {
                break;
            }
            int i7 = this.f183908d;
            bArr[i3] = (byte) i7;
            this.f183908d = i7 >>> 8;
            this.f183909e = i6 - 8;
            i4--;
            i5++;
            i3++;
        }
        if (i4 == 0) {
            return i5;
        }
        int i8 = this.f183907c;
        int i9 = this.f183906b;
        int i10 = i8 - i9;
        if (i4 > i10) {
            i4 = i10;
        }
        System.arraycopy(this.f183905a, i9, bArr, i3, i4);
        int i11 = this.f183906b + i4;
        this.f183906b = i11;
        if (((i11 - this.f183907c) & 1) != 0) {
            byte[] bArr2 = this.f183905a;
            this.f183906b = i11 + 1;
            this.f183908d = bArr2[i11] & 255;
            this.f183909e = 8;
        }
        return i5 + i4;
    }

    /* JADX INFO: renamed from: b */
    public final void m161681b(int i3) {
        this.f183908d >>>= i3;
        this.f183909e -= i3;
    }

    /* JADX INFO: renamed from: c */
    public final int m161682c() {
        return this.f183909e;
    }

    /* JADX INFO: renamed from: d */
    public final int m161683d() {
        return (this.f183907c - this.f183906b) + (this.f183909e >> 3);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m161684e() {
        return this.f183906b == this.f183907c;
    }

    /* JADX INFO: renamed from: f */
    public final int m161685f(int i3) {
        int i4 = this.f183909e;
        if (i4 < i3) {
            int i5 = this.f183906b;
            if (i5 == this.f183907c) {
                return -1;
            }
            int i6 = this.f183908d;
            byte[] bArr = this.f183905a;
            int i7 = i5 + 1;
            this.f183906b = i7;
            int i8 = bArr[i5] & 255;
            this.f183906b = i5 + 2;
            this.f183908d = ((((bArr[i7] & 255) << 8) | i8) << i4) | i6;
            this.f183909e = i4 + 16;
        }
        return ((1 << i3) - 1) & this.f183908d;
    }

    /* JADX INFO: renamed from: g */
    public void m161686g() {
        this.f183909e = 0;
        this.f183908d = 0;
        this.f183907c = 0;
        this.f183906b = 0;
    }

    /* JADX INFO: renamed from: h */
    public void m161687h(byte[] bArr, int i3, int i4) {
        if (this.f183906b < this.f183907c) {
            throw new IllegalStateException("Old input was not completely processed");
        }
        int i5 = i3 + i4;
        if (i3 < 0 || i3 > i5 || i5 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        if ((i4 & 1) != 0) {
            int i6 = this.f183908d;
            int i7 = i3 + 1;
            int i8 = bArr[i3] & 255;
            int i9 = this.f183909e;
            this.f183908d = (i8 << i9) | i6;
            this.f183909e = i9 + 8;
            i3 = i7;
        }
        this.f183905a = bArr;
        this.f183906b = i3;
        this.f183907c = i5;
    }

    /* JADX INFO: renamed from: i */
    public void m161688i() {
        int i3 = this.f183908d;
        int i4 = this.f183909e;
        this.f183908d = i3 >> (i4 & 7);
        this.f183909e = i4 & (-8);
    }
}
