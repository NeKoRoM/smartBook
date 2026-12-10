package com.google.android.exoplayer2.util;

import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.common.primitives.UnsignedBytes;
import java.nio.charset.Charset;
import java.util.Arrays;
import okhttp3.internal.http2.Settings;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class ParsableByteArray {

    /* JADX INFO: renamed from: d */
    private static final char[] f80566d = {'\r', '\n'};

    /* JADX INFO: renamed from: e */
    private static final char[] f80567e = {'\n'};

    /* JADX INFO: renamed from: f */
    private static final ImmutableSet f80568f = ImmutableSet.m80302E(Charsets.f85966a, Charsets.f85968c, Charsets.f85971f, Charsets.f85969d, Charsets.f85970e);

    /* JADX INFO: renamed from: a */
    private byte[] f80569a;

    /* JADX INFO: renamed from: b */
    private int f80570b;

    /* JADX INFO: renamed from: c */
    private int f80571c;

    public ParsableByteArray() {
        this.f80569a = Util.f80622f;
    }

    public ParsableByteArray(int i3) {
        this.f80569a = new byte[i3];
        this.f80571c = i3;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f80569a = bArr;
        this.f80571c = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i3) {
        this.f80569a = bArr;
        this.f80571c = i3;
    }

    /* JADX INFO: renamed from: W */
    private void m73829W(Charset charset) {
        if (m73832m(charset, f80566d) == '\r') {
            m73832m(charset, f80567e);
        }
    }

    /* JADX INFO: renamed from: d */
    private int m73830d(Charset charset) {
        int i3;
        if (charset.equals(Charsets.f85968c) || charset.equals(Charsets.f85966a)) {
            i3 = 1;
        } else {
            if (!charset.equals(Charsets.f85971f) && !charset.equals(Charsets.f85970e) && !charset.equals(Charsets.f85969d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i3 = 2;
        }
        int i4 = this.f80570b;
        while (true) {
            int i5 = this.f80571c;
            if (i4 >= i5 - (i3 - 1)) {
                return i5;
            }
            if ((charset.equals(Charsets.f85968c) || charset.equals(Charsets.f85966a)) && Util.m74059u0(this.f80569a[i4])) {
                return i4;
            }
            if (charset.equals(Charsets.f85971f) || charset.equals(Charsets.f85969d)) {
                byte[] bArr = this.f80569a;
                if (bArr[i4] == 0 && Util.m74059u0(bArr[i4 + 1])) {
                    return i4;
                }
            }
            if (charset.equals(Charsets.f85970e)) {
                byte[] bArr2 = this.f80569a;
                if (bArr2[i4 + 1] == 0 && Util.m74059u0(bArr2[i4])) {
                    return i4;
                }
            }
            i4 += i3;
        }
    }

    /* JADX INFO: renamed from: i */
    private int m73831i(Charset charset) {
        byte bM81641c;
        char cM81644f;
        int i3 = 1;
        if ((charset.equals(Charsets.f85968c) || charset.equals(Charsets.f85966a)) && m73855a() >= 1) {
            bM81641c = (byte) Chars.m81641c(UnsignedBytes.m81763d(this.f80569a[this.f80570b]));
        } else {
            if ((charset.equals(Charsets.f85971f) || charset.equals(Charsets.f85969d)) && m73855a() >= 2) {
                byte[] bArr = this.f80569a;
                int i4 = this.f80570b;
                cM81644f = Chars.m81644f(bArr[i4], bArr[i4 + 1]);
            } else {
                if (!charset.equals(Charsets.f85970e) || m73855a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f80569a;
                int i5 = this.f80570b;
                cM81644f = Chars.m81644f(bArr2[i5 + 1], bArr2[i5]);
            }
            bM81641c = (byte) cM81644f;
            i3 = 2;
        }
        return (Chars.m81641c(bM81641c) << 16) + i3;
    }

    /* JADX INFO: renamed from: m */
    private char m73832m(Charset charset, char[] cArr) {
        int iM73831i = m73831i(charset);
        if (iM73831i == 0) {
            return (char) 0;
        }
        char c3 = (char) (iM73831i >> 16);
        if (!Chars.m81643e(cArr, c3)) {
            return (char) 0;
        }
        this.f80570b += iM73831i & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        return c3;
    }

    /* JADX INFO: renamed from: A */
    public long m73833A() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        long j3 = (((long) bArr[i3]) & 255) << 56;
        int i5 = i3 + 2;
        this.f80570b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 48);
        int i6 = i3 + 3;
        this.f80570b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 40);
        int i7 = i3 + 4;
        this.f80570b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i3 + 5;
        this.f80570b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 24);
        int i9 = i3 + 6;
        this.f80570b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 16);
        int i10 = i3 + 7;
        this.f80570b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 8);
        this.f80570b = i3 + 8;
        return (((long) bArr[i10]) & 255) | j9;
    }

    /* JADX INFO: renamed from: B */
    public String m73834B() {
        return m73865n((char) 0);
    }

    /* JADX INFO: renamed from: C */
    public String m73835C(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i4 = this.f80570b;
        int i5 = (i4 + i3) - 1;
        String strM73967F = Util.m73967F(this.f80569a, i4, (i5 >= this.f80571c || this.f80569a[i5] != 0) ? i3 : i3 - 1);
        this.f80570b += i3;
        return strM73967F;
    }

    /* JADX INFO: renamed from: D */
    public short m73836D() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.f80570b = i3 + 2;
        return (short) ((bArr[i4] & 255) | i5);
    }

    /* JADX INFO: renamed from: E */
    public String m73837E(int i3) {
        return m73838F(i3, Charsets.f85968c);
    }

    /* JADX INFO: renamed from: F */
    public String m73838F(int i3, Charset charset) {
        String str = new String(this.f80569a, this.f80570b, i3, charset);
        this.f80570b += i3;
        return str;
    }

    /* JADX INFO: renamed from: G */
    public int m73839G() {
        return (m73840H() << 21) | (m73840H() << 14) | (m73840H() << 7) | m73840H();
    }

    /* JADX INFO: renamed from: H */
    public int m73840H() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        this.f80570b = i3 + 1;
        return bArr[i3] & 255;
    }

    /* JADX INFO: renamed from: I */
    public int m73841I() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.f80570b = i3 + 2;
        int i6 = (bArr[i4] & 255) | i5;
        this.f80570b = i3 + 4;
        return i6;
    }

    /* JADX INFO: renamed from: J */
    public long m73842J() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        long j3 = (((long) bArr[i3]) & 255) << 24;
        int i5 = i3 + 2;
        this.f80570b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i3 + 3;
        this.f80570b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        this.f80570b = i3 + 4;
        return (((long) bArr[i6]) & 255) | j5;
    }

    /* JADX INFO: renamed from: K */
    public int m73843K() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = (bArr[i3] & 255) << 16;
        int i6 = i3 + 2;
        this.f80570b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.f80570b = i3 + 3;
        return (bArr[i6] & 255) | i7;
    }

    /* JADX INFO: renamed from: L */
    public int m73844L() {
        int iM73868q = m73868q();
        if (iM73868q >= 0) {
            return iM73868q;
        }
        throw new IllegalStateException("Top bit not zero: " + iM73868q);
    }

    /* JADX INFO: renamed from: M */
    public long m73845M() {
        long jM73833A = m73833A();
        if (jM73833A >= 0) {
            return jM73833A;
        }
        throw new IllegalStateException("Top bit not zero: " + jM73833A);
    }

    /* JADX INFO: renamed from: N */
    public int m73846N() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.f80570b = i3 + 2;
        return (bArr[i4] & 255) | i5;
    }

    /* JADX INFO: renamed from: O */
    public long m73847O() {
        int i3;
        int i4;
        long j3 = this.f80569a[this.f80570b];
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
            byte b3 = this.f80569a[this.f80570b + i3];
            if ((b3 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j3);
            }
            j3 = (j3 << 6) | ((long) (b3 & Utf8.REPLACEMENT_BYTE));
        }
        this.f80570b += i4;
        return j3;
    }

    /* JADX INFO: renamed from: P */
    public Charset m73848P() {
        if (m73855a() >= 3) {
            byte[] bArr = this.f80569a;
            int i3 = this.f80570b;
            if (bArr[i3] == -17 && bArr[i3 + 1] == -69 && bArr[i3 + 2] == -65) {
                this.f80570b = i3 + 3;
                return Charsets.f85968c;
            }
        }
        if (m73855a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f80569a;
        int i4 = this.f80570b;
        byte b3 = bArr2[i4];
        if (b3 == -2 && bArr2[i4 + 1] == -1) {
            this.f80570b = i4 + 2;
            return Charsets.f85969d;
        }
        if (b3 != -1 || bArr2[i4 + 1] != -2) {
            return null;
        }
        this.f80570b = i4 + 2;
        return Charsets.f85970e;
    }

    /* JADX INFO: renamed from: Q */
    public void m73849Q(int i3) {
        m73851S(m73856b() < i3 ? new byte[i3] : this.f80569a, i3);
    }

    /* JADX INFO: renamed from: R */
    public void m73850R(byte[] bArr) {
        m73851S(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: S */
    public void m73851S(byte[] bArr, int i3) {
        this.f80569a = bArr;
        this.f80571c = i3;
        this.f80570b = 0;
    }

    /* JADX INFO: renamed from: T */
    public void m73852T(int i3) {
        Assertions.m73582a(i3 >= 0 && i3 <= this.f80569a.length);
        this.f80571c = i3;
    }

    /* JADX INFO: renamed from: U */
    public void m73853U(int i3) {
        Assertions.m73582a(i3 >= 0 && i3 <= this.f80571c);
        this.f80570b = i3;
    }

    /* JADX INFO: renamed from: V */
    public void m73854V(int i3) {
        m73853U(this.f80570b + i3);
    }

    /* JADX INFO: renamed from: a */
    public int m73855a() {
        return this.f80571c - this.f80570b;
    }

    /* JADX INFO: renamed from: b */
    public int m73856b() {
        return this.f80569a.length;
    }

    /* JADX INFO: renamed from: c */
    public void m73857c(int i3) {
        if (i3 > m73856b()) {
            this.f80569a = Arrays.copyOf(this.f80569a, i3);
        }
    }

    /* JADX INFO: renamed from: e */
    public byte[] m73858e() {
        return this.f80569a;
    }

    /* JADX INFO: renamed from: f */
    public int m73859f() {
        return this.f80570b;
    }

    /* JADX INFO: renamed from: g */
    public int m73860g() {
        return this.f80571c;
    }

    /* JADX INFO: renamed from: h */
    public char m73861h(Charset charset) {
        Assertions.m73583b(f80568f.contains(charset), "Unsupported charset: " + charset);
        return (char) (m73831i(charset) >> 16);
    }

    /* JADX INFO: renamed from: j */
    public int m73862j() {
        return this.f80569a[this.f80570b] & 255;
    }

    /* JADX INFO: renamed from: k */
    public void m73863k(ParsableBitArray parsableBitArray, int i3) {
        m73864l(parsableBitArray.f80562a, 0, i3);
        parsableBitArray.m73825p(0);
    }

    /* JADX INFO: renamed from: l */
    public void m73864l(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.f80569a, this.f80570b, bArr, i3, i4);
        this.f80570b += i4;
    }

    /* JADX INFO: renamed from: n */
    public String m73865n(char c3) {
        if (m73855a() == 0) {
            return null;
        }
        int i3 = this.f80570b;
        while (i3 < this.f80571c && this.f80569a[i3] != c3) {
            i3++;
        }
        byte[] bArr = this.f80569a;
        int i4 = this.f80570b;
        String strM73967F = Util.m73967F(bArr, i4, i3 - i4);
        this.f80570b = i3;
        if (i3 < this.f80571c) {
            this.f80570b = i3 + 1;
        }
        return strM73967F;
    }

    /* JADX INFO: renamed from: o */
    public double m73866o() {
        return Double.longBitsToDouble(m73833A());
    }

    /* JADX INFO: renamed from: p */
    public float m73867p() {
        return Float.intBitsToFloat(m73868q());
    }

    /* JADX INFO: renamed from: q */
    public int m73868q() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = (bArr[i3] & 255) << 24;
        int i6 = i3 + 2;
        this.f80570b = i6;
        int i7 = ((bArr[i4] & 255) << 16) | i5;
        int i8 = i3 + 3;
        this.f80570b = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 8);
        this.f80570b = i3 + 4;
        return (bArr[i8] & 255) | i9;
    }

    /* JADX INFO: renamed from: r */
    public int m73869r() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = ((bArr[i3] & 255) << 24) >> 8;
        int i6 = i3 + 2;
        this.f80570b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.f80570b = i3 + 3;
        return (bArr[i6] & 255) | i7;
    }

    /* JADX INFO: renamed from: s */
    public String m73870s() {
        return m73871t(Charsets.f85968c);
    }

    /* JADX INFO: renamed from: t */
    public String m73871t(Charset charset) {
        Assertions.m73583b(f80568f.contains(charset), "Unsupported charset: " + charset);
        if (m73855a() == 0) {
            return null;
        }
        if (!charset.equals(Charsets.f85966a)) {
            m73848P();
        }
        String strM73838F = m73838F(m73830d(charset) - this.f80570b, charset);
        if (this.f80570b == this.f80571c) {
            return strM73838F;
        }
        m73829W(charset);
        return strM73838F;
    }

    /* JADX INFO: renamed from: u */
    public int m73872u() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.f80570b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        int i8 = i3 + 3;
        this.f80570b = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 16);
        this.f80570b = i3 + 4;
        return ((bArr[i8] & 255) << 24) | i9;
    }

    /* JADX INFO: renamed from: v */
    public long m73873v() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        long j3 = ((long) bArr[i3]) & 255;
        int i5 = i3 + 2;
        this.f80570b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        int i6 = i3 + 3;
        this.f80570b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        int i7 = i3 + 4;
        this.f80570b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i3 + 5;
        this.f80570b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 32);
        int i9 = i3 + 6;
        this.f80570b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 40);
        int i10 = i3 + 7;
        this.f80570b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 48);
        this.f80570b = i3 + 8;
        return ((((long) bArr[i10]) & 255) << 56) | j9;
    }

    /* JADX INFO: renamed from: w */
    public short m73874w() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = bArr[i3] & 255;
        this.f80570b = i3 + 2;
        return (short) (((bArr[i4] & 255) << 8) | i5);
    }

    /* JADX INFO: renamed from: x */
    public long m73875x() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        long j3 = ((long) bArr[i3]) & 255;
        int i5 = i3 + 2;
        this.f80570b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        int i6 = i3 + 3;
        this.f80570b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        this.f80570b = i3 + 4;
        return ((((long) bArr[i6]) & 255) << 24) | j5;
    }

    /* JADX INFO: renamed from: y */
    public int m73876y() {
        int iM73872u = m73872u();
        if (iM73872u >= 0) {
            return iM73872u;
        }
        throw new IllegalStateException("Top bit not zero: " + iM73872u);
    }

    /* JADX INFO: renamed from: z */
    public int m73877z() {
        byte[] bArr = this.f80569a;
        int i3 = this.f80570b;
        int i4 = i3 + 1;
        this.f80570b = i4;
        int i5 = bArr[i3] & 255;
        this.f80570b = i3 + 2;
        return ((bArr[i4] & 255) << 8) | i5;
    }
}
