package net.p414sf.jazzlib;

/* JADX INFO: loaded from: classes7.dex */
class DeflaterEngine implements DeflaterConstants {

    /* JADX INFO: renamed from: A */
    private final DeflaterPending f183804A;

    /* JADX INFO: renamed from: B */
    private final DeflaterHuffman f183805B;

    /* JADX INFO: renamed from: C */
    private final Adler32 f183806C;

    /* JADX INFO: renamed from: g */
    private int f183807g;

    /* JADX INFO: renamed from: h */
    private final short[] f183808h;

    /* JADX INFO: renamed from: i */
    private final short[] f183809i;

    /* JADX INFO: renamed from: j */
    private int f183810j;

    /* JADX INFO: renamed from: k */
    private int f183811k;

    /* JADX INFO: renamed from: l */
    private boolean f183812l;

    /* JADX INFO: renamed from: m */
    private int f183813m;

    /* JADX INFO: renamed from: n */
    private int f183814n;

    /* JADX INFO: renamed from: o */
    private int f183815o;

    /* JADX INFO: renamed from: p */
    private final byte[] f183816p;

    /* JADX INFO: renamed from: q */
    private int f183817q;

    /* JADX INFO: renamed from: r */
    private int f183818r;

    /* JADX INFO: renamed from: s */
    private int f183819s;

    /* JADX INFO: renamed from: t */
    private int f183820t;

    /* JADX INFO: renamed from: u */
    private int f183821u;

    /* JADX INFO: renamed from: v */
    private int f183822v;

    /* JADX INFO: renamed from: w */
    private byte[] f183823w;

    /* JADX INFO: renamed from: x */
    private int f183824x;

    /* JADX INFO: renamed from: y */
    private int f183825y;

    /* JADX INFO: renamed from: z */
    private int f183826z;

    /* JADX INFO: renamed from: b */
    private boolean m161606b(boolean z2, boolean z3) {
        int iM161611i;
        boolean z4 = false;
        if (this.f183815o < 262 && !z2) {
            return false;
        }
        while (true) {
            int i3 = this.f183815o;
            if (i3 < 262 && !z2) {
                return true;
            }
            if (i3 == 0) {
                DeflaterHuffman deflaterHuffman = this.f183805B;
                byte[] bArr = this.f183816p;
                int i4 = this.f183813m;
                deflaterHuffman.m161624d(bArr, i4, this.f183814n - i4, z3);
                this.f183813m = this.f183814n;
                return false;
            }
            if (this.f183814n > 65274) {
                m161612m();
            }
            if (this.f183815o < 3 || (iM161611i = m161611i()) == 0 || this.f183817q == 2 || this.f183814n - iM161611i > 32506 || !m161610f(iM161611i)) {
                this.f183805B.m161630k(this.f183816p[this.f183814n] & 255);
                this.f183814n++;
                this.f183815o--;
                if (this.f183805B.m161626f()) {
                    if (z3 && this.f183815o == 0) {
                        z4 = true;
                    }
                    DeflaterHuffman deflaterHuffman2 = this.f183805B;
                    byte[] bArr2 = this.f183816p;
                    int i5 = this.f183813m;
                    deflaterHuffman2.m161624d(bArr2, i5, this.f183814n - i5, z4);
                    this.f183813m = this.f183814n;
                    return !z4;
                }
            } else {
                this.f183805B.m161629j(this.f183814n - this.f183810j, this.f183811k);
                int i6 = this.f183815o;
                int i7 = this.f183811k;
                int i8 = i6 - i7;
                this.f183815o = i8;
                if (i7 > this.f183819s || i8 < 3) {
                    this.f183814n += i7;
                    if (i8 >= 2) {
                        m161613n();
                    }
                } else {
                    while (true) {
                        int i9 = this.f183811k - 1;
                        this.f183811k = i9;
                        if (i9 <= 0) {
                            break;
                        }
                        this.f183814n++;
                        m161611i();
                    }
                    this.f183814n++;
                }
                this.f183811k = 2;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m161607c(boolean z2, boolean z3) {
        int i3;
        boolean z4 = false;
        if (this.f183815o < 262 && !z2) {
            return false;
        }
        do {
            int i4 = this.f183815o;
            if (i4 < 262 && !z2) {
                return true;
            }
            if (i4 == 0) {
                if (this.f183812l) {
                    this.f183805B.m161630k(this.f183816p[this.f183814n - 1] & 255);
                }
                this.f183812l = false;
                DeflaterHuffman deflaterHuffman = this.f183805B;
                byte[] bArr = this.f183816p;
                int i5 = this.f183813m;
                deflaterHuffman.m161624d(bArr, i5, this.f183814n - i5, z3);
                this.f183813m = this.f183814n;
                return false;
            }
            if (this.f183814n >= 65274) {
                m161612m();
            }
            int i6 = this.f183810j;
            int i7 = this.f183811k;
            if (this.f183815o >= 3) {
                int iM161611i = m161611i();
                if (this.f183817q != 2 && iM161611i != 0 && this.f183814n - iM161611i <= 32506 && m161610f(iM161611i) && (i3 = this.f183811k) <= 5 && (this.f183817q == 1 || (i3 == 3 && this.f183814n - this.f183810j > 4096))) {
                    this.f183811k = 2;
                }
            }
            if (i7 < 3 || this.f183811k > i7) {
                if (this.f183812l) {
                    this.f183805B.m161630k(this.f183816p[this.f183814n - 1] & 255);
                }
                this.f183812l = true;
                this.f183814n++;
                this.f183815o--;
            } else {
                this.f183805B.m161629j((this.f183814n - 1) - i6, i7);
                int i8 = i7 - 2;
                do {
                    this.f183814n++;
                    int i9 = this.f183815o - 1;
                    this.f183815o = i9;
                    if (i9 >= 3) {
                        m161611i();
                    }
                    i8--;
                } while (i8 > 0);
                this.f183814n++;
                this.f183815o--;
                this.f183812l = false;
                this.f183811k = 2;
            }
        } while (!this.f183805B.m161626f());
        int i10 = this.f183814n;
        int i11 = this.f183813m;
        int i12 = i10 - i11;
        boolean z5 = this.f183812l;
        if (z5) {
            i12--;
        }
        if (z3 && this.f183815o == 0 && !z5) {
            z4 = true;
        }
        this.f183805B.m161624d(this.f183816p, i11, i12, z4);
        this.f183813m += i12;
        return !z4;
    }

    /* JADX INFO: renamed from: d */
    private boolean m161608d(boolean z2, boolean z3) {
        if (!z2 && this.f183815o == 0) {
            return false;
        }
        int i3 = this.f183814n + this.f183815o;
        this.f183814n = i3;
        this.f183815o = 0;
        int i4 = this.f183813m;
        int i5 = i3 - i4;
        int i6 = DeflaterConstants.f183798a;
        if (i5 < i6 && ((i4 >= 32768 || i5 < 32506) && !z2)) {
            return true;
        }
        if (i5 > i6) {
            i5 = i6;
            z3 = false;
        }
        this.f183805B.m161625e(this.f183816p, i4, i5, z3);
        this.f183813m += i5;
        return !z3;
    }

    /* JADX INFO: renamed from: e */
    private void m161609e() {
        int i3;
        int i4;
        int i5;
        if (this.f183814n >= 65274) {
            m161612m();
        }
        while (true) {
            i3 = this.f183815o;
            if (i3 >= 262 || (i4 = this.f183825y) >= (i5 = this.f183826z)) {
                break;
            }
            int i6 = this.f183814n;
            int i7 = (65536 - i3) - i6;
            if (i7 > i5 - i4) {
                i7 = i5 - i4;
            }
            System.arraycopy(this.f183823w, i4, this.f183816p, i6 + i3, i7);
            this.f183806C.update(this.f183823w, this.f183825y, i7);
            this.f183825y += i7;
            this.f183824x += i7;
            this.f183815o += i7;
        }
        if (i3 >= 3) {
            m161613n();
        }
    }

    /* JADX INFO: renamed from: f */
    private boolean m161610f(int i3) {
        byte[] bArr;
        int i4;
        int i5;
        int i6 = this.f183818r;
        int i7 = this.f183820t;
        short[] sArr = this.f183809i;
        int i8 = this.f183814n;
        int i9 = this.f183811k;
        int i10 = i8 + i9;
        int iMax = Math.max(i9, 2);
        int iMax2 = Math.max(this.f183814n - 32506, 0);
        int i11 = i8 + 257;
        byte[] bArr2 = this.f183816p;
        byte b3 = bArr2[i10 - 1];
        byte b4 = bArr2[i10];
        if (iMax >= this.f183821u) {
            i6 >>= 2;
        }
        int i12 = this.f183815o;
        if (i7 <= i12) {
            i12 = i7;
        }
        int i13 = i6;
        int i14 = i3;
        do {
            byte[] bArr3 = this.f183816p;
            int i15 = i14 + iMax;
            if (bArr3[i15] == b4 && bArr3[i15 - 1] == b3 && bArr3[i14] == bArr3[i8] && bArr3[i14 + 1] == bArr3[i8 + 1]) {
                int i16 = i14 + 2;
                int i17 = i8 + 2;
                while (true) {
                    bArr = this.f183816p;
                    i4 = i17 + 1;
                    i5 = iMax;
                    if (bArr[i4] != bArr[i16 + 1]) {
                        break;
                    }
                    i4 = i17 + 2;
                    if (bArr[i4] != bArr[i16 + 2]) {
                        break;
                    }
                    i4 = i17 + 3;
                    if (bArr[i4] != bArr[i16 + 3]) {
                        break;
                    }
                    i4 = i17 + 4;
                    if (bArr[i4] != bArr[i16 + 4]) {
                        break;
                    }
                    i4 = i17 + 5;
                    if (bArr[i4] != bArr[i16 + 5]) {
                        break;
                    }
                    i4 = i17 + 6;
                    if (bArr[i4] != bArr[i16 + 6]) {
                        break;
                    }
                    i4 = i17 + 7;
                    if (bArr[i4] != bArr[i16 + 7]) {
                        break;
                    }
                    i17 += 8;
                    i16 += 8;
                    if (bArr[i17] != bArr[i16] || i17 >= i11) {
                        i4 = i17;
                        break;
                    }
                    iMax = i5;
                }
                if (i4 > i10) {
                    this.f183810j = i14;
                    iMax = i4 - this.f183814n;
                    if (iMax >= i12) {
                        break;
                    }
                    b3 = bArr[i4 - 1];
                    b4 = bArr[i4];
                    i10 = i4;
                } else {
                    iMax = i5;
                }
                i8 = this.f183814n;
            } else {
                iMax = iMax;
            }
            i14 = sArr[i14 & 32767] & 65535;
            if (i14 <= iMax2) {
                break;
            }
            i13--;
        } while (i13 != 0);
        int iMin = Math.min(iMax, this.f183815o);
        this.f183811k = iMin;
        return iMin >= 3;
    }

    /* JADX INFO: renamed from: i */
    private final int m161611i() {
        int i3 = this.f183807g << 5;
        byte[] bArr = this.f183816p;
        int i4 = this.f183814n;
        int i5 = (i3 ^ bArr[i4 + 2]) & 32767;
        short[] sArr = this.f183808h;
        short s2 = sArr[i5];
        this.f183809i[i4 & 32767] = s2;
        sArr[i5] = (short) i4;
        this.f183807g = i5;
        return 65535 & s2;
    }

    /* JADX INFO: renamed from: m */
    private void m161612m() {
        byte[] bArr = this.f183816p;
        System.arraycopy(bArr, 32768, bArr, 0, 32768);
        this.f183810j -= 32768;
        this.f183814n -= 32768;
        this.f183813m -= 32768;
        for (int i3 = 0; i3 < 32768; i3++) {
            short[] sArr = this.f183808h;
            int i4 = 65535 & sArr[i3];
            sArr[i3] = i4 >= 32768 ? (short) (i4 - 32768) : (short) 0;
        }
        for (int i5 = 0; i5 < 32768; i5++) {
            short[] sArr2 = this.f183809i;
            int i6 = sArr2[i5] & 65535;
            sArr2[i5] = i6 >= 32768 ? (short) (i6 - 32768) : (short) 0;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m161613n() {
        byte[] bArr = this.f183816p;
        int i3 = this.f183814n;
        this.f183807g = bArr[i3 + 1] ^ (bArr[i3] << 5);
    }

    /* JADX INFO: renamed from: a */
    public boolean m161614a(boolean z2, boolean z3) {
        boolean zM161608d;
        do {
            m161609e();
            boolean z4 = z2 && this.f183825y == this.f183826z;
            int i3 = this.f183822v;
            if (i3 == 0) {
                zM161608d = m161608d(z4, z3);
            } else if (i3 == 1) {
                zM161608d = m161606b(z4, z3);
            } else {
                if (i3 != 2) {
                    throw new InternalError();
                }
                zM161608d = m161607c(z4, z3);
            }
            if (!this.f183804A.m161675d()) {
                break;
            }
        } while (zM161608d);
        return zM161608d;
    }

    /* JADX INFO: renamed from: g */
    public final int m161615g() {
        return (int) this.f183806C.m161593a();
    }

    /* JADX INFO: renamed from: h */
    public final int m161616h() {
        return this.f183824x;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m161617j() {
        return this.f183826z == this.f183825y;
    }

    /* JADX INFO: renamed from: k */
    public final void m161618k() {
        this.f183806C.m161594b();
    }

    /* JADX INFO: renamed from: l */
    public void m161619l(byte[] bArr, int i3, int i4) {
        if (this.f183825y < this.f183826z) {
            throw new IllegalStateException("Old input was not completely processed");
        }
        int i5 = i4 + i3;
        if (i3 < 0 || i3 > i5 || i5 > bArr.length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        this.f183823w = bArr;
        this.f183825y = i3;
        this.f183826z = i5;
    }
}
