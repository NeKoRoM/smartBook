package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
final class Sonic {

    /* JADX INFO: renamed from: a */
    private final int f74892a;

    /* JADX INFO: renamed from: b */
    private final int f74893b;

    /* JADX INFO: renamed from: c */
    private final float f74894c;

    /* JADX INFO: renamed from: d */
    private final float f74895d;

    /* JADX INFO: renamed from: e */
    private final float f74896e;

    /* JADX INFO: renamed from: f */
    private final int f74897f;

    /* JADX INFO: renamed from: g */
    private final int f74898g;

    /* JADX INFO: renamed from: h */
    private final int f74899h;

    /* JADX INFO: renamed from: i */
    private final short[] f74900i;

    /* JADX INFO: renamed from: j */
    private short[] f74901j;

    /* JADX INFO: renamed from: k */
    private int f74902k;

    /* JADX INFO: renamed from: l */
    private short[] f74903l;

    /* JADX INFO: renamed from: m */
    private int f74904m;

    /* JADX INFO: renamed from: n */
    private short[] f74905n;

    /* JADX INFO: renamed from: o */
    private int f74906o;

    /* JADX INFO: renamed from: p */
    private int f74907p;

    /* JADX INFO: renamed from: q */
    private int f74908q;

    /* JADX INFO: renamed from: r */
    private int f74909r;

    /* JADX INFO: renamed from: s */
    private int f74910s;

    /* JADX INFO: renamed from: t */
    private int f74911t;

    /* JADX INFO: renamed from: u */
    private int f74912u;

    /* JADX INFO: renamed from: v */
    private int f74913v;

    public Sonic(int i3, int i4, float f3, float f4, int i5) {
        this.f74892a = i3;
        this.f74893b = i4;
        this.f74894c = f3;
        this.f74895d = f4;
        this.f74896e = i3 / i5;
        this.f74897f = i3 / CommonGatewayClient.CODE_400;
        int i6 = i3 / 65;
        this.f74898g = i6;
        int i7 = i6 * 2;
        this.f74899h = i7;
        this.f74900i = new short[i7];
        this.f74901j = new short[i7 * i4];
        this.f74903l = new short[i7 * i4];
        this.f74905n = new short[i7 * i4];
    }

    /* JADX INFO: renamed from: a */
    private void m68972a(float f3, int i3) {
        int i4;
        int i5;
        if (this.f74904m == i3) {
            return;
        }
        int i6 = this.f74892a;
        int i7 = (int) (i6 / f3);
        while (true) {
            if (i7 <= 16384 && i6 <= 16384) {
                break;
            }
            i7 /= 2;
            i6 /= 2;
        }
        m68982o(i3);
        int i8 = 0;
        while (true) {
            int i9 = this.f74906o;
            if (i8 >= i9 - 1) {
                m68986u(i9 - 1);
                return;
            }
            while (true) {
                i4 = this.f74907p;
                int i10 = (i4 + 1) * i7;
                i5 = this.f74908q;
                if (i10 <= i5 * i6) {
                    break;
                }
                this.f74903l = m68977f(this.f74903l, this.f74904m, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.f74893b;
                    if (i11 < i12) {
                        this.f74903l[(this.f74904m * i12) + i11] = m68981n(this.f74905n, (i12 * i8) + i11, i6, i7);
                        i11++;
                    }
                }
                this.f74908q++;
                this.f74904m++;
            }
            int i13 = i4 + 1;
            this.f74907p = i13;
            if (i13 == i6) {
                this.f74907p = 0;
                Assertions.m73588g(i5 == i7);
                this.f74908q = 0;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m68973b(float f3) {
        int iM68988w;
        int i3 = this.f74902k;
        if (i3 < this.f74899h) {
            return;
        }
        int i4 = 0;
        do {
            if (this.f74909r > 0) {
                iM68988w = m68974c(i4);
            } else {
                int iM68978g = m68978g(this.f74901j, i4);
                iM68988w = ((double) f3) > 1.0d ? iM68978g + m68988w(this.f74901j, i4, f3, iM68978g) : m68980m(this.f74901j, i4, f3, iM68978g);
            }
            i4 += iM68988w;
        } while (this.f74899h + i4 <= i3);
        m68987v(i4);
    }

    /* JADX INFO: renamed from: c */
    private int m68974c(int i3) {
        int iMin = Math.min(this.f74899h, this.f74909r);
        m68975d(this.f74901j, i3, iMin);
        this.f74909r -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    private void m68975d(short[] sArr, int i3, int i4) {
        short[] sArrM68977f = m68977f(this.f74903l, this.f74904m, i4);
        this.f74903l = sArrM68977f;
        int i5 = this.f74893b;
        System.arraycopy(sArr, i3 * i5, sArrM68977f, this.f74904m * i5, i5 * i4);
        this.f74904m += i4;
    }

    /* JADX INFO: renamed from: e */
    private void m68976e(short[] sArr, int i3, int i4) {
        int i5 = this.f74899h / i4;
        int i6 = this.f74893b;
        int i7 = i4 * i6;
        int i8 = i3 * i6;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                i10 += sArr[(i9 * i7) + i8 + i11];
            }
            this.f74900i[i9] = (short) (i10 / i7);
        }
    }

    /* JADX INFO: renamed from: f */
    private short[] m68977f(short[] sArr, int i3, int i4) {
        int length = sArr.length;
        int i5 = this.f74893b;
        int i6 = length / i5;
        return i3 + i4 <= i6 ? sArr : Arrays.copyOf(sArr, (((i6 * 3) / 2) + i4) * i5);
    }

    /* JADX INFO: renamed from: g */
    private int m68978g(short[] sArr, int i3) {
        int iM68979h;
        int i4 = this.f74892a;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.f74893b == 1 && i5 == 1) {
            iM68979h = m68979h(sArr, i3, this.f74897f, this.f74898g);
        } else {
            m68976e(sArr, i3, i5);
            int iM68979h2 = m68979h(this.f74900i, 0, this.f74897f / i5, this.f74898g / i5);
            if (i5 != 1) {
                int i6 = iM68979h2 * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.f74897f;
                if (i8 < i10) {
                    i8 = i10;
                }
                int i11 = this.f74898g;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.f74893b == 1) {
                    iM68979h = m68979h(sArr, i3, i8, i9);
                } else {
                    m68976e(sArr, i3, 1);
                    iM68979h = m68979h(this.f74900i, 0, i8, i9);
                }
            } else {
                iM68979h = iM68979h2;
            }
        }
        int i12 = m68984q(this.f74912u, this.f74913v) ? this.f74910s : iM68979h;
        this.f74911t = this.f74912u;
        this.f74910s = iM68979h;
        return i12;
    }

    /* JADX INFO: renamed from: h */
    private int m68979h(short[] sArr, int i3, int i4, int i5) {
        int i6 = i3 * this.f74893b;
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
        this.f74912u = i8 / i9;
        this.f74913v = i10 / i7;
        return i9;
    }

    /* JADX INFO: renamed from: m */
    private int m68980m(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 < 0.5f) {
            i5 = (int) ((i4 * f3) / (1.0f - f3));
        } else {
            this.f74909r = (int) ((i4 * ((2.0f * f3) - 1.0f)) / (1.0f - f3));
            i5 = i4;
        }
        int i6 = i4 + i5;
        short[] sArrM68977f = m68977f(this.f74903l, this.f74904m, i6);
        this.f74903l = sArrM68977f;
        int i7 = this.f74893b;
        System.arraycopy(sArr, i3 * i7, sArrM68977f, this.f74904m * i7, i7 * i4);
        m68983p(i5, this.f74893b, this.f74903l, this.f74904m + i4, sArr, i3 + i4, sArr, i3);
        this.f74904m += i6;
        return i5;
    }

    /* JADX INFO: renamed from: n */
    private short m68981n(short[] sArr, int i3, int i4, int i5) {
        short s2 = sArr[i3];
        short s3 = sArr[i3 + this.f74893b];
        int i6 = this.f74908q * i4;
        int i7 = this.f74907p;
        int i8 = i7 * i5;
        int i9 = (i7 + 1) * i5;
        int i10 = i9 - i6;
        int i11 = i9 - i8;
        return (short) (((s2 * i10) + ((i11 - i10) * s3)) / i11);
    }

    /* JADX INFO: renamed from: o */
    private void m68982o(int i3) {
        int i4 = this.f74904m - i3;
        short[] sArrM68977f = m68977f(this.f74905n, this.f74906o, i4);
        this.f74905n = sArrM68977f;
        short[] sArr = this.f74903l;
        int i5 = this.f74893b;
        System.arraycopy(sArr, i3 * i5, sArrM68977f, this.f74906o * i5, i5 * i4);
        this.f74904m = i3;
        this.f74906o += i4;
    }

    /* JADX INFO: renamed from: p */
    private static void m68983p(int i3, int i4, short[] sArr, int i5, short[] sArr2, int i6, short[] sArr3, int i7) {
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

    /* JADX INFO: renamed from: q */
    private boolean m68984q(int i3, int i4) {
        return i3 != 0 && this.f74910s != 0 && i4 <= i3 * 3 && i3 * 2 > this.f74911t * 3;
    }

    /* JADX INFO: renamed from: r */
    private void m68985r() {
        int i3 = this.f74904m;
        float f3 = this.f74894c;
        float f4 = this.f74895d;
        float f5 = f3 / f4;
        float f6 = this.f74896e * f4;
        double d3 = f5;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            m68973b(f5);
        } else {
            m68975d(this.f74901j, 0, this.f74902k);
            this.f74902k = 0;
        }
        if (f6 != 1.0f) {
            m68972a(f6, i3);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m68986u(int i3) {
        if (i3 == 0) {
            return;
        }
        short[] sArr = this.f74905n;
        int i4 = this.f74893b;
        System.arraycopy(sArr, i3 * i4, sArr, 0, (this.f74906o - i3) * i4);
        this.f74906o -= i3;
    }

    /* JADX INFO: renamed from: v */
    private void m68987v(int i3) {
        int i4 = this.f74902k - i3;
        short[] sArr = this.f74901j;
        int i5 = this.f74893b;
        System.arraycopy(sArr, i3 * i5, sArr, 0, i5 * i4);
        this.f74902k = i4;
    }

    /* JADX INFO: renamed from: w */
    private int m68988w(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 >= 2.0f) {
            i5 = (int) (i4 / (f3 - 1.0f));
        } else {
            this.f74909r = (int) ((i4 * (2.0f - f3)) / (f3 - 1.0f));
            i5 = i4;
        }
        short[] sArrM68977f = m68977f(this.f74903l, this.f74904m, i5);
        this.f74903l = sArrM68977f;
        m68983p(i5, this.f74893b, sArrM68977f, this.f74904m, sArr, i3, sArr, i3 + i4);
        this.f74904m += i5;
        return i5;
    }

    /* JADX INFO: renamed from: i */
    public void m68989i() {
        this.f74902k = 0;
        this.f74904m = 0;
        this.f74906o = 0;
        this.f74907p = 0;
        this.f74908q = 0;
        this.f74909r = 0;
        this.f74910s = 0;
        this.f74911t = 0;
        this.f74912u = 0;
        this.f74913v = 0;
    }

    /* JADX INFO: renamed from: j */
    public void m68990j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f74893b, this.f74904m);
        shortBuffer.put(this.f74903l, 0, this.f74893b * iMin);
        int i3 = this.f74904m - iMin;
        this.f74904m = i3;
        short[] sArr = this.f74903l;
        int i4 = this.f74893b;
        System.arraycopy(sArr, iMin * i4, sArr, 0, i3 * i4);
    }

    /* JADX INFO: renamed from: k */
    public int m68991k() {
        return this.f74904m * this.f74893b * 2;
    }

    /* JADX INFO: renamed from: l */
    public int m68992l() {
        return this.f74902k * this.f74893b * 2;
    }

    /* JADX INFO: renamed from: s */
    public void m68993s() {
        int i3;
        int i4 = this.f74902k;
        float f3 = this.f74894c;
        float f4 = this.f74895d;
        int i5 = this.f74904m + ((int) ((((i4 / (f3 / f4)) + this.f74906o) / (this.f74896e * f4)) + 0.5f));
        this.f74901j = m68977f(this.f74901j, i4, (this.f74899h * 2) + i4);
        int i6 = 0;
        while (true) {
            i3 = this.f74899h;
            int i7 = this.f74893b;
            if (i6 >= i3 * 2 * i7) {
                break;
            }
            this.f74901j[(i7 * i4) + i6] = 0;
            i6++;
        }
        this.f74902k += i3 * 2;
        m68985r();
        if (this.f74904m > i5) {
            this.f74904m = i5;
        }
        this.f74902k = 0;
        this.f74909r = 0;
        this.f74906o = 0;
    }

    /* JADX INFO: renamed from: t */
    public void m68994t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i3 = this.f74893b;
        int i4 = iRemaining / i3;
        short[] sArrM68977f = m68977f(this.f74901j, this.f74902k, i4);
        this.f74901j = sArrM68977f;
        shortBuffer.get(sArrM68977f, this.f74902k * this.f74893b, ((i3 * i4) * 2) / 2);
        this.f74902k += i4;
        m68985r();
    }
}
