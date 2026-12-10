package com.fasterxml.jackson.core;

import com.applovin.exoplayer2.common.base.Ascii;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class Base64Variant implements Serializable {

    /* JADX INFO: renamed from: b */
    private final transient int[] f69356b;

    /* JADX INFO: renamed from: c */
    private final transient char[] f69357c;

    /* JADX INFO: renamed from: d */
    private final transient byte[] f69358d;

    /* JADX INFO: renamed from: f */
    final String f69359f;

    /* JADX INFO: renamed from: g */
    private final char f69360g;

    /* JADX INFO: renamed from: h */
    private final int f69361h;

    /* JADX INFO: renamed from: i */
    private final boolean f69362i;

    /* JADX INFO: renamed from: j */
    private final PaddingReadBehaviour f69363j;

    /* JADX INFO: loaded from: classes4.dex */
    public enum PaddingReadBehaviour {
        PADDING_FORBIDDEN,
        PADDING_REQUIRED,
        PADDING_ALLOWED
    }

    public Base64Variant(Base64Variant base64Variant, String str, int i3) {
        this(base64Variant, str, base64Variant.f69362i, base64Variant.f69360g, i3);
    }

    public Base64Variant(Base64Variant base64Variant, String str, boolean z2, char c3, int i3) {
        this(base64Variant, str, z2, c3, base64Variant.f69363j, i3);
    }

    private Base64Variant(Base64Variant base64Variant, String str, boolean z2, char c3, PaddingReadBehaviour paddingReadBehaviour, int i3) {
        int[] iArr = new int[128];
        this.f69356b = iArr;
        char[] cArr = new char[64];
        this.f69357c = cArr;
        byte[] bArr = new byte[64];
        this.f69358d = bArr;
        this.f69359f = str;
        byte[] bArr2 = base64Variant.f69358d;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = base64Variant.f69357c;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = base64Variant.f69356b;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f69362i = z2;
        this.f69360g = c3;
        this.f69361h = i3;
        this.f69363j = paddingReadBehaviour;
    }

    public Base64Variant(String str, String str2, boolean z2, char c3, int i3) {
        int[] iArr = new int[128];
        this.f69356b = iArr;
        char[] cArr = new char[64];
        this.f69357c = cArr;
        this.f69358d = new byte[64];
        this.f69359f = str;
        this.f69362i = z2;
        this.f69360g = c3;
        this.f69361h = i3;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException("Base64Alphabet length must be exactly 64 (was " + length + ")");
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i4 = 0; i4 < length; i4++) {
            char c4 = this.f69357c[i4];
            this.f69358d[i4] = (byte) c4;
            this.f69356b[c4] = i4;
        }
        if (z2) {
            this.f69356b[c3] = -2;
        }
        this.f69363j = z2 ? PaddingReadBehaviour.PADDING_REQUIRED : PaddingReadBehaviour.PADDING_FORBIDDEN;
    }

    /* JADX INFO: renamed from: a */
    protected void m61841a() {
        throw new IllegalArgumentException(m61859u());
    }

    /* JADX INFO: renamed from: b */
    protected void m61842b() {
        throw new IllegalArgumentException(m61861w());
    }

    /* JADX INFO: renamed from: c */
    protected void m61843c(char c3, int i3, String str) {
        String str2;
        if (c3 <= ' ') {
            str2 = "Illegal white space character (code 0x" + Integer.toHexString(c3) + ") as character #" + (i3 + 1) + " of 4-char base64 unit: can only used between units";
        } else if (m61863y(c3)) {
            str2 = "Unexpected padding character ('" + m61858t() + "') as character #" + (i3 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(c3) || Character.isISOControl(c3)) {
            str2 = "Illegal character (code 0x" + Integer.toHexString(c3) + ") in base64 content";
        } else {
            str2 = "Illegal character '" + c3 + "' (code 0x" + Integer.toHexString(c3) + ") in base64 content";
        }
        if (str != null) {
            str2 = str2 + ": " + str;
        }
        throw new IllegalArgumentException(str2);
    }

    /* JADX INFO: renamed from: d */
    public boolean m61844d() {
        return this.f69363j != PaddingReadBehaviour.PADDING_FORBIDDEN;
    }

    /* JADX INFO: renamed from: e */
    public void m61845e(String str, ByteArrayBuilder byteArrayBuilder) {
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt > ' ') {
                int iM61847g = m61847g(cCharAt);
                if (iM61847g < 0) {
                    m61843c(cCharAt, 0, null);
                }
                if (i4 >= length) {
                    m61841a();
                }
                int i5 = i3 + 2;
                char cCharAt2 = str.charAt(i4);
                int iM61847g2 = m61847g(cCharAt2);
                if (iM61847g2 < 0) {
                    m61843c(cCharAt2, 1, null);
                }
                int i6 = (iM61847g << 6) | iM61847g2;
                if (i5 >= length) {
                    if (!m61860v()) {
                        byteArrayBuilder.m62790b(i6 >> 4);
                        return;
                    }
                    m61841a();
                }
                int i7 = i3 + 3;
                char cCharAt3 = str.charAt(i5);
                int iM61847g3 = m61847g(cCharAt3);
                if (iM61847g3 < 0) {
                    if (iM61847g3 != -2) {
                        m61843c(cCharAt3, 2, null);
                    }
                    if (!m61844d()) {
                        m61842b();
                    }
                    if (i7 >= length) {
                        m61841a();
                    }
                    i3 += 4;
                    char cCharAt4 = str.charAt(i7);
                    if (!m61863y(cCharAt4)) {
                        m61843c(cCharAt4, 3, "expected padding character '" + m61858t() + "'");
                    }
                    byteArrayBuilder.m62790b(i6 >> 4);
                } else {
                    int i8 = (i6 << 6) | iM61847g3;
                    if (i7 >= length) {
                        if (!m61860v()) {
                            byteArrayBuilder.m62792d(i8 >> 2);
                            return;
                        }
                        m61841a();
                    }
                    i3 += 4;
                    char cCharAt5 = str.charAt(i7);
                    int iM61847g4 = m61847g(cCharAt5);
                    if (iM61847g4 < 0) {
                        if (iM61847g4 != -2) {
                            m61843c(cCharAt5, 3, null);
                        }
                        if (!m61844d()) {
                            m61842b();
                        }
                        byteArrayBuilder.m62792d(i8 >> 2);
                    } else {
                        byteArrayBuilder.m62791c((i8 << 6) | iM61847g4);
                    }
                }
            } else {
                i3 = i4;
            }
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != Base64Variant.class) {
            return false;
        }
        Base64Variant base64Variant = (Base64Variant) obj;
        return base64Variant.f69360g == this.f69360g && base64Variant.f69361h == this.f69361h && base64Variant.f69362i == this.f69362i && base64Variant.f69363j == this.f69363j && this.f69359f.equals(base64Variant.f69359f);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m61846f(String str) {
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder();
        m61845e(str, byteArrayBuilder);
        return byteArrayBuilder.m62800n();
    }

    /* JADX INFO: renamed from: g */
    public int m61847g(char c3) {
        if (c3 <= 127) {
            return this.f69356b[c3];
        }
        return -1;
    }

    public String getName() {
        return this.f69359f;
    }

    public int hashCode() {
        return this.f69359f.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public int m61848i(int i3) {
        if (i3 <= 127) {
            return this.f69356b[i3];
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public String m61849j(byte[] bArr) {
        return m61850k(bArr, false);
    }

    /* JADX INFO: renamed from: k */
    public String m61850k(byte[] bArr, boolean z2) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder((length >> 2) + length + (length >> 3));
        if (z2) {
            sb.append('\"');
        }
        int iM61857s = m61857s() >> 2;
        int i3 = length - 3;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = i4 + 2;
            int i6 = ((bArr[i4 + 1] & 255) | (bArr[i4] << 8)) << 8;
            i4 += 3;
            m61853o(sb, i6 | (bArr[i5] & 255));
            iM61857s--;
            if (iM61857s <= 0) {
                sb.append('\\');
                sb.append('n');
                iM61857s = m61857s() >> 2;
            }
        }
        int i7 = length - i4;
        if (i7 > 0) {
            int i8 = i4 + 1;
            int i9 = bArr[i4] << Ascii.DLE;
            if (i7 == 2) {
                i9 |= (bArr[i8] & 255) << 8;
            }
            m61856r(sb, i9, i7);
        }
        if (z2) {
            sb.append('\"');
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public int m61851m(int i3, byte[] bArr, int i4) {
        byte[] bArr2 = this.f69358d;
        bArr[i4] = bArr2[(i3 >> 18) & 63];
        bArr[i4 + 1] = bArr2[(i3 >> 12) & 63];
        int i5 = i4 + 3;
        bArr[i4 + 2] = bArr2[(i3 >> 6) & 63];
        int i6 = i4 + 4;
        bArr[i5] = bArr2[i3 & 63];
        return i6;
    }

    /* JADX INFO: renamed from: n */
    public int m61852n(int i3, char[] cArr, int i4) {
        char[] cArr2 = this.f69357c;
        cArr[i4] = cArr2[(i3 >> 18) & 63];
        cArr[i4 + 1] = cArr2[(i3 >> 12) & 63];
        int i5 = i4 + 3;
        cArr[i4 + 2] = cArr2[(i3 >> 6) & 63];
        int i6 = i4 + 4;
        cArr[i5] = cArr2[i3 & 63];
        return i6;
    }

    /* JADX INFO: renamed from: o */
    public void m61853o(StringBuilder sb, int i3) {
        sb.append(this.f69357c[(i3 >> 18) & 63]);
        sb.append(this.f69357c[(i3 >> 12) & 63]);
        sb.append(this.f69357c[(i3 >> 6) & 63]);
        sb.append(this.f69357c[i3 & 63]);
    }

    /* JADX INFO: renamed from: p */
    public int m61854p(int i3, int i4, byte[] bArr, int i5) {
        byte[] bArr2 = this.f69358d;
        bArr[i5] = bArr2[(i3 >> 18) & 63];
        int i6 = i5 + 2;
        bArr[i5 + 1] = bArr2[(i3 >> 12) & 63];
        if (!m61862x()) {
            if (i4 != 2) {
                return i6;
            }
            int i7 = i5 + 3;
            bArr[i6] = this.f69358d[(i3 >> 6) & 63];
            return i7;
        }
        byte b3 = (byte) this.f69360g;
        int i8 = i5 + 3;
        bArr[i6] = i4 == 2 ? this.f69358d[(i3 >> 6) & 63] : b3;
        int i9 = i5 + 4;
        bArr[i8] = b3;
        return i9;
    }

    /* JADX INFO: renamed from: q */
    public int m61855q(int i3, int i4, char[] cArr, int i5) {
        char[] cArr2 = this.f69357c;
        cArr[i5] = cArr2[(i3 >> 18) & 63];
        int i6 = i5 + 2;
        cArr[i5 + 1] = cArr2[(i3 >> 12) & 63];
        if (m61862x()) {
            int i7 = i5 + 3;
            cArr[i6] = i4 == 2 ? this.f69357c[(i3 >> 6) & 63] : this.f69360g;
            int i8 = i5 + 4;
            cArr[i7] = this.f69360g;
            return i8;
        }
        if (i4 != 2) {
            return i6;
        }
        int i9 = i5 + 3;
        cArr[i6] = this.f69357c[(i3 >> 6) & 63];
        return i9;
    }

    /* JADX INFO: renamed from: r */
    public void m61856r(StringBuilder sb, int i3, int i4) {
        sb.append(this.f69357c[(i3 >> 18) & 63]);
        sb.append(this.f69357c[(i3 >> 12) & 63]);
        if (m61862x()) {
            sb.append(i4 == 2 ? this.f69357c[(i3 >> 6) & 63] : this.f69360g);
            sb.append(this.f69360g);
        } else if (i4 == 2) {
            sb.append(this.f69357c[(i3 >> 6) & 63]);
        }
    }

    /* JADX INFO: renamed from: s */
    public int m61857s() {
        return this.f69361h;
    }

    /* JADX INFO: renamed from: t */
    public char m61858t() {
        return this.f69360g;
    }

    public String toString() {
        return this.f69359f;
    }

    /* JADX INFO: renamed from: u */
    public String m61859u() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects padding (one or more '%c' characters) at the end. This Base64Variant might have been incorrectly configured", getName(), Character.valueOf(m61858t()));
    }

    /* JADX INFO: renamed from: v */
    public boolean m61860v() {
        return this.f69363j == PaddingReadBehaviour.PADDING_REQUIRED;
    }

    /* JADX INFO: renamed from: w */
    protected String m61861w() {
        return String.format("Unexpected end of base64-encoded String: base64 variant '%s' expects no padding at the end while decoding. This Base64Variant might have been incorrectly configured", getName());
    }

    /* JADX INFO: renamed from: x */
    public boolean m61862x() {
        return this.f69362i;
    }

    /* JADX INFO: renamed from: y */
    public boolean m61863y(char c3) {
        return c3 == this.f69360g;
    }

    /* JADX INFO: renamed from: z */
    public boolean m61864z(int i3) {
        return i3 == this.f69360g;
    }
}
