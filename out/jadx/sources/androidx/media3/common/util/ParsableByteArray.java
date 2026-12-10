package androidx.media3.common.util;

import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Chars;
import com.google.common.primitives.UnsignedBytes;
import java.nio.charset.Charset;
import java.util.Arrays;
import okhttp3.internal.http2.Settings;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class ParsableByteArray {

    /* JADX INFO: renamed from: d */
    private static final char[] f39914d = {'\r', '\n'};

    /* JADX INFO: renamed from: e */
    private static final char[] f39915e = {'\n'};

    /* JADX INFO: renamed from: f */
    private static final ImmutableSet f39916f = ImmutableSet.m80302E(Charsets.f85966a, Charsets.f85968c, Charsets.f85971f, Charsets.f85969d, Charsets.f85970e);

    /* JADX INFO: renamed from: a */
    private byte[] f39917a;

    /* JADX INFO: renamed from: b */
    private int f39918b;

    /* JADX INFO: renamed from: c */
    private int f39919c;

    public ParsableByteArray() {
        this.f39917a = Util.f39948f;
    }

    public ParsableByteArray(int i3) {
        this.f39917a = new byte[i3];
        this.f39919c = i3;
    }

    public ParsableByteArray(byte[] bArr) {
        this.f39917a = bArr;
        this.f39919c = bArr.length;
    }

    public ParsableByteArray(byte[] bArr, int i3) {
        this.f39917a = bArr;
        this.f39919c = i3;
    }

    /* JADX INFO: renamed from: W */
    private void m32828W(Charset charset) {
        if (m32831m(charset, f39914d) == '\r') {
            m32831m(charset, f39915e);
        }
    }

    /* JADX INFO: renamed from: d */
    private int m32829d(Charset charset) {
        int i3;
        if (charset.equals(Charsets.f85968c) || charset.equals(Charsets.f85966a)) {
            i3 = 1;
        } else {
            if (!charset.equals(Charsets.f85971f) && !charset.equals(Charsets.f85970e) && !charset.equals(Charsets.f85969d)) {
                throw new IllegalArgumentException("Unsupported charset: " + charset);
            }
            i3 = 2;
        }
        int i4 = this.f39918b;
        while (true) {
            int i5 = this.f39919c;
            if (i4 >= i5 - (i3 - 1)) {
                return i5;
            }
            if ((charset.equals(Charsets.f85968c) || charset.equals(Charsets.f85966a)) && Util.m33039y0(this.f39917a[i4])) {
                return i4;
            }
            if (charset.equals(Charsets.f85971f) || charset.equals(Charsets.f85969d)) {
                byte[] bArr = this.f39917a;
                if (bArr[i4] == 0 && Util.m33039y0(bArr[i4 + 1])) {
                    return i4;
                }
            }
            if (charset.equals(Charsets.f85970e)) {
                byte[] bArr2 = this.f39917a;
                if (bArr2[i4 + 1] == 0 && Util.m33039y0(bArr2[i4])) {
                    return i4;
                }
            }
            i4 += i3;
        }
    }

    /* JADX INFO: renamed from: i */
    private int m32830i(Charset charset) {
        byte bM81641c;
        char cM81644f;
        int i3 = 1;
        if ((charset.equals(Charsets.f85968c) || charset.equals(Charsets.f85966a)) && m32854a() >= 1) {
            bM81641c = (byte) Chars.m81641c(UnsignedBytes.m81763d(this.f39917a[this.f39918b]));
        } else {
            if ((charset.equals(Charsets.f85971f) || charset.equals(Charsets.f85969d)) && m32854a() >= 2) {
                byte[] bArr = this.f39917a;
                int i4 = this.f39918b;
                cM81644f = Chars.m81644f(bArr[i4], bArr[i4 + 1]);
            } else {
                if (!charset.equals(Charsets.f85970e) || m32854a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.f39917a;
                int i5 = this.f39918b;
                cM81644f = Chars.m81644f(bArr2[i5 + 1], bArr2[i5]);
            }
            bM81641c = (byte) cM81644f;
            i3 = 2;
        }
        return (Chars.m81641c(bM81641c) << 16) + i3;
    }

    /* JADX INFO: renamed from: m */
    private char m32831m(Charset charset, char[] cArr) {
        int iM32830i = m32830i(charset);
        if (iM32830i == 0) {
            return (char) 0;
        }
        char c3 = (char) (iM32830i >> 16);
        if (!Chars.m81643e(cArr, c3)) {
            return (char) 0;
        }
        this.f39918b += iM32830i & Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        return c3;
    }

    /* JADX INFO: renamed from: A */
    public long m32832A() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        long j3 = (((long) bArr[i3]) & 255) << 56;
        int i5 = i3 + 2;
        this.f39918b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 48);
        int i6 = i3 + 3;
        this.f39918b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 40);
        int i7 = i3 + 4;
        this.f39918b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i3 + 5;
        this.f39918b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 24);
        int i9 = i3 + 6;
        this.f39918b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 16);
        int i10 = i3 + 7;
        this.f39918b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 8);
        this.f39918b = i3 + 8;
        return (((long) bArr[i10]) & 255) | j9;
    }

    /* JADX INFO: renamed from: B */
    public String m32833B() {
        return m32864n((char) 0);
    }

    /* JADX INFO: renamed from: C */
    public String m32834C(int i3) {
        if (i3 == 0) {
            return "";
        }
        int i4 = this.f39918b;
        int i5 = (i4 + i3) - 1;
        String strM32931E = Util.m32931E(this.f39917a, i4, (i5 >= this.f39919c || this.f39917a[i5] != 0) ? i3 : i3 - 1);
        this.f39918b += i3;
        return strM32931E;
    }

    /* JADX INFO: renamed from: D */
    public short m32835D() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.f39918b = i3 + 2;
        return (short) ((bArr[i4] & 255) | i5);
    }

    /* JADX INFO: renamed from: E */
    public String m32836E(int i3) {
        return m32837F(i3, Charsets.f85968c);
    }

    /* JADX INFO: renamed from: F */
    public String m32837F(int i3, Charset charset) {
        String str = new String(this.f39917a, this.f39918b, i3, charset);
        this.f39918b += i3;
        return str;
    }

    /* JADX INFO: renamed from: G */
    public int m32838G() {
        return (m32839H() << 21) | (m32839H() << 14) | (m32839H() << 7) | m32839H();
    }

    /* JADX INFO: renamed from: H */
    public int m32839H() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        this.f39918b = i3 + 1;
        return bArr[i3] & 255;
    }

    /* JADX INFO: renamed from: I */
    public int m32840I() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.f39918b = i3 + 2;
        int i6 = (bArr[i4] & 255) | i5;
        this.f39918b = i3 + 4;
        return i6;
    }

    /* JADX INFO: renamed from: J */
    public long m32841J() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        long j3 = (((long) bArr[i3]) & 255) << 24;
        int i5 = i3 + 2;
        this.f39918b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i3 + 3;
        this.f39918b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 8);
        this.f39918b = i3 + 4;
        return (((long) bArr[i6]) & 255) | j5;
    }

    /* JADX INFO: renamed from: K */
    public int m32842K() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = (bArr[i3] & 255) << 16;
        int i6 = i3 + 2;
        this.f39918b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.f39918b = i3 + 3;
        return (bArr[i6] & 255) | i7;
    }

    /* JADX INFO: renamed from: L */
    public int m32843L() {
        int iM32867q = m32867q();
        if (iM32867q >= 0) {
            return iM32867q;
        }
        throw new IllegalStateException("Top bit not zero: " + iM32867q);
    }

    /* JADX INFO: renamed from: M */
    public long m32844M() {
        long jM32832A = m32832A();
        if (jM32832A >= 0) {
            return jM32832A;
        }
        throw new IllegalStateException("Top bit not zero: " + jM32832A);
    }

    /* JADX INFO: renamed from: N */
    public int m32845N() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = (bArr[i3] & 255) << 8;
        this.f39918b = i3 + 2;
        return (bArr[i4] & 255) | i5;
    }

    /* JADX INFO: renamed from: O */
    public long m32846O() {
        int i3;
        int i4;
        long j3 = this.f39917a[this.f39918b];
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
            byte b3 = this.f39917a[this.f39918b + i3];
            if ((b3 & 192) != 128) {
                throw new NumberFormatException("Invalid UTF-8 sequence continuation byte: " + j3);
            }
            j3 = (j3 << 6) | ((long) (b3 & Utf8.REPLACEMENT_BYTE));
        }
        this.f39918b += i4;
        return j3;
    }

    /* JADX INFO: renamed from: P */
    public Charset m32847P() {
        if (m32854a() >= 3) {
            byte[] bArr = this.f39917a;
            int i3 = this.f39918b;
            if (bArr[i3] == -17 && bArr[i3 + 1] == -69 && bArr[i3 + 2] == -65) {
                this.f39918b = i3 + 3;
                return Charsets.f85968c;
            }
        }
        if (m32854a() < 2) {
            return null;
        }
        byte[] bArr2 = this.f39917a;
        int i4 = this.f39918b;
        byte b3 = bArr2[i4];
        if (b3 == -2 && bArr2[i4 + 1] == -1) {
            this.f39918b = i4 + 2;
            return Charsets.f85969d;
        }
        if (b3 != -1 || bArr2[i4 + 1] != -2) {
            return null;
        }
        this.f39918b = i4 + 2;
        return Charsets.f85970e;
    }

    /* JADX INFO: renamed from: Q */
    public void m32848Q(int i3) {
        m32850S(m32855b() < i3 ? new byte[i3] : this.f39917a, i3);
    }

    /* JADX INFO: renamed from: R */
    public void m32849R(byte[] bArr) {
        m32850S(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: S */
    public void m32850S(byte[] bArr, int i3) {
        this.f39917a = bArr;
        this.f39919c = i3;
        this.f39918b = 0;
    }

    /* JADX INFO: renamed from: T */
    public void m32851T(int i3) {
        Assertions.m32640a(i3 >= 0 && i3 <= this.f39917a.length);
        this.f39919c = i3;
    }

    /* JADX INFO: renamed from: U */
    public void m32852U(int i3) {
        Assertions.m32640a(i3 >= 0 && i3 <= this.f39919c);
        this.f39918b = i3;
    }

    /* JADX INFO: renamed from: V */
    public void m32853V(int i3) {
        m32852U(this.f39918b + i3);
    }

    /* JADX INFO: renamed from: a */
    public int m32854a() {
        return this.f39919c - this.f39918b;
    }

    /* JADX INFO: renamed from: b */
    public int m32855b() {
        return this.f39917a.length;
    }

    /* JADX INFO: renamed from: c */
    public void m32856c(int i3) {
        if (i3 > m32855b()) {
            this.f39917a = Arrays.copyOf(this.f39917a, i3);
        }
    }

    /* JADX INFO: renamed from: e */
    public byte[] m32857e() {
        return this.f39917a;
    }

    /* JADX INFO: renamed from: f */
    public int m32858f() {
        return this.f39918b;
    }

    /* JADX INFO: renamed from: g */
    public int m32859g() {
        return this.f39919c;
    }

    /* JADX INFO: renamed from: h */
    public char m32860h(Charset charset) {
        Assertions.m32641b(f39916f.contains(charset), "Unsupported charset: " + charset);
        return (char) (m32830i(charset) >> 16);
    }

    /* JADX INFO: renamed from: j */
    public int m32861j() {
        return this.f39917a[this.f39918b] & 255;
    }

    /* JADX INFO: renamed from: k */
    public void m32862k(ParsableBitArray parsableBitArray, int i3) {
        m32863l(parsableBitArray.f39910a, 0, i3);
        parsableBitArray.m32824p(0);
    }

    /* JADX INFO: renamed from: l */
    public void m32863l(byte[] bArr, int i3, int i4) {
        System.arraycopy(this.f39917a, this.f39918b, bArr, i3, i4);
        this.f39918b += i4;
    }

    /* JADX INFO: renamed from: n */
    public String m32864n(char c3) {
        if (m32854a() == 0) {
            return null;
        }
        int i3 = this.f39918b;
        while (i3 < this.f39919c && this.f39917a[i3] != c3) {
            i3++;
        }
        byte[] bArr = this.f39917a;
        int i4 = this.f39918b;
        String strM32931E = Util.m32931E(bArr, i4, i3 - i4);
        this.f39918b = i3;
        if (i3 < this.f39919c) {
            this.f39918b = i3 + 1;
        }
        return strM32931E;
    }

    /* JADX INFO: renamed from: o */
    public double m32865o() {
        return Double.longBitsToDouble(m32832A());
    }

    /* JADX INFO: renamed from: p */
    public float m32866p() {
        return Float.intBitsToFloat(m32867q());
    }

    /* JADX INFO: renamed from: q */
    public int m32867q() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = (bArr[i3] & 255) << 24;
        int i6 = i3 + 2;
        this.f39918b = i6;
        int i7 = ((bArr[i4] & 255) << 16) | i5;
        int i8 = i3 + 3;
        this.f39918b = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 8);
        this.f39918b = i3 + 4;
        return (bArr[i8] & 255) | i9;
    }

    /* JADX INFO: renamed from: r */
    public int m32868r() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = ((bArr[i3] & 255) << 24) >> 8;
        int i6 = i3 + 2;
        this.f39918b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        this.f39918b = i3 + 3;
        return (bArr[i6] & 255) | i7;
    }

    /* JADX INFO: renamed from: s */
    public String m32869s() {
        return m32870t(Charsets.f85968c);
    }

    /* JADX INFO: renamed from: t */
    public String m32870t(Charset charset) {
        Assertions.m32641b(f39916f.contains(charset), "Unsupported charset: " + charset);
        if (m32854a() == 0) {
            return null;
        }
        if (!charset.equals(Charsets.f85966a)) {
            m32847P();
        }
        String strM32837F = m32837F(m32829d(charset) - this.f39918b, charset);
        if (this.f39918b == this.f39919c) {
            return strM32837F;
        }
        m32828W(charset);
        return strM32837F;
    }

    /* JADX INFO: renamed from: u */
    public int m32871u() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = bArr[i3] & 255;
        int i6 = i3 + 2;
        this.f39918b = i6;
        int i7 = ((bArr[i4] & 255) << 8) | i5;
        int i8 = i3 + 3;
        this.f39918b = i8;
        int i9 = i7 | ((bArr[i6] & 255) << 16);
        this.f39918b = i3 + 4;
        return ((bArr[i8] & 255) << 24) | i9;
    }

    /* JADX INFO: renamed from: v */
    public long m32872v() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        long j3 = ((long) bArr[i3]) & 255;
        int i5 = i3 + 2;
        this.f39918b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        int i6 = i3 + 3;
        this.f39918b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        int i7 = i3 + 4;
        this.f39918b = i7;
        long j6 = j5 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i3 + 5;
        this.f39918b = i8;
        long j7 = j6 | ((((long) bArr[i7]) & 255) << 32);
        int i9 = i3 + 6;
        this.f39918b = i9;
        long j8 = j7 | ((((long) bArr[i8]) & 255) << 40);
        int i10 = i3 + 7;
        this.f39918b = i10;
        long j9 = j8 | ((((long) bArr[i9]) & 255) << 48);
        this.f39918b = i3 + 8;
        return ((((long) bArr[i10]) & 255) << 56) | j9;
    }

    /* JADX INFO: renamed from: w */
    public short m32873w() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = bArr[i3] & 255;
        this.f39918b = i3 + 2;
        return (short) (((bArr[i4] & 255) << 8) | i5);
    }

    /* JADX INFO: renamed from: x */
    public long m32874x() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        long j3 = ((long) bArr[i3]) & 255;
        int i5 = i3 + 2;
        this.f39918b = i5;
        long j4 = j3 | ((((long) bArr[i4]) & 255) << 8);
        int i6 = i3 + 3;
        this.f39918b = i6;
        long j5 = j4 | ((((long) bArr[i5]) & 255) << 16);
        this.f39918b = i3 + 4;
        return ((((long) bArr[i6]) & 255) << 24) | j5;
    }

    /* JADX INFO: renamed from: y */
    public int m32875y() {
        int iM32871u = m32871u();
        if (iM32871u >= 0) {
            return iM32871u;
        }
        throw new IllegalStateException("Top bit not zero: " + iM32871u);
    }

    /* JADX INFO: renamed from: z */
    public int m32876z() {
        byte[] bArr = this.f39917a;
        int i3 = this.f39918b;
        int i4 = i3 + 1;
        this.f39918b = i4;
        int i5 = bArr[i3] & 255;
        this.f39918b = i3 + 2;
        return ((bArr[i4] & 255) << 8) | i5;
    }
}
