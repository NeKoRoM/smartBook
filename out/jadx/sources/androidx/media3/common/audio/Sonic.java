package androidx.media3.common.audio;

import androidx.media3.common.util.Assertions;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes13.dex */
final class Sonic {

    /* JADX INFO: renamed from: a */
    private final int f39683a;

    /* JADX INFO: renamed from: b */
    private final int f39684b;

    /* JADX INFO: renamed from: c */
    private final float f39685c;

    /* JADX INFO: renamed from: d */
    private final float f39686d;

    /* JADX INFO: renamed from: e */
    private final float f39687e;

    /* JADX INFO: renamed from: f */
    private final int f39688f;

    /* JADX INFO: renamed from: g */
    private final int f39689g;

    /* JADX INFO: renamed from: h */
    private final int f39690h;

    /* JADX INFO: renamed from: i */
    private final short[] f39691i;

    /* JADX INFO: renamed from: j */
    private short[] f39692j;

    /* JADX INFO: renamed from: k */
    private int f39693k;

    /* JADX INFO: renamed from: l */
    private short[] f39694l;

    /* JADX INFO: renamed from: m */
    private int f39695m;

    /* JADX INFO: renamed from: n */
    private short[] f39696n;

    /* JADX INFO: renamed from: o */
    private int f39697o;

    /* JADX INFO: renamed from: p */
    private int f39698p;

    /* JADX INFO: renamed from: q */
    private int f39699q;

    /* JADX INFO: renamed from: r */
    private int f39700r;

    /* JADX INFO: renamed from: s */
    private int f39701s;

    /* JADX INFO: renamed from: t */
    private int f39702t;

    /* JADX INFO: renamed from: u */
    private int f39703u;

    /* JADX INFO: renamed from: v */
    private int f39704v;

    public Sonic(int i3, int i4, float f3, float f4, int i5) {
        this.f39683a = i3;
        this.f39684b = i4;
        this.f39685c = f3;
        this.f39686d = f4;
        this.f39687e = i3 / i5;
        this.f39688f = i3 / CommonGatewayClient.CODE_400;
        int i6 = i3 / 65;
        this.f39689g = i6;
        int i7 = i6 * 2;
        this.f39690h = i7;
        this.f39691i = new short[i7];
        this.f39692j = new short[i7 * i4];
        this.f39694l = new short[i7 * i4];
        this.f39696n = new short[i7 * i4];
    }

    /* JADX INFO: renamed from: a */
    private void m32541a(float f3, int i3) {
        int i4;
        int i5;
        if (this.f39695m == i3) {
            return;
        }
        int i6 = this.f39683a;
        int i7 = (int) (i6 / f3);
        while (true) {
            if (i7 <= 16384 && i6 <= 16384) {
                break;
            }
            i7 /= 2;
            i6 /= 2;
        }
        m32551o(i3);
        int i8 = 0;
        while (true) {
            int i9 = this.f39697o;
            if (i8 >= i9 - 1) {
                m32555u(i9 - 1);
                return;
            }
            while (true) {
                i4 = this.f39698p;
                int i10 = (i4 + 1) * i7;
                i5 = this.f39699q;
                if (i10 <= i5 * i6) {
                    break;
                }
                this.f39694l = m32546f(this.f39694l, this.f39695m, 1);
                int i11 = 0;
                while (true) {
                    int i12 = this.f39684b;
                    if (i11 < i12) {
                        this.f39694l[(this.f39695m * i12) + i11] = m32550n(this.f39696n, (i12 * i8) + i11, i6, i7);
                        i11++;
                    }
                }
                this.f39699q++;
                this.f39695m++;
            }
            int i13 = i4 + 1;
            this.f39698p = i13;
            if (i13 == i6) {
                this.f39698p = 0;
                Assertions.m32646g(i5 == i7);
                this.f39699q = 0;
            }
            i8++;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m32542b(float f3) {
        int iM32557w;
        int i3 = this.f39693k;
        if (i3 < this.f39690h) {
            return;
        }
        int i4 = 0;
        do {
            if (this.f39700r > 0) {
                iM32557w = m32543c(i4);
            } else {
                int iM32547g = m32547g(this.f39692j, i4);
                iM32557w = ((double) f3) > 1.0d ? iM32547g + m32557w(this.f39692j, i4, f3, iM32547g) : m32549m(this.f39692j, i4, f3, iM32547g);
            }
            i4 += iM32557w;
        } while (this.f39690h + i4 <= i3);
        m32556v(i4);
    }

    /* JADX INFO: renamed from: c */
    private int m32543c(int i3) {
        int iMin = Math.min(this.f39690h, this.f39700r);
        m32544d(this.f39692j, i3, iMin);
        this.f39700r -= iMin;
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    private void m32544d(short[] sArr, int i3, int i4) {
        short[] sArrM32546f = m32546f(this.f39694l, this.f39695m, i4);
        this.f39694l = sArrM32546f;
        int i5 = this.f39684b;
        System.arraycopy(sArr, i3 * i5, sArrM32546f, this.f39695m * i5, i5 * i4);
        this.f39695m += i4;
    }

    /* JADX INFO: renamed from: e */
    private void m32545e(short[] sArr, int i3, int i4) {
        int i5 = this.f39690h / i4;
        int i6 = this.f39684b;
        int i7 = i4 * i6;
        int i8 = i3 * i6;
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = 0;
            for (int i11 = 0; i11 < i7; i11++) {
                i10 += sArr[(i9 * i7) + i8 + i11];
            }
            this.f39691i[i9] = (short) (i10 / i7);
        }
    }

    /* JADX INFO: renamed from: f */
    private short[] m32546f(short[] sArr, int i3, int i4) {
        int length = sArr.length;
        int i5 = this.f39684b;
        int i6 = length / i5;
        return i3 + i4 <= i6 ? sArr : Arrays.copyOf(sArr, (((i6 * 3) / 2) + i4) * i5);
    }

    /* JADX INFO: renamed from: g */
    private int m32547g(short[] sArr, int i3) {
        int iM32548h;
        int i4 = this.f39683a;
        int i5 = i4 > 4000 ? i4 / 4000 : 1;
        if (this.f39684b == 1 && i5 == 1) {
            iM32548h = m32548h(sArr, i3, this.f39688f, this.f39689g);
        } else {
            m32545e(sArr, i3, i5);
            int iM32548h2 = m32548h(this.f39691i, 0, this.f39688f / i5, this.f39689g / i5);
            if (i5 != 1) {
                int i6 = iM32548h2 * i5;
                int i7 = i5 * 4;
                int i8 = i6 - i7;
                int i9 = i6 + i7;
                int i10 = this.f39688f;
                if (i8 < i10) {
                    i8 = i10;
                }
                int i11 = this.f39689g;
                if (i9 > i11) {
                    i9 = i11;
                }
                if (this.f39684b == 1) {
                    iM32548h = m32548h(sArr, i3, i8, i9);
                } else {
                    m32545e(sArr, i3, 1);
                    iM32548h = m32548h(this.f39691i, 0, i8, i9);
                }
            } else {
                iM32548h = iM32548h2;
            }
        }
        int i12 = m32553q(this.f39703u, this.f39704v) ? this.f39701s : iM32548h;
        this.f39702t = this.f39703u;
        this.f39701s = iM32548h;
        return i12;
    }

    /* JADX INFO: renamed from: h */
    private int m32548h(short[] sArr, int i3, int i4, int i5) {
        int i6 = i3 * this.f39684b;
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
        this.f39703u = i8 / i9;
        this.f39704v = i10 / i7;
        return i9;
    }

    /* JADX INFO: renamed from: m */
    private int m32549m(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 < 0.5f) {
            i5 = (int) ((i4 * f3) / (1.0f - f3));
        } else {
            this.f39700r = (int) ((i4 * ((2.0f * f3) - 1.0f)) / (1.0f - f3));
            i5 = i4;
        }
        int i6 = i4 + i5;
        short[] sArrM32546f = m32546f(this.f39694l, this.f39695m, i6);
        this.f39694l = sArrM32546f;
        int i7 = this.f39684b;
        System.arraycopy(sArr, i3 * i7, sArrM32546f, this.f39695m * i7, i7 * i4);
        m32552p(i5, this.f39684b, this.f39694l, this.f39695m + i4, sArr, i3 + i4, sArr, i3);
        this.f39695m += i6;
        return i5;
    }

    /* JADX INFO: renamed from: n */
    private short m32550n(short[] sArr, int i3, int i4, int i5) {
        short s2 = sArr[i3];
        short s3 = sArr[i3 + this.f39684b];
        int i6 = this.f39699q * i4;
        int i7 = this.f39698p;
        int i8 = i7 * i5;
        int i9 = (i7 + 1) * i5;
        int i10 = i9 - i6;
        int i11 = i9 - i8;
        return (short) (((s2 * i10) + ((i11 - i10) * s3)) / i11);
    }

    /* JADX INFO: renamed from: o */
    private void m32551o(int i3) {
        int i4 = this.f39695m - i3;
        short[] sArrM32546f = m32546f(this.f39696n, this.f39697o, i4);
        this.f39696n = sArrM32546f;
        short[] sArr = this.f39694l;
        int i5 = this.f39684b;
        System.arraycopy(sArr, i3 * i5, sArrM32546f, this.f39697o * i5, i5 * i4);
        this.f39695m = i3;
        this.f39697o += i4;
    }

    /* JADX INFO: renamed from: p */
    private static void m32552p(int i3, int i4, short[] sArr, int i5, short[] sArr2, int i6, short[] sArr3, int i7) {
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
    private boolean m32553q(int i3, int i4) {
        return i3 != 0 && this.f39701s != 0 && i4 <= i3 * 3 && i3 * 2 > this.f39702t * 3;
    }

    /* JADX INFO: renamed from: r */
    private void m32554r() {
        int i3 = this.f39695m;
        float f3 = this.f39685c;
        float f4 = this.f39686d;
        float f5 = f3 / f4;
        float f6 = this.f39687e * f4;
        double d3 = f5;
        if (d3 > 1.00001d || d3 < 0.99999d) {
            m32542b(f5);
        } else {
            m32544d(this.f39692j, 0, this.f39693k);
            this.f39693k = 0;
        }
        if (f6 != 1.0f) {
            m32541a(f6, i3);
        }
    }

    /* JADX INFO: renamed from: u */
    private void m32555u(int i3) {
        if (i3 == 0) {
            return;
        }
        short[] sArr = this.f39696n;
        int i4 = this.f39684b;
        System.arraycopy(sArr, i3 * i4, sArr, 0, (this.f39697o - i3) * i4);
        this.f39697o -= i3;
    }

    /* JADX INFO: renamed from: v */
    private void m32556v(int i3) {
        int i4 = this.f39693k - i3;
        short[] sArr = this.f39692j;
        int i5 = this.f39684b;
        System.arraycopy(sArr, i3 * i5, sArr, 0, i5 * i4);
        this.f39693k = i4;
    }

    /* JADX INFO: renamed from: w */
    private int m32557w(short[] sArr, int i3, float f3, int i4) {
        int i5;
        if (f3 >= 2.0f) {
            i5 = (int) (i4 / (f3 - 1.0f));
        } else {
            this.f39700r = (int) ((i4 * (2.0f - f3)) / (f3 - 1.0f));
            i5 = i4;
        }
        short[] sArrM32546f = m32546f(this.f39694l, this.f39695m, i5);
        this.f39694l = sArrM32546f;
        m32552p(i5, this.f39684b, sArrM32546f, this.f39695m, sArr, i3, sArr, i3 + i4);
        this.f39695m += i5;
        return i5;
    }

    /* JADX INFO: renamed from: i */
    public void m32558i() {
        this.f39693k = 0;
        this.f39695m = 0;
        this.f39697o = 0;
        this.f39698p = 0;
        this.f39699q = 0;
        this.f39700r = 0;
        this.f39701s = 0;
        this.f39702t = 0;
        this.f39703u = 0;
        this.f39704v = 0;
    }

    /* JADX INFO: renamed from: j */
    public void m32559j(ShortBuffer shortBuffer) {
        int iMin = Math.min(shortBuffer.remaining() / this.f39684b, this.f39695m);
        shortBuffer.put(this.f39694l, 0, this.f39684b * iMin);
        int i3 = this.f39695m - iMin;
        this.f39695m = i3;
        short[] sArr = this.f39694l;
        int i4 = this.f39684b;
        System.arraycopy(sArr, iMin * i4, sArr, 0, i3 * i4);
    }

    /* JADX INFO: renamed from: k */
    public int m32560k() {
        return this.f39695m * this.f39684b * 2;
    }

    /* JADX INFO: renamed from: l */
    public int m32561l() {
        return this.f39693k * this.f39684b * 2;
    }

    /* JADX INFO: renamed from: s */
    public void m32562s() {
        int i3;
        int i4 = this.f39693k;
        float f3 = this.f39685c;
        float f4 = this.f39686d;
        int i5 = this.f39695m + ((int) ((((i4 / (f3 / f4)) + this.f39697o) / (this.f39687e * f4)) + 0.5f));
        this.f39692j = m32546f(this.f39692j, i4, (this.f39690h * 2) + i4);
        int i6 = 0;
        while (true) {
            i3 = this.f39690h;
            int i7 = this.f39684b;
            if (i6 >= i3 * 2 * i7) {
                break;
            }
            this.f39692j[(i7 * i4) + i6] = 0;
            i6++;
        }
        this.f39693k += i3 * 2;
        m32554r();
        if (this.f39695m > i5) {
            this.f39695m = i5;
        }
        this.f39693k = 0;
        this.f39700r = 0;
        this.f39697o = 0;
    }

    /* JADX INFO: renamed from: t */
    public void m32563t(ShortBuffer shortBuffer) {
        int iRemaining = shortBuffer.remaining();
        int i3 = this.f39684b;
        int i4 = iRemaining / i3;
        short[] sArrM32546f = m32546f(this.f39692j, this.f39693k, i4);
        this.f39692j = sArrM32546f;
        shortBuffer.get(sArrM32546f, this.f39693k * this.f39684b, ((i3 * i4) * 2) / 2);
        this.f39693k += i4;
        m32554r();
    }
}
