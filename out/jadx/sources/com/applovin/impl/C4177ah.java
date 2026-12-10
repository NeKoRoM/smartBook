package com.applovin.impl;

import com.applovin.exoplayer2.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.applovin.impl.ah */
/* JADX INFO: loaded from: classes6.dex */
public final class C4177ah {

    /* JADX INFO: renamed from: a */
    private byte[] f53054a;

    /* JADX INFO: renamed from: b */
    private int f53055b;

    /* JADX INFO: renamed from: c */
    private int f53056c;

    public C4177ah() {
        this.f53054a = AbstractC5288xp.f60492f;
    }

    public C4177ah(int i3) {
        this.f53054a = new byte[i3];
        this.f53056c = i3;
    }

    public C4177ah(byte[] bArr) {
        this.f53054a = bArr;
        this.f53056c = bArr.length;
    }

    public C4177ah(byte[] bArr, int i3) {
        this.f53054a = bArr;
        this.f53056c = i3;
    }

    /* JADX INFO: renamed from: A */
    public int m46072A() {
        int iM46098j = m46098j();
        if (iM46098j >= 0) {
            return iM46098j;
        }
        throw new IllegalStateException("Top bit not zero: " + iM46098j);
    }

    /* JADX INFO: renamed from: B */
    public long m46073B() {
        long jM46107s = m46107s();
        if (jM46107s >= 0) {
            return jM46107s;
        }
        throw new IllegalStateException("Top bit not zero: " + jM46107s);
    }

    /* JADX INFO: renamed from: C */
    public int m46074C() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 1;
        int i5 = (bArr[i3] & 255) << 8;
        this.f53055b = i3 + 2;
        return (bArr[i4] & 255) | i5;
    }

    /* JADX INFO: renamed from: D */
    public long m46075D() {
        int i3;
        int i4;
        long j3 = this.f53054a[this.f53055b];
        int i5 = 7;
        while (true) {
            if (i5 >= 0) {
                int i6 = 1 << i5;
                if ((((long) i6) & j3) == 0) {
                    if (i5 < 6) {
                        j3 &= (long) (i6 - 1);
                        i4 = 7 - i5;
                        break;
                    }
                    if (i5 == 7) {
                        i4 = 1;
                        break;
                    }
                } else {
                    i5--;
                }
            }
            i4 = 0;
            break;
        }
        if (i4 == 0) {
            throw new NumberFormatException("Invalid UTF-8 sequence first byte: " + j3);
        }
        for (i3 = 1; i3 < i4; i3++) {
            byte b3 = this.f53054a[this.f53055b + i3];
            if ((b3 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j3);
            }
            j3 = (j3 << 6) | ((long) (b3 & Utf8.REPLACEMENT_BYTE));
        }
        this.f53055b += i4;
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public int m46076a() {
        return this.f53056c - this.f53055b;
    }

    /* JADX INFO: renamed from: a */
    public String m46077a(char c3) {
        if (m46076a() == 0) {
            return null;
        }
        int i3 = this.f53055b;
        while (i3 < this.f53056c && this.f53054a[i3] != c3) {
            i3++;
        }
        byte[] bArr = this.f53054a;
        int i4 = this.f53055b;
        String strM53938a = AbstractC5288xp.m53938a(bArr, i4, i3 - i4);
        this.f53055b = i3;
        if (i3 < this.f53056c) {
            this.f53055b = i3 + 1;
        }
        return strM53938a;
    }

    /* JADX INFO: renamed from: a */
    public String m46078a(int i3, Charset charset) {
        String str = new String(this.f53054a, this.f53055b, i3, charset);
        this.f53055b += i3;
        return str;
    }

    /* JADX INFO: renamed from: a */
    public void m46079a(int i3) {
        if (i3 > m46084b()) {
            this.f53054a = Arrays.copyOf(this.f53054a, i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m46080a(C5353zg c5353zg, int i3) {
        m46083a(c5353zg.f60903a, 0, i3);
        c5353zg.m54480c(0);
    }

    /* JADX INFO: renamed from: a */
    public void m46081a(byte[] bArr) {
        m46082a(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public void m46082a(byte[] bArr, int i3) {
        this.f53054a = bArr;
        this.f53056c = i3;
        this.f53055b = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m46083a(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.f53054a, this.f53055b, bArr, i3, i4);
        this.f53055b += i4;
    }

    /* JADX INFO: renamed from: b */
    public int m46084b() {
        return this.f53054a.length;
    }

    /* JADX INFO: renamed from: b */
    public String m46085b(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i4 = this.f53055b;
        int i5 = (i4 + i3) - 1;
        String strM53938a = AbstractC5288xp.m53938a(this.f53054a, i4, (i5 >= this.f53056c || this.f53054a[i5] != 0) ? i3 : i3 - 1);
        this.f53055b += i3;
        return strM53938a;
    }

    /* JADX INFO: renamed from: c */
    public String m46086c(int i3) {
        return m46078a(i3, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m46087c() {
        return this.f53054a;
    }

    /* JADX INFO: renamed from: d */
    public int m46088d() {
        return this.f53055b;
    }

    /* JADX INFO: renamed from: d */
    public void m46089d(int i3) {
        m46082a(m46084b() < i3 ? new byte[i3] : this.f53054a, i3);
    }

    /* JADX INFO: renamed from: e */
    public int m46090e() {
        return this.f53056c;
    }

    /* JADX INFO: renamed from: e */
    public void m46091e(int i3) {
        AbstractC4198b1.m46366a(i3 >= 0 && i3 <= this.f53054a.length);
        this.f53056c = i3;
    }

    /* JADX INFO: renamed from: f */
    public char m46092f() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        return (char) ((bArr[i3 + 1] & 255) | ((bArr[i3] & 255) << 8));
    }

    /* JADX INFO: renamed from: f */
    public void m46093f(int i3) {
        AbstractC4198b1.m46366a(i3 >= 0 && i3 <= this.f53056c);
        this.f53055b = i3;
    }

    /* JADX INFO: renamed from: g */
    public int m46094g() {
        return this.f53054a[this.f53055b] & 255;
    }

    /* JADX INFO: renamed from: g */
    public void m46095g(int i3) {
        m46093f(this.f53055b + i3);
    }

    /* JADX INFO: renamed from: h */
    public double m46096h() {
        return Double.longBitsToDouble(m46107s());
    }

    /* JADX INFO: renamed from: i */
    public float m46097i() {
        return Float.intBitsToFloat(m46098j());
    }

    /* JADX INFO: renamed from: j */
    public int m46098j() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = ((bArr[i3 + 1] & 255) << 16) | ((bArr[i3] & 255) << 24);
        int i5 = i3 + 3;
        int i6 = i4 | ((bArr[i3 + 2] & 255) << 8);
        this.f53055b = i3 + 4;
        return (bArr[i5] & 255) | i6;
    }

    /* JADX INFO: renamed from: k */
    public int m46099k() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 2;
        int i5 = ((bArr[i3 + 1] & 255) << 8) | (((bArr[i3] & 255) << 24) >> 8);
        this.f53055b = i3 + 3;
        return (bArr[i4] & 255) | i5;
    }

    /* JADX INFO: renamed from: l */
    public String m46100l() {
        if (m46076a() == 0) {
            return null;
        }
        int i3 = this.f53055b;
        while (i3 < this.f53056c && !AbstractC5288xp.m53995h(this.f53054a[i3])) {
            i3++;
        }
        int i4 = this.f53055b;
        if (i3 - i4 >= 3) {
            byte[] bArr = this.f53054a;
            if (bArr[i4] == -17 && bArr[i4 + 1] == -69 && bArr[i4 + 2] == -65) {
                this.f53055b = i4 + 3;
            }
        }
        byte[] bArr2 = this.f53054a;
        int i5 = this.f53055b;
        String strM53938a = AbstractC5288xp.m53938a(bArr2, i5, i3 - i5);
        this.f53055b = i3;
        int i6 = this.f53056c;
        if (i3 == i6) {
            return strM53938a;
        }
        byte[] bArr3 = this.f53054a;
        if (bArr3[i3] == 13) {
            int i7 = i3 + 1;
            this.f53055b = i7;
            if (i7 == i6) {
                return strM53938a;
            }
        }
        int i8 = this.f53055b;
        if (bArr3[i8] == 10) {
            this.f53055b = i8 + 1;
        }
        return strM53938a;
    }

    /* JADX INFO: renamed from: m */
    public int m46101m() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = ((bArr[i3 + 1] & 255) << 8) | (bArr[i3] & 255);
        int i5 = i3 + 3;
        int i6 = i4 | ((bArr[i3 + 2] & 255) << 16);
        this.f53055b = i3 + 4;
        return ((bArr[i5] & 255) << 24) | i6;
    }

    /* JADX INFO: renamed from: n */
    public long m46102n() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 7;
        long j3 = (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i3 + 6]) & 255) << 48);
        this.f53055b = i3 + 8;
        return ((((long) bArr[i4]) & 255) << 56) | j3;
    }

    /* JADX INFO: renamed from: o */
    public short m46103o() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 1;
        int i5 = bArr[i3] & 255;
        this.f53055b = i3 + 2;
        return (short) (((bArr[i4] & 255) << 8) | i5);
    }

    /* JADX INFO: renamed from: p */
    public long m46104p() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 3;
        long j3 = (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16);
        this.f53055b = i3 + 4;
        return ((((long) bArr[i4]) & 255) << 24) | j3;
    }

    /* JADX INFO: renamed from: q */
    public int m46105q() {
        int iM46101m = m46101m();
        if (iM46101m >= 0) {
            return iM46101m;
        }
        throw new IllegalStateException("Top bit not zero: " + iM46101m);
    }

    /* JADX INFO: renamed from: r */
    public int m46106r() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 1;
        int i5 = bArr[i3] & 255;
        this.f53055b = i3 + 2;
        return ((bArr[i4] & 255) << 8) | i5;
    }

    /* JADX INFO: renamed from: s */
    public long m46107s() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 7;
        long j3 = ((((long) bArr[i3]) & 255) << 56) | ((((long) bArr[i3 + 1]) & 255) << 48) | ((((long) bArr[i3 + 2]) & 255) << 40) | ((((long) bArr[i3 + 3]) & 255) << 32) | ((((long) bArr[i3 + 4]) & 255) << 24) | ((((long) bArr[i3 + 5]) & 255) << 16) | ((((long) bArr[i3 + 6]) & 255) << 8);
        this.f53055b = i3 + 8;
        return (((long) bArr[i4]) & 255) | j3;
    }

    /* JADX INFO: renamed from: t */
    public String m46108t() {
        return m46077a((char) 0);
    }

    /* JADX INFO: renamed from: u */
    public short m46109u() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 1;
        int i5 = (bArr[i3] & 255) << 8;
        this.f53055b = i3 + 2;
        return (short) ((bArr[i4] & 255) | i5);
    }

    /* JADX INFO: renamed from: v */
    public int m46110v() {
        return (m46111w() << 21) | (m46111w() << 14) | (m46111w() << 7) | m46111w();
    }

    /* JADX INFO: renamed from: w */
    public int m46111w() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        this.f53055b = i3 + 1;
        return bArr[i3] & 255;
    }

    /* JADX INFO: renamed from: x */
    public int m46112x() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = (bArr[i3 + 1] & 255) | ((bArr[i3] & 255) << 8);
        this.f53055b = i3 + 4;
        return i4;
    }

    /* JADX INFO: renamed from: y */
    public long m46113y() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 3;
        long j3 = ((((long) bArr[i3]) & 255) << 24) | ((((long) bArr[i3 + 1]) & 255) << 16) | ((((long) bArr[i3 + 2]) & 255) << 8);
        this.f53055b = i3 + 4;
        return (((long) bArr[i4]) & 255) | j3;
    }

    /* JADX INFO: renamed from: z */
    public int m46114z() {
        byte[] bArr = this.f53054a;
        int i3 = this.f53055b;
        int i4 = i3 + 2;
        int i5 = ((bArr[i3 + 1] & 255) << 8) | ((bArr[i3] & 255) << 16);
        this.f53055b = i3 + 3;
        return (bArr[i4] & 255) | i5;
    }
}
