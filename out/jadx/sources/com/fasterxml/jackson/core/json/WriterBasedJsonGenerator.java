package com.fasterxml.jackson.core.json;

import com.applovin.exoplayer2.common.base.Ascii;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonStreamContext;
import com.fasterxml.jackson.core.ObjectCodec;
import com.fasterxml.jackson.core.PrettyPrinter;
import com.fasterxml.jackson.core.SerializableString;
import com.fasterxml.jackson.core.p195io.CharTypes;
import com.fasterxml.jackson.core.p195io.CharacterEscapes;
import com.fasterxml.jackson.core.p195io.IOContext;
import com.fasterxml.jackson.core.p195io.NumberOutput;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes14.dex */
public class WriterBasedJsonGenerator extends JsonGeneratorImpl {

    /* JADX INFO: renamed from: D */
    protected static final char[] f69817D = CharTypes.m62225d();

    /* JADX INFO: renamed from: A */
    protected char[] f69818A;

    /* JADX INFO: renamed from: B */
    protected SerializableString f69819B;

    /* JADX INFO: renamed from: C */
    protected char[] f69820C;

    /* JADX INFO: renamed from: u */
    protected final Writer f69821u;

    /* JADX INFO: renamed from: v */
    protected char f69822v;

    /* JADX INFO: renamed from: w */
    protected char[] f69823w;

    /* JADX INFO: renamed from: x */
    protected int f69824x;

    /* JADX INFO: renamed from: y */
    protected int f69825y;

    /* JADX INFO: renamed from: z */
    protected int f69826z;

    public WriterBasedJsonGenerator(IOContext iOContext, int i3, ObjectCodec objectCodec, Writer writer, char c3) {
        super(iOContext, i3, objectCodec);
        this.f69821u = writer;
        char[] cArrM62258e = iOContext.m62258e();
        this.f69823w = cArrM62258e;
        this.f69826z = cArrM62258e.length;
        this.f69822v = c3;
        if (c3 != '\"') {
            this.f69705n = CharTypes.m62227f(c3);
        }
    }

    /* JADX INFO: renamed from: C2 */
    private void m62600C2(int i3) throws IOException {
        if (this.f69825y + 13 >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i4 = this.f69825y;
        int i5 = i4 + 1;
        this.f69825y = i5;
        cArr[i4] = this.f69822v;
        int iM62319r = NumberOutput.m62319r(i3, cArr, i5);
        char[] cArr2 = this.f69823w;
        this.f69825y = iM62319r + 1;
        cArr2[iM62319r] = this.f69822v;
    }

    /* JADX INFO: renamed from: D2 */
    private void m62601D2(long j3) throws IOException {
        if (this.f69825y + 23 >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        int i4 = i3 + 1;
        this.f69825y = i4;
        cArr[i3] = this.f69822v;
        int iM62321t = NumberOutput.m62321t(j3, cArr, i4);
        char[] cArr2 = this.f69823w;
        this.f69825y = iM62321t + 1;
        cArr2[iM62321t] = this.f69822v;
    }

    /* JADX INFO: renamed from: E2 */
    private void m62602E2(String str) throws IOException {
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = this.f69822v;
        mo61949k1(str);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr2[i4] = this.f69822v;
    }

    /* JADX INFO: renamed from: F2 */
    private void m62603F2(short s2) throws IOException {
        if (this.f69825y + 8 >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        int i4 = i3 + 1;
        this.f69825y = i4;
        cArr[i3] = this.f69822v;
        int iM62319r = NumberOutput.m62319r(s2, cArr, i4);
        char[] cArr2 = this.f69823w;
        this.f69825y = iM62319r + 1;
        cArr2[iM62319r] = this.f69822v;
    }

    /* JADX INFO: renamed from: G2 */
    private void m62604G2(int i3) throws IOException {
        char[] cArr;
        char c3;
        int[] iArr = this.f69705n;
        int length = iArr.length;
        int i4 = 0;
        int iM62618o2 = 0;
        while (i4 < i3) {
            do {
                cArr = this.f69823w;
                c3 = cArr[i4];
                if (c3 < length && iArr[c3] != 0) {
                    break;
                } else {
                    i4++;
                }
            } while (i4 < i3);
            int i5 = i4 - iM62618o2;
            if (i5 > 0) {
                this.f69821u.write(cArr, iM62618o2, i5);
                if (i4 >= i3) {
                    return;
                }
            }
            i4++;
            iM62618o2 = m62618o2(this.f69823w, i4, i3, c3, iArr[c3]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001d A[PHI: r4
      0x001d: PHI (r4v5 int) = (r4v2 int), (r4v6 int) binds: [B:9:0x0019, B:7:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: H2 */
    private void m62605H2(int i3, int i4) throws IOException {
        char[] cArr;
        char c3;
        int[] iArr = this.f69705n;
        int iMin = Math.min(iArr.length, i4 + 1);
        int i5 = 0;
        int iM62618o2 = 0;
        int i6 = 0;
        while (i5 < i3) {
            do {
                cArr = this.f69823w;
                c3 = cArr[i5];
                if (c3 < iMin) {
                    i6 = iArr[c3];
                    if (i6 != 0) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    if (c3 > i4) {
                        i6 = -1;
                        break;
                    }
                    i5++;
                }
            } while (i5 < i3);
            int i7 = i5 - iM62618o2;
            if (i7 > 0) {
                this.f69821u.write(cArr, iM62618o2, i7);
                if (i5 >= i3) {
                    return;
                }
            }
            i5++;
            iM62618o2 = m62618o2(this.f69823w, i5, i3, c3, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0031 A[PHI: r6
      0x0031: PHI (r6v6 int) = (r6v2 int), (r6v7 int) binds: [B:15:0x002d, B:10:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: I2 */
    private void m62606I2(int i3) throws IOException {
        char c3;
        int[] iArr = this.f69705n;
        int i4 = this.f69706o;
        if (i4 < 1) {
            i4 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        }
        int iMin = Math.min(iArr.length, i4 + 1);
        CharacterEscapes characterEscapes = this.f69707p;
        int i5 = 0;
        int iM62618o2 = 0;
        int i6 = 0;
        while (i5 < i3) {
            do {
                c3 = this.f69823w[i5];
                if (c3 < iMin) {
                    i6 = iArr[c3];
                    if (i6 != 0) {
                        break;
                    } else {
                        i5++;
                    }
                } else {
                    if (c3 > i4) {
                        i6 = -1;
                        break;
                    }
                    SerializableString serializableStringMo62075b = characterEscapes.mo62075b(c3);
                    this.f69819B = serializableStringMo62075b;
                    if (serializableStringMo62075b != null) {
                        i6 = -2;
                        break;
                    }
                    i5++;
                }
            } while (i5 < i3);
            int i7 = i5 - iM62618o2;
            if (i7 > 0) {
                this.f69821u.write(this.f69823w, iM62618o2, i7);
                if (i5 >= i3) {
                    return;
                }
            }
            i5++;
            iM62618o2 = m62618o2(this.f69823w, i5, i3, c3, i6);
        }
    }

    /* JADX INFO: renamed from: J2 */
    private void m62607J2(String str) throws IOException {
        int length = str.length();
        int i3 = this.f69826z;
        if (length > i3) {
            m62622y2(str);
            return;
        }
        if (this.f69825y + length > i3) {
            m62626n2();
        }
        str.getChars(0, length, this.f69823w, this.f69825y);
        if (this.f69707p != null) {
            m62613P2(length);
            return;
        }
        int i4 = this.f69706o;
        if (i4 != 0) {
            m62611N2(length, i4);
        } else {
            m62609L2(length);
        }
    }

    /* JADX INFO: renamed from: K2 */
    private void m62608K2(char[] cArr, int i3, int i4) throws IOException {
        if (this.f69707p != null) {
            m62614Q2(cArr, i3, i4);
            return;
        }
        int i5 = this.f69706o;
        if (i5 != 0) {
            m62612O2(cArr, i3, i4, i5);
            return;
        }
        int i6 = i4 + i3;
        int[] iArr = this.f69705n;
        int length = iArr.length;
        while (i3 < i6) {
            int i7 = i3;
            do {
                char c3 = cArr[i7];
                if (c3 < length && iArr[c3] != 0) {
                    break;
                } else {
                    i7++;
                }
            } while (i7 < i6);
            int i8 = i7 - i3;
            if (i8 < 32) {
                if (this.f69825y + i8 > this.f69826z) {
                    m62626n2();
                }
                if (i8 > 0) {
                    System.arraycopy(cArr, i3, this.f69823w, this.f69825y, i8);
                    this.f69825y += i8;
                }
            } else {
                m62626n2();
                this.f69821u.write(cArr, i3, i8);
            }
            if (i7 >= i6) {
                return;
            }
            i3 = i7 + 1;
            char c4 = cArr[i7];
            m62617m2(c4, iArr[c4]);
        }
    }

    /* JADX INFO: renamed from: L2 */
    private void m62609L2(int i3) throws IOException {
        int i4;
        int i5 = this.f69825y + i3;
        int[] iArr = this.f69705n;
        int length = iArr.length;
        while (this.f69825y < i5) {
            do {
                char[] cArr = this.f69823w;
                int i6 = this.f69825y;
                char c3 = cArr[i6];
                if (c3 >= length || iArr[c3] == 0) {
                    i4 = i6 + 1;
                    this.f69825y = i4;
                } else {
                    int i7 = this.f69824x;
                    int i8 = i6 - i7;
                    if (i8 > 0) {
                        this.f69821u.write(cArr, i7, i8);
                    }
                    char[] cArr2 = this.f69823w;
                    int i9 = this.f69825y;
                    this.f69825y = i9 + 1;
                    char c4 = cArr2[i9];
                    m62619p2(c4, iArr[c4]);
                }
            } while (i4 < i5);
            return;
        }
    }

    /* JADX INFO: renamed from: M2 */
    private void m62610M2(SerializableString serializableString) throws IOException {
        char[] cArrMo62089a = serializableString.mo62089a();
        int length = cArrMo62089a.length;
        if (length < 32) {
            if (length > this.f69826z - this.f69825y) {
                m62626n2();
            }
            System.arraycopy(cArrMo62089a, 0, this.f69823w, this.f69825y, length);
            this.f69825y += length;
        } else {
            m62626n2();
            this.f69821u.write(cArrMo62089a, 0, length);
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = this.f69822v;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    /* JADX WARN: Code duplicated, block: B:22:0x002a A[SYNTHETIC] */
    /* JADX INFO: renamed from: N2 */
    private void m62611N2(int i3, int i4) throws IOException {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9 = this.f69825y + i3;
        int[] iArr = this.f69705n;
        int iMin = Math.min(iArr.length, i4 + 1);
        while (this.f69825y < i9) {
            do {
                char[] cArr = this.f69823w;
                int i10 = this.f69825y;
                char c3 = cArr[i10];
                if (c3 < iMin) {
                    i5 = iArr[c3];
                    if (i5 != 0) {
                        i6 = this.f69824x;
                        i7 = i10 - i6;
                        if (i7 > 0) {
                            this.f69821u.write(cArr, i6, i7);
                        }
                        this.f69825y++;
                        m62619p2(c3, i5);
                    }
                    i8 = i10 + 1;
                    this.f69825y = i8;
                } else {
                    if (c3 > i4) {
                        i5 = -1;
                        i6 = this.f69824x;
                        i7 = i10 - i6;
                        if (i7 > 0) {
                            this.f69821u.write(cArr, i6, i7);
                        }
                        this.f69825y++;
                        m62619p2(c3, i5);
                    }
                    i8 = i10 + 1;
                    this.f69825y = i8;
                }
            } while (i8 < i9);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001b A[PHI: r2
      0x001b: PHI (r2v6 int) = (r2v3 int), (r2v7 int) binds: [B:10:0x0017, B:8:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: O2 */
    private void m62612O2(char[] cArr, int i3, int i4, int i5) throws IOException {
        char c3;
        int i6 = i4 + i3;
        int[] iArr = this.f69705n;
        int iMin = Math.min(iArr.length, i5 + 1);
        int i7 = 0;
        while (i3 < i6) {
            int i8 = i3;
            do {
                c3 = cArr[i8];
                if (c3 < iMin) {
                    i7 = iArr[c3];
                    if (i7 != 0) {
                        break;
                    } else {
                        i8++;
                    }
                } else {
                    if (c3 > i5) {
                        i7 = -1;
                        break;
                    }
                    i8++;
                }
            } while (i8 < i6);
            int i9 = i8 - i3;
            if (i9 < 32) {
                if (this.f69825y + i9 > this.f69826z) {
                    m62626n2();
                }
                if (i9 > 0) {
                    System.arraycopy(cArr, i3, this.f69823w, this.f69825y, i9);
                    this.f69825y += i9;
                }
            } else {
                m62626n2();
                this.f69821u.write(cArr, i3, i9);
            }
            if (i8 >= i6) {
                return;
            }
            i3 = i8 + 1;
            m62617m2(c3, i7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0042 A[SYNTHETIC] */
    /* JADX INFO: renamed from: P2 */
    private void m62613P2(int i3) throws IOException {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8 = this.f69825y + i3;
        int[] iArr = this.f69705n;
        int i9 = this.f69706o;
        if (i9 < 1) {
            i9 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        }
        int iMin = Math.min(iArr.length, i9 + 1);
        CharacterEscapes characterEscapes = this.f69707p;
        while (this.f69825y < i8) {
            do {
                char c3 = this.f69823w[this.f69825y];
                if (c3 < iMin) {
                    i4 = iArr[c3];
                    if (i4 != 0) {
                        int i10 = this.f69825y;
                        i5 = this.f69824x;
                        i6 = i10 - i5;
                        if (i6 > 0) {
                            this.f69821u.write(this.f69823w, i5, i6);
                        }
                        this.f69825y++;
                        m62619p2(c3, i4);
                    }
                    i7 = this.f69825y + 1;
                    this.f69825y = i7;
                } else {
                    if (c3 > i9) {
                        i4 = -1;
                    } else {
                        SerializableString serializableStringMo62075b = characterEscapes.mo62075b(c3);
                        this.f69819B = serializableStringMo62075b;
                        if (serializableStringMo62075b != null) {
                            i4 = -2;
                        }
                        i7 = this.f69825y + 1;
                        this.f69825y = i7;
                    }
                    int i11 = this.f69825y;
                    i5 = this.f69824x;
                    i6 = i11 - i5;
                    if (i6 > 0) {
                        this.f69821u.write(this.f69823w, i5, i6);
                    }
                    this.f69825y++;
                    m62619p2(c3, i4);
                }
            } while (i7 < i8);
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002f A[PHI: r4
      0x002f: PHI (r4v6 int) = (r4v2 int), (r4v7 int) binds: [B:16:0x002b, B:11:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: Q2 */
    private void m62614Q2(char[] cArr, int i3, int i4) throws IOException {
        char c3;
        int i5 = i4 + i3;
        int[] iArr = this.f69705n;
        int i6 = this.f69706o;
        if (i6 < 1) {
            i6 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        }
        int iMin = Math.min(iArr.length, i6 + 1);
        CharacterEscapes characterEscapes = this.f69707p;
        int i7 = 0;
        while (i3 < i5) {
            int i8 = i3;
            do {
                c3 = cArr[i8];
                if (c3 < iMin) {
                    i7 = iArr[c3];
                    if (i7 != 0) {
                        break;
                    } else {
                        i8++;
                    }
                } else {
                    if (c3 > i6) {
                        i7 = -1;
                        break;
                    }
                    SerializableString serializableStringMo62075b = characterEscapes.mo62075b(c3);
                    this.f69819B = serializableStringMo62075b;
                    if (serializableStringMo62075b != null) {
                        i7 = -2;
                        break;
                    }
                    i8++;
                }
            } while (i8 < i5);
            int i9 = i8 - i3;
            if (i9 < 32) {
                if (this.f69825y + i9 > this.f69826z) {
                    m62626n2();
                }
                if (i9 > 0) {
                    System.arraycopy(cArr, i3, this.f69823w, this.f69825y, i9);
                    this.f69825y += i9;
                }
            } else {
                m62626n2();
                this.f69821u.write(cArr, i3, i9);
            }
            if (i8 >= i5) {
                return;
            }
            i3 = i8 + 1;
            m62617m2(c3, i7);
        }
    }

    /* JADX INFO: renamed from: R2 */
    private void m62615R2(String str) throws IOException {
        int i3 = this.f69826z;
        int i4 = this.f69825y;
        int i5 = i3 - i4;
        str.getChars(0, i5, this.f69823w, i4);
        this.f69825y += i5;
        m62626n2();
        int length = str.length() - i5;
        while (true) {
            int i6 = this.f69826z;
            if (length <= i6) {
                str.getChars(i5, i5 + length, this.f69823w, 0);
                this.f69824x = 0;
                this.f69825y = length;
                return;
            } else {
                int i7 = i5 + i6;
                str.getChars(i5, i7, this.f69823w, 0);
                this.f69824x = 0;
                this.f69825y = i6;
                m62626n2();
                length -= i6;
                i5 = i7;
            }
        }
    }

    /* JADX INFO: renamed from: l2 */
    private char[] m62616l2() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u', 0, 0, 0, 0};
        this.f69818A = cArr;
        return cArr;
    }

    /* JADX INFO: renamed from: m2 */
    private void m62617m2(char c3, int i3) throws IOException {
        String value;
        int i4;
        if (i3 >= 0) {
            if (this.f69825y + 2 > this.f69826z) {
                m62626n2();
            }
            char[] cArr = this.f69823w;
            int i5 = this.f69825y;
            int i6 = i5 + 1;
            this.f69825y = i6;
            cArr[i5] = '\\';
            this.f69825y = i5 + 2;
            cArr[i6] = (char) i3;
            return;
        }
        if (i3 == -2) {
            SerializableString serializableString = this.f69819B;
            if (serializableString == null) {
                value = this.f69707p.mo62075b(c3).getValue();
            } else {
                value = serializableString.getValue();
                this.f69819B = null;
            }
            int length = value.length();
            if (this.f69825y + length > this.f69826z) {
                m62626n2();
                if (length > this.f69826z) {
                    this.f69821u.write(value);
                    return;
                }
            }
            value.getChars(0, length, this.f69823w, this.f69825y);
            this.f69825y += length;
            return;
        }
        if (this.f69825y + 5 >= this.f69826z) {
            m62626n2();
        }
        int i7 = this.f69825y;
        char[] cArr2 = this.f69823w;
        cArr2[i7] = '\\';
        int i8 = i7 + 2;
        cArr2[i7 + 1] = 'u';
        if (c3 > 255) {
            int i9 = c3 >> '\b';
            int i10 = i7 + 3;
            char[] cArr3 = f69817D;
            cArr2[i8] = cArr3[(i9 & 255) >> 4];
            i4 = i7 + 4;
            cArr2[i10] = cArr3[i9 & 15];
            c3 = (char) (c3 & 255);
        } else {
            int i11 = i7 + 3;
            cArr2[i8] = '0';
            i4 = i7 + 4;
            cArr2[i11] = '0';
        }
        char[] cArr4 = f69817D;
        cArr2[i4] = cArr4[c3 >> 4];
        cArr2[i4 + 1] = cArr4[c3 & 15];
        this.f69825y = i4 + 2;
    }

    /* JADX INFO: renamed from: o2 */
    private int m62618o2(char[] cArr, int i3, int i4, char c3, int i5) throws IOException {
        String value;
        int i6;
        if (i5 >= 0) {
            if (i3 > 1 && i3 < i4) {
                int i7 = i3 - 2;
                cArr[i7] = '\\';
                cArr[i3 - 1] = (char) i5;
                return i7;
            }
            char[] cArrM62616l2 = this.f69818A;
            if (cArrM62616l2 == null) {
                cArrM62616l2 = m62616l2();
            }
            cArrM62616l2[1] = (char) i5;
            this.f69821u.write(cArrM62616l2, 0, 2);
            return i3;
        }
        if (i5 == -2) {
            SerializableString serializableString = this.f69819B;
            if (serializableString == null) {
                value = this.f69707p.mo62075b(c3).getValue();
            } else {
                value = serializableString.getValue();
                this.f69819B = null;
            }
            int length = value.length();
            if (i3 < length || i3 >= i4) {
                this.f69821u.write(value);
                return i3;
            }
            int i8 = i3 - length;
            value.getChars(0, length, cArr, i8);
            return i8;
        }
        if (i3 <= 5 || i3 >= i4) {
            char[] cArrM62616l3 = this.f69818A;
            if (cArrM62616l3 == null) {
                cArrM62616l3 = m62616l2();
            }
            this.f69824x = this.f69825y;
            if (c3 <= 255) {
                char[] cArr2 = f69817D;
                cArrM62616l3[6] = cArr2[c3 >> 4];
                cArrM62616l3[7] = cArr2[c3 & 15];
                this.f69821u.write(cArrM62616l3, 2, 6);
                return i3;
            }
            int i9 = c3 >> '\b';
            char[] cArr3 = f69817D;
            cArrM62616l3[10] = cArr3[(i9 & 255) >> 4];
            cArrM62616l3[11] = cArr3[i9 & 15];
            cArrM62616l3[12] = cArr3[(c3 & 255) >> 4];
            cArrM62616l3[13] = cArr3[c3 & 15];
            this.f69821u.write(cArrM62616l3, 8, 6);
            return i3;
        }
        cArr[i3 - 6] = '\\';
        int i10 = i3 - 4;
        cArr[i3 - 5] = 'u';
        if (c3 > 255) {
            int i11 = c3 >> '\b';
            int i12 = i3 - 3;
            char[] cArr4 = f69817D;
            cArr[i10] = cArr4[(i11 & 255) >> 4];
            i6 = i3 - 2;
            cArr[i12] = cArr4[i11 & 15];
            c3 = (char) (c3 & 255);
        } else {
            int i13 = i3 - 3;
            cArr[i10] = '0';
            i6 = i3 - 2;
            cArr[i13] = '0';
        }
        char[] cArr5 = f69817D;
        cArr[i6] = cArr5[c3 >> 4];
        cArr[i6 + 1] = cArr5[c3 & 15];
        return i6 - 4;
    }

    /* JADX INFO: renamed from: p2 */
    private void m62619p2(char c3, int i3) throws IOException {
        String value;
        int i4;
        if (i3 >= 0) {
            int i5 = this.f69825y;
            if (i5 >= 2) {
                int i6 = i5 - 2;
                this.f69824x = i6;
                char[] cArr = this.f69823w;
                cArr[i6] = '\\';
                cArr[i5 - 1] = (char) i3;
                return;
            }
            char[] cArrM62616l2 = this.f69818A;
            if (cArrM62616l2 == null) {
                cArrM62616l2 = m62616l2();
            }
            this.f69824x = this.f69825y;
            cArrM62616l2[1] = (char) i3;
            this.f69821u.write(cArrM62616l2, 0, 2);
            return;
        }
        if (i3 == -2) {
            SerializableString serializableString = this.f69819B;
            if (serializableString == null) {
                value = this.f69707p.mo62075b(c3).getValue();
            } else {
                value = serializableString.getValue();
                this.f69819B = null;
            }
            int length = value.length();
            int i7 = this.f69825y;
            if (i7 < length) {
                this.f69824x = i7;
                this.f69821u.write(value);
                return;
            } else {
                int i8 = i7 - length;
                this.f69824x = i8;
                value.getChars(0, length, this.f69823w, i8);
                return;
            }
        }
        int i9 = this.f69825y;
        if (i9 < 6) {
            char[] cArrM62616l3 = this.f69818A;
            if (cArrM62616l3 == null) {
                cArrM62616l3 = m62616l2();
            }
            this.f69824x = this.f69825y;
            if (c3 <= 255) {
                char[] cArr2 = f69817D;
                cArrM62616l3[6] = cArr2[c3 >> 4];
                cArrM62616l3[7] = cArr2[c3 & 15];
                this.f69821u.write(cArrM62616l3, 2, 6);
                return;
            }
            int i10 = c3 >> '\b';
            char[] cArr3 = f69817D;
            cArrM62616l3[10] = cArr3[(i10 & 255) >> 4];
            cArrM62616l3[11] = cArr3[i10 & 15];
            cArrM62616l3[12] = cArr3[(c3 & 255) >> 4];
            cArrM62616l3[13] = cArr3[c3 & 15];
            this.f69821u.write(cArrM62616l3, 8, 6);
            return;
        }
        char[] cArr4 = this.f69823w;
        int i11 = i9 - 6;
        this.f69824x = i11;
        cArr4[i11] = '\\';
        cArr4[i9 - 5] = 'u';
        if (c3 > 255) {
            int i12 = c3 >> '\b';
            char[] cArr5 = f69817D;
            cArr4[i9 - 4] = cArr5[(i12 & 255) >> 4];
            i4 = i9 - 3;
            cArr4[i4] = cArr5[i12 & 15];
            c3 = (char) (c3 & 255);
        } else {
            cArr4[i9 - 4] = '0';
            i4 = i9 - 3;
            cArr4[i4] = '0';
        }
        char[] cArr6 = f69817D;
        cArr4[i4 + 1] = cArr6[c3 >> 4];
        cArr4[i4 + 2] = cArr6[c3 & 15];
    }

    /* JADX INFO: renamed from: q2 */
    private int m62620q2(InputStream inputStream, byte[] bArr, int i3, int i4, int i5) throws IOException {
        int i6 = 0;
        while (i3 < i4) {
            bArr[i6] = bArr[i3];
            i6++;
            i3++;
        }
        int iMin = Math.min(i5, bArr.length);
        do {
            int i7 = iMin - i6;
            if (i7 == 0) {
                break;
            }
            int i8 = inputStream.read(bArr, i6, i7);
            if (i8 < 0) {
                return i6;
            }
            i6 += i8;
        } while (i6 < 3);
        return i6;
    }

    /* JADX INFO: renamed from: x2 */
    private final void m62621x2(SerializableString serializableString) throws IOException {
        char[] cArrMo62089a = serializableString.mo62089a();
        mo61953m1(cArrMo62089a, 0, cArrMo62089a.length);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = this.f69822v;
    }

    /* JADX INFO: renamed from: y2 */
    private void m62622y2(String str) throws IOException {
        m62626n2();
        int length = str.length();
        int i3 = 0;
        while (true) {
            int i4 = this.f69826z;
            if (i3 + i4 > length) {
                i4 = length - i3;
            }
            int i5 = i3 + i4;
            str.getChars(i3, i5, this.f69823w, 0);
            if (this.f69707p != null) {
                m62606I2(i4);
            } else {
                int i6 = this.f69706o;
                if (i6 != 0) {
                    m62605H2(i4, i6);
                } else {
                    m62604G2(i4);
                }
            }
            if (i5 >= length) {
                return;
            } else {
                i3 = i5;
            }
        }
    }

    /* JADX INFO: renamed from: z2 */
    private final void m62623z2() throws IOException {
        if (this.f69825y + 4 >= this.f69826z) {
            m62626n2();
        }
        int i3 = this.f69825y;
        char[] cArr = this.f69823w;
        cArr[i3] = 'n';
        cArr[i3 + 1] = 'u';
        cArr[i3 + 2] = 'l';
        cArr[i3 + 3] = 'l';
        this.f69825y = i3 + 4;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: A1 */
    public void mo61902A1() throws IOException {
        mo62104i2("start an object");
        this.f69536j = this.f69536j.m62372o();
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62085g(this);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = '{';
    }

    /* JADX INFO: renamed from: A2 */
    protected final void m62624A2(SerializableString serializableString, boolean z2) throws IOException {
        if (z2) {
            this.f69406b.mo62087j(this);
        } else {
            this.f69406b.mo62081c(this);
        }
        char[] cArrMo62089a = serializableString.mo62089a();
        if (this.f69709r) {
            mo61953m1(cArrMo62089a, 0, cArrMo62089a.length);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = this.f69822v;
        mo61953m1(cArrMo62089a, 0, cArrMo62089a.length);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr2[i4] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B0 */
    public void mo61903B0(String str) throws IOException {
        int iM62379w = this.f69536j.m62379w(str);
        if (iM62379w == 4) {
            m61930a("Can not write a field name, expecting a value");
        }
        m62632w2(str, iM62379w == 1);
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B1 */
    public void mo61904B1(Object obj) throws IOException {
        mo62104i2("start an object");
        this.f69536j = this.f69536j.m62373p(obj);
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62085g(this);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = '{';
    }

    /* JADX INFO: renamed from: B2 */
    protected final void m62625B2(String str, boolean z2) throws IOException {
        if (z2) {
            this.f69406b.mo62087j(this);
        } else {
            this.f69406b.mo62081c(this);
        }
        if (this.f69709r) {
            m62607J2(str);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = this.f69822v;
        m62607J2(str);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr2[i4] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: D0 */
    public void mo61906D0() throws IOException {
        mo62104i2("write a null");
        m62623z2();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: F0 */
    public void mo61907F0(double d3) throws IOException {
        if (this.f69535i || (NumberOutput.m62316o(d3) && mo61958r(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS))) {
            mo61914K1(String.valueOf(d3));
        } else {
            mo62104i2("write a number");
            mo61949k1(String.valueOf(d3));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: G0 */
    public void mo61908G0(float f3) throws IOException {
        if (this.f69535i || (NumberOutput.m62317p(f3) && mo61958r(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS))) {
            mo61914K1(String.valueOf(f3));
        } else {
            mo62104i2("write a number");
            mo61949k1(String.valueOf(f3));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H0 */
    public void mo61909H0(int i3) throws IOException {
        mo62104i2("write a number");
        if (this.f69535i) {
            m62600C2(i3);
            return;
        }
        if (this.f69825y + 11 >= this.f69826z) {
            m62626n2();
        }
        this.f69825y = NumberOutput.m62319r(i3, this.f69823w, this.f69825y);
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H1 */
    public void mo61910H1(SerializableString serializableString) throws IOException {
        mo62104i2("write a string");
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        int i4 = i3 + 1;
        this.f69825y = i4;
        cArr[i3] = this.f69822v;
        int iMo62094f = serializableString.mo62094f(cArr, i4);
        if (iMo62094f < 0) {
            m62610M2(serializableString);
            return;
        }
        int i5 = this.f69825y + iMo62094f;
        this.f69825y = i5;
        if (i5 >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i6 = this.f69825y;
        this.f69825y = i6 + 1;
        cArr2[i6] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K0 */
    public void mo61913K0(long j3) throws IOException {
        mo62104i2("write a number");
        if (this.f69535i) {
            m62601D2(j3);
            return;
        }
        if (this.f69825y + 21 >= this.f69826z) {
            m62626n2();
        }
        this.f69825y = NumberOutput.m62321t(j3, this.f69823w, this.f69825y);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K1 */
    public void mo61914K1(String str) throws IOException {
        mo62104i2("write a string");
        if (str == null) {
            m62623z2();
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = this.f69822v;
        m62607J2(str);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr2[i4] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: L0 */
    public void mo61915L0(String str) throws IOException {
        mo62104i2("write a number");
        if (str == null) {
            m62623z2();
        } else if (this.f69535i) {
            m62602E2(str);
        } else {
            mo61949k1(str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: M0 */
    public void mo61916M0(BigDecimal bigDecimal) throws IOException {
        mo62104i2("write a number");
        if (bigDecimal == null) {
            m62623z2();
        } else if (this.f69535i) {
            m62602E2(m62101b2(bigDecimal));
        } else {
            mo61949k1(m62101b2(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: O1 */
    public void mo61917O1(char[] cArr, int i3, int i4) throws IOException {
        mo62104i2("write a string");
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i5 = this.f69825y;
        this.f69825y = i5 + 1;
        cArr2[i5] = this.f69822v;
        m62608K2(cArr, i3, i4);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr3 = this.f69823w;
        int i6 = this.f69825y;
        this.f69825y = i6 + 1;
        cArr3[i6] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: U0 */
    public void mo61921U0(BigInteger bigInteger) throws IOException {
        mo62104i2("write a number");
        if (bigInteger == null) {
            m62623z2();
        } else if (this.f69535i) {
            m62602E2(bigInteger.toString());
        } else {
            mo61949k1(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: V0 */
    public void mo61922V0(short s2) throws IOException {
        mo62104i2("write a number");
        if (this.f69535i) {
            m62603F2(s2);
            return;
        }
        if (this.f69825y + 6 >= this.f69826z) {
            m62626n2();
        }
        this.f69825y = NumberOutput.m62319r(s2, this.f69823w, this.f69825y);
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b0 */
    public int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3) throws IOException {
        mo62104i2("write a binary value");
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr[i4] = this.f69822v;
        byte[] bArrM62257d = this.f69704m.m62257d();
        try {
            if (i3 < 0) {
                i3 = m62628s2(base64Variant, inputStream, bArrM62257d);
            } else {
                int iM62629t2 = m62629t2(base64Variant, inputStream, bArrM62257d, i3);
                if (iM62629t2 > 0) {
                    m61930a("Too few bytes available: missing " + iM62629t2 + " bytes (out of " + i3 + ")");
                }
            }
            this.f69704m.m62268o(bArrM62257d);
            if (this.f69825y >= this.f69826z) {
                m62626n2();
            }
            char[] cArr2 = this.f69823w;
            int i5 = this.f69825y;
            this.f69825y = i5 + 1;
            cArr2[i5] = this.f69822v;
            return i3;
        } catch (Throwable th) {
            this.f69704m.m62268o(bArrM62257d);
            throw th;
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f69823w != null && mo61958r(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                JsonStreamContext jsonStreamContextMo61956p = mo61956p();
                if (!jsonStreamContextMo61956p.m62061f()) {
                    if (!jsonStreamContextMo61956p.m62062g()) {
                        break;
                    } else {
                        mo61968w0();
                    }
                } else {
                    mo61962s0();
                }
            }
        }
        m62626n2();
        this.f69824x = 0;
        this.f69825y = 0;
        if (this.f69821u != null) {
            if (this.f69704m.m62267n() || mo61958r(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this.f69821u.close();
            } else if (mo61958r(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this.f69821u.flush();
            }
        }
        m62627r2();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        m62626n2();
        if (this.f69821u == null || !mo61958r(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.f69821u.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i0 */
    public void mo61942i0(Base64Variant base64Variant, byte[] bArr, int i3, int i4) throws IOException {
        mo62104i2("write a binary value");
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i5 = this.f69825y;
        this.f69825y = i5 + 1;
        cArr[i5] = this.f69822v;
        m62630u2(base64Variant, bArr, i3, i4 + i3);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr2 = this.f69823w;
        int i6 = this.f69825y;
        this.f69825y = i6 + 1;
        cArr2[i6] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i1 */
    public void mo61943i1(char c3) throws IOException {
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = c3;
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    /* JADX INFO: renamed from: i2 */
    protected final void mo62104i2(String str) throws IOException {
        char c3;
        int iM62380x = this.f69536j.m62380x();
        if (this.f69406b != null) {
            m62353k2(str, iM62380x);
            return;
        }
        if (iM62380x == 1) {
            c3 = ',';
        } else {
            if (iM62380x != 2) {
                if (iM62380x != 3) {
                    if (iM62380x != 5) {
                        return;
                    }
                    m62352j2(str);
                    return;
                } else {
                    SerializableString serializableString = this.f69708q;
                    if (serializableString != null) {
                        mo61949k1(serializableString.getValue());
                        return;
                    }
                    return;
                }
            }
            c3 = ':';
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = c3;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j1 */
    public void mo61946j1(SerializableString serializableString) throws IOException {
        int iMo62092d = serializableString.mo62092d(this.f69823w, this.f69825y);
        if (iMo62092d < 0) {
            mo61949k1(serializableString.getValue());
        } else {
            this.f69825y += iMo62092d;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k1 */
    public void mo61949k1(String str) throws IOException {
        int length = str.length();
        int i3 = this.f69826z - this.f69825y;
        if (i3 == 0) {
            m62626n2();
            i3 = this.f69826z - this.f69825y;
        }
        if (i3 < length) {
            m62615R2(str);
        } else {
            str.getChars(0, length, this.f69823w, this.f69825y);
            this.f69825y += length;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l0 */
    public void mo61951l0(boolean z2) throws IOException {
        int i3;
        mo62104i2("write a boolean value");
        if (this.f69825y + 5 >= this.f69826z) {
            m62626n2();
        }
        int i4 = this.f69825y;
        char[] cArr = this.f69823w;
        if (z2) {
            cArr[i4] = 't';
            cArr[i4 + 1] = 'r';
            cArr[i4 + 2] = 'u';
            i3 = i4 + 3;
            cArr[i3] = 'e';
        } else {
            cArr[i4] = 'f';
            cArr[i4 + 1] = 'a';
            cArr[i4 + 2] = 'l';
            cArr[i4 + 3] = 's';
            i3 = i4 + 4;
            cArr[i3] = 'e';
        }
        this.f69825y = i3 + 1;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m1 */
    public void mo61953m1(char[] cArr, int i3, int i4) throws IOException {
        if (i4 >= 32) {
            m62626n2();
            this.f69821u.write(cArr, i3, i4);
        } else {
            if (i4 > this.f69826z - this.f69825y) {
                m62626n2();
            }
            System.arraycopy(cArr, i3, this.f69823w, this.f69825y, i4);
            this.f69825y += i4;
        }
    }

    /* JADX INFO: renamed from: n2 */
    protected void m62626n2() throws IOException {
        int i3 = this.f69825y;
        int i4 = this.f69824x;
        int i5 = i3 - i4;
        if (i5 > 0) {
            this.f69824x = 0;
            this.f69825y = 0;
            this.f69821u.write(this.f69823w, i4, i5);
        }
    }

    /* JADX INFO: renamed from: r2 */
    protected void m62627r2() {
        char[] cArr = this.f69823w;
        if (cArr != null) {
            this.f69823w = null;
            this.f69704m.m62269p(cArr);
        }
        char[] cArr2 = this.f69820C;
        if (cArr2 != null) {
            this.f69820C = null;
            this.f69704m.m62270q(cArr2);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s0 */
    public void mo61962s0() throws IOException {
        if (!this.f69536j.m62061f()) {
            m61930a("Current context not Array but " + this.f69536j.m62065j());
        }
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62082d(this, this.f69536j.m62059d());
        } else {
            if (this.f69825y >= this.f69826z) {
                m62626n2();
            }
            char[] cArr = this.f69823w;
            int i3 = this.f69825y;
            this.f69825y = i3 + 1;
            cArr[i3] = ']';
        }
        this.f69536j = this.f69536j.m62369l();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s1 */
    public void mo61963s1() throws IOException {
        mo62104i2("start an array");
        this.f69536j = this.f69536j.m62370m();
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62084f(this);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = '[';
    }

    /* JADX INFO: renamed from: s2 */
    protected final int m62628s2(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException {
        int i3 = this.f69826z - 6;
        int i4 = 2;
        int i5 = -3;
        int iM61857s = base64Variant.m61857s() >> 2;
        int i6 = 0;
        int iM62620q2 = 0;
        int i7 = 0;
        while (true) {
            if (i6 > i5) {
                iM62620q2 = m62620q2(inputStream, bArr, i6, iM62620q2, bArr.length);
                if (iM62620q2 < 3) {
                    break;
                }
                i5 = iM62620q2 - 3;
                i6 = 0;
            }
            if (this.f69825y > i3) {
                m62626n2();
            }
            int i8 = i6 + 2;
            int i9 = ((bArr[i6 + 1] & 255) | (bArr[i6] << 8)) << 8;
            i6 += 3;
            i7 += 3;
            int iM61852n = base64Variant.m61852n(i9 | (bArr[i8] & 255), this.f69823w, this.f69825y);
            this.f69825y = iM61852n;
            iM61857s--;
            if (iM61857s <= 0) {
                char[] cArr = this.f69823w;
                int i10 = iM61852n + 1;
                this.f69825y = i10;
                cArr[iM61852n] = '\\';
                this.f69825y = iM61852n + 2;
                cArr[i10] = 'n';
                iM61857s = base64Variant.m61857s() >> 2;
            }
        }
        if (iM62620q2 <= 0) {
            return i7;
        }
        if (this.f69825y > i3) {
            m62626n2();
        }
        int i11 = bArr[0] << Ascii.DLE;
        if (1 < iM62620q2) {
            i11 |= (bArr[1] & 255) << 8;
        } else {
            i4 = 1;
        }
        int i12 = i7 + i4;
        this.f69825y = base64Variant.m61855q(i11, i4, this.f69823w, this.f69825y);
        return i12;
    }

    /* JADX INFO: renamed from: t2 */
    protected final int m62629t2(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i3) throws IOException {
        int iM62620q2;
        int i4 = this.f69826z - 6;
        int i5 = 2;
        int i6 = -3;
        int i7 = i3;
        int iM61857s = base64Variant.m61857s() >> 2;
        int i8 = 0;
        int iM62620q3 = 0;
        while (i7 > 2) {
            if (i8 > i6) {
                iM62620q3 = m62620q2(inputStream, bArr, i8, iM62620q3, i7);
                if (iM62620q3 < 3) {
                    i8 = 0;
                    break;
                }
                i6 = iM62620q3 - 3;
                i8 = 0;
            }
            if (this.f69825y > i4) {
                m62626n2();
            }
            int i9 = i8 + 2;
            int i10 = ((bArr[i8 + 1] & 255) | (bArr[i8] << 8)) << 8;
            i8 += 3;
            i7 -= 3;
            int iM61852n = base64Variant.m61852n(i10 | (bArr[i9] & 255), this.f69823w, this.f69825y);
            this.f69825y = iM61852n;
            iM61857s--;
            if (iM61857s <= 0) {
                char[] cArr = this.f69823w;
                int i11 = iM61852n + 1;
                this.f69825y = i11;
                cArr[iM61852n] = '\\';
                this.f69825y = iM61852n + 2;
                cArr[i11] = 'n';
                iM61857s = base64Variant.m61857s() >> 2;
            }
        }
        if (i7 <= 0 || (iM62620q2 = m62620q2(inputStream, bArr, i8, iM62620q3, i7)) <= 0) {
            return i7;
        }
        if (this.f69825y > i4) {
            m62626n2();
        }
        int i12 = bArr[0] << Ascii.DLE;
        if (1 < iM62620q2) {
            i12 |= (bArr[1] & 255) << 8;
        } else {
            i5 = 1;
        }
        this.f69825y = base64Variant.m61855q(i12, i5, this.f69823w, this.f69825y);
        return i7 - i5;
    }

    /* JADX INFO: renamed from: u2 */
    protected final void m62630u2(Base64Variant base64Variant, byte[] bArr, int i3, int i4) throws IOException {
        int iM61852n;
        int i5 = i4 - 3;
        int i6 = this.f69826z - 6;
        int iM61857s = base64Variant.m61857s();
        loop0: while (true) {
            int i7 = iM61857s >> 2;
            do {
                if (i3 > i5) {
                    break loop0;
                }
                if (this.f69825y > i6) {
                    m62626n2();
                }
                int i8 = i3 + 2;
                int i9 = ((bArr[i3 + 1] & 255) | (bArr[i3] << 8)) << 8;
                i3 += 3;
                iM61852n = base64Variant.m61852n(i9 | (bArr[i8] & 255), this.f69823w, this.f69825y);
                this.f69825y = iM61852n;
                i7--;
            } while (i7 > 0);
            char[] cArr = this.f69823w;
            int i10 = iM61852n + 1;
            this.f69825y = i10;
            cArr[iM61852n] = '\\';
            this.f69825y = iM61852n + 2;
            cArr[i10] = 'n';
            iM61857s = base64Variant.m61857s();
        }
        int i11 = i4 - i3;
        if (i11 > 0) {
            if (this.f69825y > i6) {
                m62626n2();
            }
            int i12 = i3 + 1;
            int i13 = bArr[i3] << Ascii.DLE;
            if (i11 == 2) {
                i13 |= (bArr[i12] & 255) << 8;
            }
            this.f69825y = base64Variant.m61855q(i13, i11, this.f69823w, this.f69825y);
        }
    }

    /* JADX INFO: renamed from: v2 */
    protected final void m62631v2(SerializableString serializableString, boolean z2) throws IOException {
        if (this.f69406b != null) {
            m62624A2(serializableString, z2);
            return;
        }
        if (this.f69825y + 1 >= this.f69826z) {
            m62626n2();
        }
        if (z2) {
            char[] cArr = this.f69823w;
            int i3 = this.f69825y;
            this.f69825y = i3 + 1;
            cArr[i3] = ',';
        }
        if (this.f69709r) {
            char[] cArrMo62089a = serializableString.mo62089a();
            mo61953m1(cArrMo62089a, 0, cArrMo62089a.length);
            return;
        }
        char[] cArr2 = this.f69823w;
        int i4 = this.f69825y;
        int i5 = i4 + 1;
        this.f69825y = i5;
        cArr2[i4] = this.f69822v;
        int iMo62094f = serializableString.mo62094f(cArr2, i5);
        if (iMo62094f < 0) {
            m62621x2(serializableString);
            return;
        }
        int i6 = this.f69825y + iMo62094f;
        this.f69825y = i6;
        if (i6 >= this.f69826z) {
            m62626n2();
        }
        char[] cArr3 = this.f69823w;
        int i7 = this.f69825y;
        this.f69825y = i7 + 1;
        cArr3[i7] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w0 */
    public void mo61968w0() throws IOException {
        if (!this.f69536j.m62062g()) {
            m61930a("Current context not Object but " + this.f69536j.m62065j());
        }
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62088m(this, this.f69536j.m62059d());
        } else {
            if (this.f69825y >= this.f69826z) {
                m62626n2();
            }
            char[] cArr = this.f69823w;
            int i3 = this.f69825y;
            this.f69825y = i3 + 1;
            cArr[i3] = '}';
        }
        this.f69536j = this.f69536j.m62369l();
    }

    /* JADX INFO: renamed from: w2 */
    protected final void m62632w2(String str, boolean z2) throws IOException {
        if (this.f69406b != null) {
            m62625B2(str, z2);
            return;
        }
        if (this.f69825y + 1 >= this.f69826z) {
            m62626n2();
        }
        if (z2) {
            char[] cArr = this.f69823w;
            int i3 = this.f69825y;
            this.f69825y = i3 + 1;
            cArr[i3] = ',';
        }
        if (this.f69709r) {
            m62607J2(str);
            return;
        }
        char[] cArr2 = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr2[i4] = this.f69822v;
        m62607J2(str);
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr3 = this.f69823w;
        int i5 = this.f69825y;
        this.f69825y = i5 + 1;
        cArr3[i5] = this.f69822v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: x1 */
    public void mo61971x1(Object obj) throws IOException {
        mo62104i2("start an array");
        this.f69536j = this.f69536j.m62371n(obj);
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62084f(this);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i3 = this.f69825y;
        this.f69825y = i3 + 1;
        cArr[i3] = '[';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: y1 */
    public void mo61973y1(Object obj, int i3) throws IOException {
        mo62104i2("start an array");
        this.f69536j = this.f69536j.m62371n(obj);
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62084f(this);
            return;
        }
        if (this.f69825y >= this.f69826z) {
            m62626n2();
        }
        char[] cArr = this.f69823w;
        int i4 = this.f69825y;
        this.f69825y = i4 + 1;
        cArr[i4] = '[';
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: z0 */
    public void mo61974z0(SerializableString serializableString) throws IOException {
        int iM62379w = this.f69536j.m62379w(serializableString.getValue());
        if (iM62379w == 4) {
            m61930a("Can not write a field name, expecting a value");
        }
        m62631v2(serializableString, iM62379w == 1);
    }
}
