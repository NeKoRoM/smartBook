package com.applovin.impl;

import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.nk */
/* JADX INFO: loaded from: classes2.dex */
final class C4762nk {

    /* JADX INFO: renamed from: a */
    private final int f56958a;

    /* JADX INFO: renamed from: b */
    private final int f56959b;

    /* JADX INFO: renamed from: c */
    private final float f56960c;

    /* JADX INFO: renamed from: d */
    private final float f56961d;

    /* JADX INFO: renamed from: e */
    private final float f56962e;

    /* JADX INFO: renamed from: f */
    private final int f56963f;

    /* JADX INFO: renamed from: g */
    private final int f56964g;

    /* JADX INFO: renamed from: h */
    private final int f56965h;

    /* JADX INFO: renamed from: i */
    private final short[] f56966i;

    /* JADX INFO: renamed from: j */
    private short[] f56967j;

    /* JADX INFO: renamed from: k */
    private int f56968k;

    /* JADX INFO: renamed from: l */
    private short[] f56969l;

    /* JADX INFO: renamed from: m */
    private int f56970m;

    /* JADX INFO: renamed from: n */
    private short[] f56971n;

    /* JADX INFO: renamed from: o */
    private int f56972o;

    /* JADX INFO: renamed from: p */
    private int f56973p;

    /* JADX INFO: renamed from: q */
    private int f56974q;

    /* JADX INFO: renamed from: r */
    private int f56975r;

    /* JADX INFO: renamed from: s */
    private int f56976s;

    /* JADX INFO: renamed from: t */
    private int f56977t;

    /* JADX INFO: renamed from: u */
    private int f56978u;

    /* JADX INFO: renamed from: v */
    private int f56979v;

    public C4762nk(int i3, int i4, float f3, float f4, int i5) {
        this.f56958a = i3;
        this.f56959b = i4;
        this.f56960c = f3;
        this.f56961d = f4;
        this.f56962e = i3 / i5;
        this.f56963f = i3 / CommonGatewayClient.CODE_400;
        int i6 = i3 / 65;
        this.f56964g = i6;
        int i7 = i6 * 2;
        this.f56965h = i7;
        this.f56966i = new short[i7];
        int i8 = i7 * i4;
        this.f56967j = new short[i8];
        this.f56969l = new short[i8];
        this.f56971n = new short[i8];
    }

    /* JADX INFO: renamed from: a */
    private int m50286a(int i3) {
        int iMin = Math.min(this.f56965h, this.f56975r);
        m50293a(this.f56967j, i3, iMin);
        this.f56975r -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: a */
    private int m50287a(short[] sArr, int i3) {
        int iM50289a;
        int i4 = this.f56958a;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.f56959b == 1 && i5 == 1) {
            iM50289a = m50289a(sArr, i3, this.f56963f, this.f56964g);
        } else {
            m50298b(sArr, i3, i5);
            int iM50289a2 = m50289a(this.f56966i, 0, this.f56963f / i5, this.f56964g / i5);
            if (i5 != 1) {
                int i6 = iM50289a2 * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.f56963f;
                if (i8 < i10) {
                    i8 = i10;
                }
                int i11 = this.f56964g;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.f56959b == 1) {
                    iM50289a = m50289a(sArr, i3, i8, i9);
                } else {
                    m50298b(sArr, i3, 1);
                    iM50289a = m50289a(this.f56966i, 0, i8, i9);
                }
            } else {
                iM50289a = iM50289a2;
            }
        }
        int i12 = m50294a(this.f56978u, this.f56979v) ? this.f56976s : iM50289a;
        this.f56977t = this.f56978u;
        this.f56976s = iM50289a;
        return i12;
    }

    /* JADX INFO: renamed from: a */
    private int m50288a(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 < 0.5f) {
            i5 = (int) ((i4 * f3) / (1.0f - f3));
        } else {
            this.f56975r = (int) ((i4 * ((2.0f * f3) - 1.0f)) / (1.0f - f3));
            i5 = i4;
        }
        int i6 = i4 + i5;
        short[] sArrM50300c = m50300c(this.f56969l, this.f56970m, i6);
        this.f56969l = sArrM50300c;
        int i7 = this.f56959b;
        System.arraycopy(sArr, i3 * i7, sArrM50300c, this.f56970m * i7, i7 * i4);
        m50292a(i5, this.f56959b, this.f56969l, this.f56970m + i4, sArr, i3 + i4, sArr, i3);
        this.f56970m += i6;
        return i5;
    }

    /* JADX INFO: renamed from: a */
    private int m50289a(short[] sArr, int i3, int i4, int i5) {
        int i6 = i3 * this.f56959b;
        int i7 = 255;
        int i8 = 1;
        int i9 = 0;
        int i10 = 0;
        while (i4 <= i5) {
            int iAbs = 0;
            for (int i11 = 0; i11 < i4; i11++) {
                iAbs += Math.abs(sArr[i6 + i11] - sArr[(i6 + i4) + i11]);
            }
            if (iAbs * i9 < i8 * i4) {
                i9 = i4;
                i8 = iAbs;
            }
            if (iAbs * i7 > i10 * i4) {
                i7 = i4;
                i10 = iAbs;
            }
            i4++;
        }
        this.f56978u = i8 / i9;
        this.f56979v = i10 / i7;
        return i9;
    }

    /* JADX INFO: renamed from: a */
    private void m50290a(float f3) {
        int iM50295b;
        int i3 = this.f56968k;
        if (i3 < this.f56965h) {
            return;
        }
        int i4 = 0;
        do {
            if (this.f56975r > 0) {
                iM50295b = m50286a(i4);
            } else {
                int iM50287a = m50287a(this.f56967j, i4);
                iM50295b = ((double) f3) > 1.0d ? iM50287a + m50295b(this.f56967j, i4, f3, iM50287a) : m50288a(this.f56967j, i4, f3, iM50287a);
            }
            i4 += iM50295b;
        } while (this.f56965h + i4 <= i3);
        m50302d(i4);
    }

    /* JADX INFO: renamed from: a */
    private void m50291a(float f3, int i3) {
        int i4;
        int i5;
        if (this.f56970m == i3) {
            return;
        }
        int i6 = this.f56958a;
        int i7 = (int) (i6 / f3);
        while (true) {
            if (i7 <= 16384 && i6 <= 16384) {
                break;
            }
            i7 /= 2;
            i6 /= 2;
        }
        m50297b(i3);
        int i8 = 0;
        while (true) {
            int i9 = this.f56972o - 1;
            if (i8 >= i9) {
                m50299c(i9);
                return;
            }
            while (true) {
                i4 = this.f56973p + 1;
                int i10 = i4 * i7;
                i5 = this.f56974q;
                if (i10 <= i5 * i6) {
                    break;
                }
                this.f56969l = m50300c(this.f56969l, this.f56970m, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.f56959b;
                    if (i11 < i12) {
                        this.f56969l[(this.f56970m * i12) + i11] = m50296b(this.f56971n, (i12 * i8) + i11, i6, i7);
                        i11++;
                    }
                }
                this.f56974q++;
                this.f56970m++;
            }
            this.f56973p = i4;
            if (i4 == i6) {
                this.f56973p = 0;
                AbstractC4198b1.m46369b(i5 == i7);
                this.f56974q = 0;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m50292a(int i3, int i4, short[] sArr, int i5, short[] sArr2, int i6, short[] sArr3, int i7) {
        for (int i8 = 0; i8 < i4; i8++) {
            int i9 = (i5 * i4) + i8;
            int i10 = (i7 * i4) + i8;
            int i11 = (i6 * i4) + i8;
            for (int i12 = 0; i12 < i3; i12++) {
                sArr[i9] = (short) (((sArr2[i11] * (i3 - i12)) + (sArr3[i10] * i12)) / i3);
                i9 += i4;
                i11 += i4;
                i10 += i4;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m50293a(short[] sArr, int i3, int i4) {
        short[] sArrM50300c = m50300c(this.f56969l, this.f56970m, i4);
        this.f56969l = sArrM50300c;
        int i5 = this.f56959b;
        System.arraycopy(sArr, i3 * i5, sArrM50300c, this.f56970m * i5, i5 * i4);
        this.f56970m += i4;
    }

    /* JADX INFO: renamed from: a */
    private boolean m50294a(int i3, int i4) {
        return i3 != 0 && this.f56976s != 0 && i4 <= i3 * 3 && i3 * 2 > this.f56977t * 3;
    }

    /* JADX INFO: renamed from: b */
    private int m50295b(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 >= 2.0f) {
            i5 = (int) (i4 / (f3 - 1.0f));
        } else {
            this.f56975r = (int) ((i4 * (2.0f - f3)) / (f3 - 1.0f));
            i5 = i4;
        }
        short[] sArrM50300c = m50300c(this.f56969l, this.f56970m, i5);
        this.f56969l = sArrM50300c;
        m50292a(i5, this.f56959b, sArrM50300c, this.f56970m, sArr, i3, sArr, i3 + i4);
        this.f56970m += i5;
        return i5;
    }

    /* JADX INFO: renamed from: b */
    private short m50296b(short[] sArr, int i3, int i4, int i5) {
        short s2 = sArr[i3];
        short s3 = sArr[i3 + this.f56959b];
        int i6 = this.f56974q * i4;
        int i7 = this.f56973p;
        int i8 = i7 * i5;
        int i9 = (i7 + 1) * i5;
        int i10 = i9 - i6;
        int i11 = i9 - i8;
        return (short) (((s2 * i10) + ((i11 - i10) * s3)) / i11);
    }

    /* JADX INFO: renamed from: b */
    private void m50297b(int i3) {
        int i4 = this.f56970m - i3;
        short[] sArrM50300c = m50300c(this.f56971n, this.f56972o, i4);
        this.f56971n = sArrM50300c;
        short[] sArr = this.f56969l;
        int i5 = this.f56959b;
        System.arraycopy(sArr, i3 * i5, sArrM50300c, this.f56972o * i5, i5 * i4);
        this.f56970m = i3;
        this.f56972o += i4;
    }

    /* JADX INFO: renamed from: b */
    private void m50298b(short[] sArr, int i3, int i4) {
        int i5 = this.f56965h / i4;
        int i6 = this.f56959b;
        int i7 = i4 * i6;
        int i8 = i3 * i6;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                i10 += sArr[(i9 * i7) + i8 + i11];
            }
            this.f56966i[i9] = (short) (i10 / i7);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m50299c(int i3) {
        if (i3 == 0) {
            return;
        }
        short[] sArr = this.f56971n;
        int i4 = this.f56959b;
        System.arraycopy(sArr, i3 * i4, sArr, 0, (this.f56972o - i3) * i4);
        this.f56972o -= i3;
    }

    /* JADX INFO: renamed from: c */
    private short[] m50300c(short[] sArr, int i3, int i4) {
        int length = sArr.length;
        int i5 = this.f56959b;
        int i6 = length / i5;
        return i3 + i4 <= i6 ? sArr : Arrays.copyOf(sArr, (((i6 * 3) / 2) + i4) * i5);
    }

    /* JADX INFO: renamed from: d */
    private void m50301d() {
        int i3 = this.f56970m;
        float f3 = this.f56960c;
        float f4 = this.f56961d;
        float f5 = f3 / f4;
        float f6 = this.f56962e * f4;
        double d3 = f5;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            m50290a(f5);
        } else {
            m50293a(this.f56967j, 0, this.f56968k);
            this.f56968k = 0;
        }
        if (f6 != 1.0f) {
            m50291a(f6, i3);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m50302d(int i3) {
        int i4 = this.f56968k - i3;
        short[] sArr = this.f56967j;
        int i5 = this.f56959b;
        System.arraycopy(sArr, i3 * i5, sArr, 0, i5 * i4);
        this.f56968k = i4;
    }

    /* JADX INFO: renamed from: a */
    public void m50303a() {
        this.f56968k = 0;
        this.f56970m = 0;
        this.f56972o = 0;
        this.f56973p = 0;
        this.f56974q = 0;
        this.f56975r = 0;
        this.f56976s = 0;
        this.f56977t = 0;
        this.f56978u = 0;
        this.f56979v = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m50304a(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f56959b, this.f56970m);
        shortBuffer.put(this.f56969l, 0, this.f56959b * iMin);
        int i3 = this.f56970m - iMin;
        this.f56970m = i3;
        short[] sArr = this.f56969l;
        int i4 = this.f56959b;
        System.arraycopy(sArr, iMin * i4, sArr, 0, i3 * i4);
    }

    /* JADX INFO: renamed from: b */
    public int m50305b() {
        return this.f56970m * this.f56959b * 2;
    }

    /* JADX INFO: renamed from: b */
    public void m50306b(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i3 = this.f56959b;
        int i4 = iRemaining / i3;
        short[] sArrM50300c = m50300c(this.f56967j, this.f56968k, i4);
        this.f56967j = sArrM50300c;
        shortBuffer.get(sArrM50300c, this.f56968k * this.f56959b, ((i3 * i4) * 2) / 2);
        this.f56968k += i4;
        m50301d();
    }

    /* JADX INFO: renamed from: c */
    public int m50307c() {
        return this.f56968k * this.f56959b * 2;
    }

    /* JADX INFO: renamed from: e */
    public void m50308e() {
        int i3;
        int i4 = this.f56968k;
        float f3 = this.f56960c;
        float f4 = this.f56961d;
        int i5 = this.f56970m + ((int) ((((i4 / (f3 / f4)) + this.f56972o) / (this.f56962e * f4)) + 0.5f));
        this.f56967j = m50300c(this.f56967j, i4, (this.f56965h * 2) + i4);
        int i6 = 0;
        while (true) {
            i3 = this.f56965h * 2;
            int i7 = this.f56959b;
            if (i6 >= i3 * i7) {
                break;
            }
            this.f56967j[(i7 * i4) + i6] = 0;
            i6++;
        }
        this.f56968k += i3;
        m50301d();
        if (this.f56970m > i5) {
            this.f56970m = i5;
        }
        this.f56968k = 0;
        this.f56975r = 0;
        this.f56972o = 0;
    }
}
