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
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes13.dex */
public class UTF8JsonGenerator extends JsonGeneratorImpl {

    /* JADX INFO: renamed from: D */
    private static final byte[] f69783D = CharTypes.m62224c();

    /* JADX INFO: renamed from: E */
    private static final byte[] f69784E = {110, 117, 108, 108};

    /* JADX INFO: renamed from: F */
    private static final byte[] f69785F = {116, 114, 117, 101};

    /* JADX INFO: renamed from: G */
    private static final byte[] f69786G = {102, 97, 108, 115, 101};

    /* JADX INFO: renamed from: A */
    protected char[] f69787A;

    /* JADX INFO: renamed from: B */
    protected final int f69788B;

    /* JADX INFO: renamed from: C */
    protected boolean f69789C;

    /* JADX INFO: renamed from: u */
    protected final OutputStream f69790u;

    /* JADX INFO: renamed from: v */
    protected byte f69791v;

    /* JADX INFO: renamed from: w */
    protected byte[] f69792w;

    /* JADX INFO: renamed from: x */
    protected int f69793x;

    /* JADX INFO: renamed from: y */
    protected final int f69794y;

    /* JADX INFO: renamed from: z */
    protected final int f69795z;

    public UTF8JsonGenerator(IOContext iOContext, int i3, ObjectCodec objectCodec, OutputStream outputStream, char c3) {
        super(iOContext, i3, objectCodec);
        this.f69790u = outputStream;
        this.f69791v = (byte) c3;
        if (c3 != '\"') {
            this.f69705n = CharTypes.m62227f(c3);
        }
        this.f69789C = true;
        byte[] bArrM62263j = iOContext.m62263j();
        this.f69792w = bArrM62263j;
        int length = bArrM62263j.length;
        this.f69794y = length;
        this.f69795z = length >> 3;
        char[] cArrM62258e = iOContext.m62258e();
        this.f69787A = cArrM62258e;
        this.f69788B = cArrM62258e.length;
        if (mo61958r(JsonGenerator.Feature.ESCAPE_NON_ASCII)) {
            mo61970x(127);
        }
    }

    /* JADX INFO: renamed from: A2 */
    private final void m62490A2() throws IOException {
        if (this.f69793x + 4 >= this.f69794y) {
            m62519l2();
        }
        System.arraycopy(f69784E, 0, this.f69792w, this.f69793x, 4);
        this.f69793x += 4;
    }

    /* JADX INFO: renamed from: D2 */
    private final void m62491D2(int i3) throws IOException {
        if (this.f69793x + 13 >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i4 = this.f69793x;
        int i5 = i4 + 1;
        this.f69793x = i5;
        bArr[i4] = this.f69791v;
        int iM62318q = NumberOutput.m62318q(i3, bArr, i5);
        byte[] bArr2 = this.f69792w;
        this.f69793x = iM62318q + 1;
        bArr2[iM62318q] = this.f69791v;
    }

    /* JADX INFO: renamed from: E2 */
    private final void m62492E2(long j3) throws IOException {
        if (this.f69793x + 23 >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        int i4 = i3 + 1;
        this.f69793x = i4;
        bArr[i3] = this.f69791v;
        int iM62320s = NumberOutput.m62320s(j3, bArr, i4);
        byte[] bArr2 = this.f69792w;
        this.f69793x = iM62320s + 1;
        bArr2[iM62320s] = this.f69791v;
    }

    /* JADX INFO: renamed from: F2 */
    private final void m62493F2(String str) throws IOException {
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = this.f69791v;
        mo61949k1(str);
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i4 = this.f69793x;
        this.f69793x = i4 + 1;
        bArr2[i4] = this.f69791v;
    }

    /* JADX INFO: renamed from: G2 */
    private final void m62494G2(short s2) throws IOException {
        if (this.f69793x + 8 >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        int i4 = i3 + 1;
        this.f69793x = i4;
        bArr[i3] = this.f69791v;
        int iM62318q = NumberOutput.m62318q(s2, bArr, i4);
        byte[] bArr2 = this.f69792w;
        this.f69793x = iM62318q + 1;
        bArr2[iM62318q] = this.f69791v;
    }

    /* JADX INFO: renamed from: H2 */
    private void m62495H2(char[] cArr, int i3, int i4) throws IOException {
        while (i3 < i4) {
            do {
                char c3 = cArr[i3];
                if (c3 > 127) {
                    i3++;
                    if (c3 < 2048) {
                        byte[] bArr = this.f69792w;
                        int i5 = this.f69793x;
                        int i6 = i5 + 1;
                        this.f69793x = i6;
                        bArr[i5] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
                        this.f69793x = i5 + 2;
                        bArr[i6] = (byte) ((c3 & '?') | 128);
                    } else {
                        i3 = m62509o2(c3, cArr, i3, i4);
                    }
                } else {
                    byte[] bArr2 = this.f69792w;
                    int i7 = this.f69793x;
                    this.f69793x = i7 + 1;
                    bArr2[i7] = (byte) c3;
                    i3++;
                }
            } while (i3 < i4);
            return;
        }
    }

    /* JADX INFO: renamed from: I2 */
    private final void m62496I2(char[] cArr, int i3, int i4) throws IOException {
        int i5 = this.f69794y;
        byte[] bArr = this.f69792w;
        int i6 = i4 + i3;
        while (i3 < i6) {
            do {
                char c3 = cArr[i3];
                if (c3 >= 128) {
                    if (this.f69793x + 3 >= this.f69794y) {
                        m62519l2();
                    }
                    int i7 = i3 + 1;
                    char c4 = cArr[i3];
                    if (c4 < 2048) {
                        int i8 = this.f69793x;
                        int i9 = i8 + 1;
                        this.f69793x = i9;
                        bArr[i8] = (byte) ((c4 >> 6) | PsExtractor.AUDIO_STREAM);
                        this.f69793x = i8 + 2;
                        bArr[i9] = (byte) ((c4 & '?') | 128);
                        i3 = i7;
                    } else {
                        i3 = m62509o2(c4, cArr, i7, i6);
                    }
                } else {
                    if (this.f69793x >= i5) {
                        m62519l2();
                    }
                    int i10 = this.f69793x;
                    this.f69793x = i10 + 1;
                    bArr[i10] = (byte) c3;
                    i3++;
                }
            } while (i3 < i6);
            return;
        }
    }

    /* JADX INFO: renamed from: J2 */
    private final void m62497J2(String str, int i3, int i4) throws IOException {
        int i5 = i4 + i3;
        int i6 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        while (i3 < i5) {
            char cCharAt = str.charAt(i3);
            if (cCharAt > 127 || iArr[cCharAt] != 0) {
                break;
            }
            bArr[i6] = (byte) cCharAt;
            i3++;
            i6++;
        }
        this.f69793x = i6;
        if (i3 < i5) {
            if (this.f69707p != null) {
                m62513x2(str, i3, i5);
            } else if (this.f69706o == 0) {
                m62499L2(str, i3, i5);
            } else {
                m62501N2(str, i3, i5);
            }
        }
    }

    /* JADX INFO: renamed from: K2 */
    private final void m62498K2(char[] cArr, int i3, int i4) throws IOException {
        int i5 = i4 + i3;
        int i6 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        while (i3 < i5) {
            char c3 = cArr[i3];
            if (c3 > 127 || iArr[c3] != 0) {
                break;
            }
            bArr[i6] = (byte) c3;
            i3++;
            i6++;
        }
        this.f69793x = i6;
        if (i3 < i5) {
            if (this.f69707p != null) {
                m62514y2(cArr, i3, i5);
            } else if (this.f69706o == 0) {
                m62500M2(cArr, i3, i5);
            } else {
                m62502O2(cArr, i3, i5);
            }
        }
    }

    /* JADX INFO: renamed from: L2 */
    private final void m62499L2(String str, int i3, int i4) throws IOException {
        if (this.f69793x + ((i4 - i3) * 6) > this.f69794y) {
            m62519l2();
        }
        int iM62508n2 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        while (i3 < i4) {
            i3++;
            char cCharAt = str.charAt(i3);
            if (cCharAt <= 127) {
                int i5 = iArr[cCharAt];
                if (i5 == 0) {
                    bArr[iM62508n2] = (byte) cCharAt;
                    iM62508n2++;
                } else if (i5 > 0) {
                    int i6 = iM62508n2 + 1;
                    bArr[iM62508n2] = 92;
                    iM62508n2 += 2;
                    bArr[i6] = (byte) i5;
                } else {
                    iM62508n2 = m62515z2(cCharAt, iM62508n2);
                }
            } else if (cCharAt <= 2047) {
                int i7 = iM62508n2 + 1;
                bArr[iM62508n2] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                iM62508n2 += 2;
                bArr[i7] = (byte) ((cCharAt & '?') | 128);
            } else {
                iM62508n2 = m62508n2(cCharAt, iM62508n2);
            }
        }
        this.f69793x = iM62508n2;
    }

    /* JADX INFO: renamed from: M2 */
    private final void m62500M2(char[] cArr, int i3, int i4) throws IOException {
        if (this.f69793x + ((i4 - i3) * 6) > this.f69794y) {
            m62519l2();
        }
        int iM62508n2 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        while (i3 < i4) {
            i3++;
            char c3 = cArr[i3];
            if (c3 <= 127) {
                int i5 = iArr[c3];
                if (i5 == 0) {
                    bArr[iM62508n2] = (byte) c3;
                    iM62508n2++;
                } else if (i5 > 0) {
                    int i6 = iM62508n2 + 1;
                    bArr[iM62508n2] = 92;
                    iM62508n2 += 2;
                    bArr[i6] = (byte) i5;
                } else {
                    iM62508n2 = m62515z2(c3, iM62508n2);
                }
            } else if (c3 <= 2047) {
                int i7 = iM62508n2 + 1;
                bArr[iM62508n2] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
                iM62508n2 += 2;
                bArr[i7] = (byte) ((c3 & '?') | 128);
            } else {
                iM62508n2 = m62508n2(c3, iM62508n2);
            }
        }
        this.f69793x = iM62508n2;
    }

    /* JADX INFO: renamed from: N2 */
    private final void m62501N2(String str, int i3, int i4) throws IOException {
        if (this.f69793x + ((i4 - i3) * 6) > this.f69794y) {
            m62519l2();
        }
        int iM62508n2 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        int i5 = this.f69706o;
        while (i3 < i4) {
            i3++;
            char cCharAt = str.charAt(i3);
            if (cCharAt <= 127) {
                int i6 = iArr[cCharAt];
                if (i6 == 0) {
                    bArr[iM62508n2] = (byte) cCharAt;
                    iM62508n2++;
                } else if (i6 > 0) {
                    int i7 = iM62508n2 + 1;
                    bArr[iM62508n2] = 92;
                    iM62508n2 += 2;
                    bArr[i7] = (byte) i6;
                } else {
                    iM62508n2 = m62515z2(cCharAt, iM62508n2);
                }
            } else if (cCharAt > i5) {
                iM62508n2 = m62515z2(cCharAt, iM62508n2);
            } else if (cCharAt <= 2047) {
                int i8 = iM62508n2 + 1;
                bArr[iM62508n2] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                iM62508n2 += 2;
                bArr[i8] = (byte) ((cCharAt & '?') | 128);
            } else {
                iM62508n2 = m62508n2(cCharAt, iM62508n2);
            }
        }
        this.f69793x = iM62508n2;
    }

    /* JADX INFO: renamed from: O2 */
    private final void m62502O2(char[] cArr, int i3, int i4) throws IOException {
        if (this.f69793x + ((i4 - i3) * 6) > this.f69794y) {
            m62519l2();
        }
        int iM62508n2 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        int i5 = this.f69706o;
        while (i3 < i4) {
            i3++;
            char c3 = cArr[i3];
            if (c3 <= 127) {
                int i6 = iArr[c3];
                if (i6 == 0) {
                    bArr[iM62508n2] = (byte) c3;
                    iM62508n2++;
                } else if (i6 > 0) {
                    int i7 = iM62508n2 + 1;
                    bArr[iM62508n2] = 92;
                    iM62508n2 += 2;
                    bArr[i7] = (byte) i6;
                } else {
                    iM62508n2 = m62515z2(c3, iM62508n2);
                }
            } else if (c3 > i5) {
                iM62508n2 = m62515z2(c3, iM62508n2);
            } else if (c3 <= 2047) {
                int i8 = iM62508n2 + 1;
                bArr[iM62508n2] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
                iM62508n2 += 2;
                bArr[i8] = (byte) ((c3 & '?') | 128);
            } else {
                iM62508n2 = m62508n2(c3, iM62508n2);
            }
        }
        this.f69793x = iM62508n2;
    }

    /* JADX INFO: renamed from: P2 */
    private final void m62503P2(String str, int i3, int i4) throws IOException {
        do {
            int iMin = Math.min(this.f69795z, i4);
            if (this.f69793x + iMin > this.f69794y) {
                m62519l2();
            }
            m62497J2(str, i3, iMin);
            i3 += iMin;
            i4 -= iMin;
        } while (i4 > 0);
    }

    /* JADX INFO: renamed from: Q2 */
    private final void m62504Q2(String str, boolean z2) throws IOException {
        if (z2) {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr = this.f69792w;
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = this.f69791v;
        }
        int length = str.length();
        int i4 = 0;
        while (length > 0) {
            int iMin = Math.min(this.f69795z, length);
            if (this.f69793x + iMin > this.f69794y) {
                m62519l2();
            }
            m62497J2(str, i4, iMin);
            i4 += iMin;
            length -= iMin;
        }
        if (z2) {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr2 = this.f69792w;
            int i5 = this.f69793x;
            this.f69793x = i5 + 1;
            bArr2[i5] = this.f69791v;
        }
    }

    /* JADX INFO: renamed from: R2 */
    private final void m62505R2(char[] cArr, int i3, int i4) throws IOException {
        do {
            int iMin = Math.min(this.f69795z, i4);
            if (this.f69793x + iMin > this.f69794y) {
                m62519l2();
            }
            m62498K2(cArr, i3, iMin);
            i3 += iMin;
            i4 -= iMin;
        } while (i4 > 0);
    }

    /* JADX INFO: renamed from: S2 */
    private final void m62506S2(SerializableString serializableString) throws IOException {
        int iMo62091c = serializableString.mo62091c(this.f69792w, this.f69793x);
        if (iMo62091c < 0) {
            m62511v2(serializableString.mo62090b());
        } else {
            this.f69793x += iMo62091c;
        }
    }

    /* JADX INFO: renamed from: m2 */
    private final int m62507m2(byte[] bArr, int i3, int i4, byte[] bArr2, int i5) throws IOException {
        int length = bArr2.length;
        if (i3 + length > i4) {
            this.f69793x = i3;
            m62519l2();
            i3 = this.f69793x;
            if (length > bArr.length) {
                this.f69790u.write(bArr2, 0, length);
                return i3;
            }
        }
        System.arraycopy(bArr2, 0, bArr, i3, length);
        int i6 = i3 + length;
        if ((i5 * 6) + i6 <= i4) {
            return i6;
        }
        this.f69793x = i6;
        m62519l2();
        return this.f69793x;
    }

    /* JADX INFO: renamed from: n2 */
    private final int m62508n2(int i3, int i4) {
        byte[] bArr = this.f69792w;
        if (i3 < 55296 || i3 > 57343) {
            bArr[i4] = (byte) ((i3 >> 12) | 224);
            int i5 = i4 + 2;
            bArr[i4 + 1] = (byte) (((i3 >> 6) & 63) | 128);
            int i6 = i4 + 3;
            bArr[i5] = (byte) ((i3 & 63) | 128);
            return i6;
        }
        bArr[i4] = 92;
        bArr[i4 + 1] = 117;
        byte[] bArr2 = f69783D;
        bArr[i4 + 2] = bArr2[(i3 >> 12) & 15];
        bArr[i4 + 3] = bArr2[(i3 >> 8) & 15];
        int i7 = i4 + 5;
        bArr[i4 + 4] = bArr2[(i3 >> 4) & 15];
        int i8 = i4 + 6;
        bArr[i7] = bArr2[i3 & 15];
        return i8;
    }

    /* JADX INFO: renamed from: o2 */
    private final int m62509o2(int i3, char[] cArr, int i4, int i5) throws IOException {
        if (i3 >= 55296 && i3 <= 57343) {
            if (i4 >= i5 || cArr == null) {
                m61930a(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i3)));
            } else {
                m62520p2(i3, cArr[i4]);
            }
            return i4 + 1;
        }
        byte[] bArr = this.f69792w;
        int i6 = this.f69793x;
        int i7 = 1 + i6;
        this.f69793x = i7;
        bArr[i6] = (byte) ((i3 >> 12) | 224);
        int i8 = i6 + 2;
        this.f69793x = i8;
        bArr[i7] = (byte) (((i3 >> 6) & 63) | 128);
        this.f69793x = i6 + 3;
        bArr[i8] = (byte) ((i3 & 63) | 128);
        return i4;
    }

    /* JADX INFO: renamed from: q2 */
    private final int m62510q2(InputStream inputStream, byte[] bArr, int i3, int i4, int i5) throws IOException {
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

    /* JADX INFO: renamed from: v2 */
    private final void m62511v2(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f69793x + length > this.f69794y) {
            m62519l2();
            if (length > 512) {
                this.f69790u.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f69792w, this.f69793x, length);
        this.f69793x += length;
    }

    /* JADX INFO: renamed from: w2 */
    private final int m62512w2(byte[] bArr, int i3, SerializableString serializableString, int i4) {
        byte[] bArrMo62095g = serializableString.mo62095g();
        int length = bArrMo62095g.length;
        if (length > 6) {
            return m62507m2(bArr, i3, this.f69794y, bArrMo62095g, i4);
        }
        System.arraycopy(bArrMo62095g, 0, bArr, i3, length);
        return i3 + length;
    }

    /* JADX INFO: renamed from: x2 */
    private final void m62513x2(String str, int i3, int i4) throws IOException {
        if (this.f69793x + ((i4 - i3) * 6) > this.f69794y) {
            m62519l2();
        }
        int iM62508n2 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        int i5 = this.f69706o;
        if (i5 <= 0) {
            i5 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        }
        CharacterEscapes characterEscapes = this.f69707p;
        while (i3 < i4) {
            i3++;
            char cCharAt = str.charAt(i3);
            if (cCharAt <= 127) {
                int i6 = iArr[cCharAt];
                if (i6 == 0) {
                    bArr[iM62508n2] = (byte) cCharAt;
                    iM62508n2++;
                } else if (i6 > 0) {
                    int i7 = iM62508n2 + 1;
                    bArr[iM62508n2] = 92;
                    iM62508n2 += 2;
                    bArr[i7] = (byte) i6;
                } else if (i6 == -2) {
                    SerializableString serializableStringMo62075b = characterEscapes.mo62075b(cCharAt);
                    if (serializableStringMo62075b == null) {
                        m61930a("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(cCharAt) + ", although was supposed to have one");
                    }
                    iM62508n2 = m62512w2(bArr, iM62508n2, serializableStringMo62075b, i4 - i3);
                } else {
                    iM62508n2 = m62515z2(cCharAt, iM62508n2);
                }
            } else if (cCharAt > i5) {
                iM62508n2 = m62515z2(cCharAt, iM62508n2);
            } else {
                SerializableString serializableStringMo62075b2 = characterEscapes.mo62075b(cCharAt);
                if (serializableStringMo62075b2 != null) {
                    iM62508n2 = m62512w2(bArr, iM62508n2, serializableStringMo62075b2, i4 - i3);
                } else if (cCharAt <= 2047) {
                    int i8 = iM62508n2 + 1;
                    bArr[iM62508n2] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
                    iM62508n2 += 2;
                    bArr[i8] = (byte) ((cCharAt & '?') | 128);
                } else {
                    iM62508n2 = m62508n2(cCharAt, iM62508n2);
                }
            }
        }
        this.f69793x = iM62508n2;
    }

    /* JADX INFO: renamed from: y2 */
    private final void m62514y2(char[] cArr, int i3, int i4) throws IOException {
        if (this.f69793x + ((i4 - i3) * 6) > this.f69794y) {
            m62519l2();
        }
        int iM62508n2 = this.f69793x;
        byte[] bArr = this.f69792w;
        int[] iArr = this.f69705n;
        int i5 = this.f69706o;
        if (i5 <= 0) {
            i5 = Settings.DEFAULT_INITIAL_WINDOW_SIZE;
        }
        CharacterEscapes characterEscapes = this.f69707p;
        while (i3 < i4) {
            i3++;
            char c3 = cArr[i3];
            if (c3 <= 127) {
                int i6 = iArr[c3];
                if (i6 == 0) {
                    bArr[iM62508n2] = (byte) c3;
                    iM62508n2++;
                } else if (i6 > 0) {
                    int i7 = iM62508n2 + 1;
                    bArr[iM62508n2] = 92;
                    iM62508n2 += 2;
                    bArr[i7] = (byte) i6;
                } else if (i6 == -2) {
                    SerializableString serializableStringMo62075b = characterEscapes.mo62075b(c3);
                    if (serializableStringMo62075b == null) {
                        m61930a("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(c3) + ", although was supposed to have one");
                    }
                    iM62508n2 = m62512w2(bArr, iM62508n2, serializableStringMo62075b, i4 - i3);
                } else {
                    iM62508n2 = m62515z2(c3, iM62508n2);
                }
            } else if (c3 > i5) {
                iM62508n2 = m62515z2(c3, iM62508n2);
            } else {
                SerializableString serializableStringMo62075b2 = characterEscapes.mo62075b(c3);
                if (serializableStringMo62075b2 != null) {
                    iM62508n2 = m62512w2(bArr, iM62508n2, serializableStringMo62075b2, i4 - i3);
                } else if (c3 <= 2047) {
                    int i8 = iM62508n2 + 1;
                    bArr[iM62508n2] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
                    iM62508n2 += 2;
                    bArr[i8] = (byte) ((c3 & '?') | 128);
                } else {
                    iM62508n2 = m62508n2(c3, iM62508n2);
                }
            }
        }
        this.f69793x = iM62508n2;
    }

    /* JADX INFO: renamed from: z2 */
    private int m62515z2(int i3, int i4) {
        int i5;
        byte[] bArr = this.f69792w;
        bArr[i4] = 92;
        int i6 = i4 + 2;
        bArr[i4 + 1] = 117;
        if (i3 > 255) {
            int i7 = i3 >> 8;
            int i8 = i4 + 3;
            byte[] bArr2 = f69783D;
            bArr[i6] = bArr2[(i7 & 255) >> 4];
            i5 = i4 + 4;
            bArr[i8] = bArr2[i7 & 15];
            i3 &= 255;
        } else {
            int i9 = i4 + 3;
            bArr[i6] = 48;
            i5 = i4 + 4;
            bArr[i9] = 48;
        }
        int i10 = i5 + 1;
        byte[] bArr3 = f69783D;
        bArr[i5] = bArr3[i3 >> 4];
        int i11 = i5 + 2;
        bArr[i10] = bArr3[i3 & 15];
        return i11;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: A1 */
    public final void mo61902A1() throws IOException {
        mo62104i2("start an object");
        this.f69536j = this.f69536j.m62372o();
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62085g(this);
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = 123;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: B0 */
    public void mo61903B0(String str) throws IOException {
        if (this.f69406b != null) {
            m62517C2(str);
            return;
        }
        int iM62379w = this.f69536j.m62379w(str);
        if (iM62379w == 4) {
            m61930a("Can not write a field name, expecting a value");
        }
        if (iM62379w == 1) {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr = this.f69792w;
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = 44;
        }
        if (this.f69709r) {
            m62504Q2(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f69788B) {
            m62504Q2(str, true);
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i4 = this.f69793x;
        int i5 = i4 + 1;
        this.f69793x = i5;
        bArr2[i4] = this.f69791v;
        if (length <= this.f69795z) {
            if (i5 + length > this.f69794y) {
                m62519l2();
            }
            m62497J2(str, 0, length);
        } else {
            m62503P2(str, 0, length);
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr3 = this.f69792w;
        int i6 = this.f69793x;
        this.f69793x = i6 + 1;
        bArr3[i6] = this.f69791v;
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
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = 123;
    }

    /* JADX INFO: renamed from: B2 */
    protected final void m62516B2(SerializableString serializableString) throws IOException {
        int iM62379w = this.f69536j.m62379w(serializableString.getValue());
        if (iM62379w == 4) {
            m61930a("Can not write a field name, expecting a value");
        }
        if (iM62379w == 1) {
            this.f69406b.mo62087j(this);
        } else {
            this.f69406b.mo62081c(this);
        }
        boolean z2 = this.f69709r;
        if (!z2) {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr = this.f69792w;
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = this.f69791v;
        }
        int iMo62091c = serializableString.mo62091c(this.f69792w, this.f69793x);
        if (iMo62091c < 0) {
            m62511v2(serializableString.mo62090b());
        } else {
            this.f69793x += iMo62091c;
        }
        if (z2) {
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i4 = this.f69793x;
        this.f69793x = i4 + 1;
        bArr2[i4] = this.f69791v;
    }

    /* JADX INFO: renamed from: C2 */
    protected final void m62517C2(String str) throws IOException {
        int iM62379w = this.f69536j.m62379w(str);
        if (iM62379w == 4) {
            m61930a("Can not write a field name, expecting a value");
        }
        if (iM62379w == 1) {
            this.f69406b.mo62087j(this);
        } else {
            this.f69406b.mo62081c(this);
        }
        if (this.f69709r) {
            m62504Q2(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f69788B) {
            m62504Q2(str, true);
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = this.f69791v;
        str.getChars(0, length, this.f69787A, 0);
        if (length <= this.f69795z) {
            if (this.f69793x + length > this.f69794y) {
                m62519l2();
            }
            m62498K2(this.f69787A, 0, length);
        } else {
            m62505R2(this.f69787A, 0, length);
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i4 = this.f69793x;
        this.f69793x = i4 + 1;
        bArr2[i4] = this.f69791v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: D0 */
    public void mo61906D0() throws IOException {
        mo62104i2("write a null");
        m62490A2();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: F0 */
    public void mo61907F0(double d3) throws IOException {
        if (this.f69535i || (NumberOutput.m62316o(d3) && JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.m61977c(this.f69534h))) {
            mo61914K1(String.valueOf(d3));
        } else {
            mo62104i2("write a number");
            mo61949k1(String.valueOf(d3));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: G0 */
    public void mo61908G0(float f3) throws IOException {
        if (this.f69535i || (NumberOutput.m62317p(f3) && JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.m61977c(this.f69534h))) {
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
        if (this.f69793x + 11 >= this.f69794y) {
            m62519l2();
        }
        if (this.f69535i) {
            m62491D2(i3);
        } else {
            this.f69793x = NumberOutput.m62318q(i3, this.f69792w, this.f69793x);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: H1 */
    public final void mo61910H1(SerializableString serializableString) throws IOException {
        mo62104i2("write a string");
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        int i4 = i3 + 1;
        this.f69793x = i4;
        bArr[i3] = this.f69791v;
        int iMo62091c = serializableString.mo62091c(bArr, i4);
        if (iMo62091c < 0) {
            m62511v2(serializableString.mo62090b());
        } else {
            this.f69793x += iMo62091c;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i5 = this.f69793x;
        this.f69793x = i5 + 1;
        bArr2[i5] = this.f69791v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K0 */
    public void mo61913K0(long j3) throws IOException {
        mo62104i2("write a number");
        if (this.f69535i) {
            m62492E2(j3);
            return;
        }
        if (this.f69793x + 21 >= this.f69794y) {
            m62519l2();
        }
        this.f69793x = NumberOutput.m62320s(j3, this.f69792w, this.f69793x);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: K1 */
    public void mo61914K1(String str) throws IOException {
        mo62104i2("write a string");
        if (str == null) {
            m62490A2();
            return;
        }
        int length = str.length();
        if (length > this.f69795z) {
            m62504Q2(str, true);
            return;
        }
        if (this.f69793x + length >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = this.f69791v;
        m62497J2(str, 0, length);
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i4 = this.f69793x;
        this.f69793x = i4 + 1;
        bArr2[i4] = this.f69791v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: L0 */
    public void mo61915L0(String str) throws IOException {
        mo62104i2("write a number");
        if (str == null) {
            m62490A2();
        } else if (this.f69535i) {
            m62493F2(str);
        } else {
            mo61949k1(str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: M0 */
    public void mo61916M0(BigDecimal bigDecimal) throws IOException {
        mo62104i2("write a number");
        if (bigDecimal == null) {
            m62490A2();
        } else if (this.f69535i) {
            m62493F2(m62101b2(bigDecimal));
        } else {
            mo61949k1(m62101b2(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: O1 */
    public void mo61917O1(char[] cArr, int i3, int i4) throws IOException {
        mo62104i2("write a string");
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i5 = this.f69793x;
        int i6 = i5 + 1;
        this.f69793x = i6;
        bArr[i5] = this.f69791v;
        if (i4 <= this.f69795z) {
            if (i6 + i4 > this.f69794y) {
                m62519l2();
            }
            m62498K2(cArr, i3, i4);
        } else {
            m62505R2(cArr, i3, i4);
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i7 = this.f69793x;
        this.f69793x = i7 + 1;
        bArr2[i7] = this.f69791v;
    }

    /* JADX INFO: renamed from: T2 */
    public void m62518T2(String str, int i3, int i4) throws IOException {
        char c3;
        char[] cArr = this.f69787A;
        int length = cArr.length;
        if (i4 <= length) {
            str.getChars(i3, i3 + i4, cArr, 0);
            mo61953m1(cArr, 0, i4);
            return;
        }
        int i5 = this.f69794y;
        int iMin = Math.min(length, (i5 >> 2) + (i5 >> 4));
        int i6 = iMin * 3;
        while (i4 > 0) {
            int iMin2 = Math.min(iMin, i4);
            str.getChars(i3, i3 + iMin2, cArr, 0);
            if (this.f69793x + i6 > this.f69794y) {
                m62519l2();
            }
            if (iMin2 > 1 && (c3 = cArr[iMin2 - 1]) >= 55296 && c3 <= 56319) {
                iMin2--;
            }
            m62495H2(cArr, 0, iMin2);
            i3 += iMin2;
            i4 -= iMin2;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: U0 */
    public void mo61921U0(BigInteger bigInteger) throws IOException {
        mo62104i2("write a number");
        if (bigInteger == null) {
            m62490A2();
        } else if (this.f69535i) {
            m62493F2(bigInteger.toString());
        } else {
            mo61949k1(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: V0 */
    public void mo61922V0(short s2) throws IOException {
        mo62104i2("write a number");
        if (this.f69793x + 6 >= this.f69794y) {
            m62519l2();
        }
        if (this.f69535i) {
            m62494G2(s2);
        } else {
            this.f69793x = NumberOutput.m62318q(s2, this.f69792w, this.f69793x);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: b0 */
    public int mo61933b0(Base64Variant base64Variant, InputStream inputStream, int i3) throws IOException {
        mo62104i2("write a binary value");
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i4 = this.f69793x;
        this.f69793x = i4 + 1;
        bArr[i4] = this.f69791v;
        byte[] bArrM62257d = this.f69704m.m62257d();
        try {
            if (i3 < 0) {
                i3 = m62522s2(base64Variant, inputStream, bArrM62257d);
            } else {
                int iM62523t2 = m62523t2(base64Variant, inputStream, bArrM62257d, i3);
                if (iM62523t2 > 0) {
                    m61930a("Too few bytes available: missing " + iM62523t2 + " bytes (out of " + i3 + ")");
                }
            }
            this.f69704m.m62268o(bArrM62257d);
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr2 = this.f69792w;
            int i5 = this.f69793x;
            this.f69793x = i5 + 1;
            bArr2[i5] = this.f69791v;
            return i3;
        } catch (Throwable th) {
            this.f69704m.m62268o(bArrM62257d);
            throw th;
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f69792w != null && mo61958r(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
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
        m62519l2();
        this.f69793x = 0;
        if (this.f69790u != null) {
            if (this.f69704m.m62267n() || mo61958r(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this.f69790u.close();
            } else if (mo61958r(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this.f69790u.flush();
            }
        }
        m62521r2();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        m62519l2();
        if (this.f69790u == null || !mo61958r(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            return;
        }
        this.f69790u.flush();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i0 */
    public void mo61942i0(Base64Variant base64Variant, byte[] bArr, int i3, int i4) throws IOException {
        mo62104i2("write a binary value");
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i5 = this.f69793x;
        this.f69793x = i5 + 1;
        bArr2[i5] = this.f69791v;
        m62524u2(base64Variant, bArr, i3, i4 + i3);
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr3 = this.f69792w;
        int i6 = this.f69793x;
        this.f69793x = i6 + 1;
        bArr3[i6] = this.f69791v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: i1 */
    public void mo61943i1(char c3) throws IOException {
        if (this.f69793x + 3 >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        if (c3 <= 127) {
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = (byte) c3;
        } else {
            if (c3 >= 2048) {
                m62509o2(c3, null, 0, 0);
                return;
            }
            int i4 = this.f69793x;
            int i5 = i4 + 1;
            this.f69793x = i5;
            bArr[i4] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
            this.f69793x = i4 + 2;
            bArr[i5] = (byte) ((c3 & '?') | 128);
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase
    /* JADX INFO: renamed from: i2 */
    protected final void mo62104i2(String str) throws IOException {
        byte b3;
        int iM62380x = this.f69536j.m62380x();
        if (this.f69406b != null) {
            m62353k2(str, iM62380x);
            return;
        }
        if (iM62380x == 1) {
            b3 = 44;
        } else {
            if (iM62380x != 2) {
                if (iM62380x != 3) {
                    if (iM62380x != 5) {
                        return;
                    }
                    m62352j2(str);
                    return;
                }
                SerializableString serializableString = this.f69708q;
                if (serializableString != null) {
                    byte[] bArrMo62095g = serializableString.mo62095g();
                    if (bArrMo62095g.length > 0) {
                        m62511v2(bArrMo62095g);
                        return;
                    }
                    return;
                }
                return;
            }
            b3 = 58;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = b3;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: j1 */
    public void mo61946j1(SerializableString serializableString) throws IOException {
        int iMo62093e = serializableString.mo62093e(this.f69792w, this.f69793x);
        if (iMo62093e < 0) {
            m62511v2(serializableString.mo62095g());
        } else {
            this.f69793x += iMo62093e;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: k1 */
    public void mo61949k1(String str) throws IOException {
        int length = str.length();
        char[] cArr = this.f69787A;
        if (length > cArr.length) {
            m62518T2(str, 0, length);
        } else {
            str.getChars(0, length, cArr, 0);
            mo61953m1(cArr, 0, length);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: l0 */
    public void mo61951l0(boolean z2) throws IOException {
        mo62104i2("write a boolean value");
        if (this.f69793x + 5 >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = z2 ? f69785F : f69786G;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f69792w, this.f69793x, length);
        this.f69793x += length;
    }

    /* JADX INFO: renamed from: l2 */
    protected final void m62519l2() throws IOException {
        int i3 = this.f69793x;
        if (i3 > 0) {
            this.f69793x = 0;
            this.f69790u.write(this.f69792w, 0, i3);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: m1 */
    public final void mo61953m1(char[] cArr, int i3, int i4) throws IOException {
        int i5 = i4 + i4 + i4;
        int i6 = this.f69793x + i5;
        int i7 = this.f69794y;
        if (i6 > i7) {
            if (i7 < i5) {
                m62496I2(cArr, i3, i4);
                return;
            }
            m62519l2();
        }
        int i8 = i4 + i3;
        while (i3 < i8) {
            do {
                char c3 = cArr[i3];
                if (c3 > 127) {
                    i3++;
                    if (c3 < 2048) {
                        byte[] bArr = this.f69792w;
                        int i9 = this.f69793x;
                        int i10 = i9 + 1;
                        this.f69793x = i10;
                        bArr[i9] = (byte) ((c3 >> 6) | PsExtractor.AUDIO_STREAM);
                        this.f69793x = i9 + 2;
                        bArr[i10] = (byte) ((c3 & '?') | 128);
                    } else {
                        i3 = m62509o2(c3, cArr, i3, i8);
                    }
                } else {
                    byte[] bArr2 = this.f69792w;
                    int i11 = this.f69793x;
                    this.f69793x = i11 + 1;
                    bArr2[i11] = (byte) c3;
                    i3++;
                }
            } while (i3 < i8);
            return;
        }
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: o1 */
    public void mo61955o1(SerializableString serializableString) throws IOException {
        mo62104i2("write a raw (unencoded) value");
        int iMo62093e = serializableString.mo62093e(this.f69792w, this.f69793x);
        if (iMo62093e < 0) {
            m62511v2(serializableString.mo62095g());
        } else {
            this.f69793x += iMo62093e;
        }
    }

    /* JADX INFO: renamed from: p2 */
    protected final void m62520p2(int i3, int i4) throws IOException {
        int iM62103h2 = m62103h2(i3, i4);
        if (this.f69793x + 4 > this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i5 = this.f69793x;
        int i6 = i5 + 1;
        this.f69793x = i6;
        bArr[i5] = (byte) ((iM62103h2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
        int i7 = i5 + 2;
        this.f69793x = i7;
        bArr[i6] = (byte) (((iM62103h2 >> 12) & 63) | 128);
        int i8 = i5 + 3;
        this.f69793x = i8;
        bArr[i7] = (byte) (((iM62103h2 >> 6) & 63) | 128);
        this.f69793x = i5 + 4;
        bArr[i8] = (byte) ((iM62103h2 & 63) | 128);
    }

    /* JADX INFO: renamed from: r2 */
    protected void m62521r2() {
        byte[] bArr = this.f69792w;
        if (bArr != null && this.f69789C) {
            this.f69792w = null;
            this.f69704m.m62273t(bArr);
        }
        char[] cArr = this.f69787A;
        if (cArr != null) {
            this.f69787A = null;
            this.f69704m.m62269p(cArr);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s0 */
    public final void mo61962s0() throws IOException {
        if (!this.f69536j.m62061f()) {
            m61930a("Current context not Array but " + this.f69536j.m62065j());
        }
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62082d(this, this.f69536j.m62059d());
        } else {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr = this.f69792w;
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = 93;
        }
        this.f69536j = this.f69536j.m62369l();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: s1 */
    public final void mo61963s1() throws IOException {
        mo62104i2("start an array");
        this.f69536j = this.f69536j.m62370m();
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62084f(this);
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = 91;
    }

    /* JADX INFO: renamed from: s2 */
    protected final int m62522s2(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException {
        int i3 = this.f69794y - 6;
        int i4 = 2;
        int i5 = -3;
        int iM61857s = base64Variant.m61857s() >> 2;
        int i6 = 0;
        int iM62510q2 = 0;
        int i7 = 0;
        while (true) {
            if (i6 > i5) {
                iM62510q2 = m62510q2(inputStream, bArr, i6, iM62510q2, bArr.length);
                if (iM62510q2 < 3) {
                    break;
                }
                i5 = iM62510q2 - 3;
                i6 = 0;
            }
            if (this.f69793x > i3) {
                m62519l2();
            }
            int i8 = i6 + 2;
            int i9 = ((bArr[i6 + 1] & 255) | (bArr[i6] << 8)) << 8;
            i6 += 3;
            i7 += 3;
            int iM61851m = base64Variant.m61851m(i9 | (bArr[i8] & 255), this.f69792w, this.f69793x);
            this.f69793x = iM61851m;
            iM61857s--;
            if (iM61857s <= 0) {
                byte[] bArr2 = this.f69792w;
                int i10 = iM61851m + 1;
                this.f69793x = i10;
                bArr2[iM61851m] = 92;
                this.f69793x = iM61851m + 2;
                bArr2[i10] = 110;
                iM61857s = base64Variant.m61857s() >> 2;
            }
        }
        if (iM62510q2 <= 0) {
            return i7;
        }
        if (this.f69793x > i3) {
            m62519l2();
        }
        int i11 = bArr[0] << Ascii.DLE;
        if (1 < iM62510q2) {
            i11 |= (bArr[1] & 255) << 8;
        } else {
            i4 = 1;
        }
        int i12 = i7 + i4;
        this.f69793x = base64Variant.m61854p(i11, i4, this.f69792w, this.f69793x);
        return i12;
    }

    /* JADX INFO: renamed from: t2 */
    protected final int m62523t2(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i3) throws IOException {
        int iM62510q2;
        int i4 = this.f69794y - 6;
        int i5 = 2;
        int i6 = -3;
        int i7 = i3;
        int iM61857s = base64Variant.m61857s() >> 2;
        int i8 = 0;
        int iM62510q3 = 0;
        while (i7 > 2) {
            if (i8 > i6) {
                iM62510q3 = m62510q2(inputStream, bArr, i8, iM62510q3, i7);
                if (iM62510q3 < 3) {
                    i8 = 0;
                    break;
                }
                i6 = iM62510q3 - 3;
                i8 = 0;
            }
            if (this.f69793x > i4) {
                m62519l2();
            }
            int i9 = i8 + 2;
            int i10 = ((bArr[i8 + 1] & 255) | (bArr[i8] << 8)) << 8;
            i8 += 3;
            i7 -= 3;
            int iM61851m = base64Variant.m61851m(i10 | (bArr[i9] & 255), this.f69792w, this.f69793x);
            this.f69793x = iM61851m;
            iM61857s--;
            if (iM61857s <= 0) {
                byte[] bArr2 = this.f69792w;
                int i11 = iM61851m + 1;
                this.f69793x = i11;
                bArr2[iM61851m] = 92;
                this.f69793x = iM61851m + 2;
                bArr2[i11] = 110;
                iM61857s = base64Variant.m61857s() >> 2;
            }
        }
        if (i7 <= 0 || (iM62510q2 = m62510q2(inputStream, bArr, i8, iM62510q3, i7)) <= 0) {
            return i7;
        }
        if (this.f69793x > i4) {
            m62519l2();
        }
        int i12 = bArr[0] << Ascii.DLE;
        if (1 < iM62510q2) {
            i12 |= (bArr[1] & 255) << 8;
        } else {
            i5 = 1;
        }
        this.f69793x = base64Variant.m61854p(i12, i5, this.f69792w, this.f69793x);
        return i7 - i5;
    }

    /* JADX INFO: renamed from: u2 */
    protected final void m62524u2(Base64Variant base64Variant, byte[] bArr, int i3, int i4) throws IOException {
        int iM61851m;
        int i5 = i4 - 3;
        int i6 = this.f69794y - 6;
        int iM61857s = base64Variant.m61857s();
        loop0: while (true) {
            int i7 = iM61857s >> 2;
            do {
                if (i3 > i5) {
                    break loop0;
                }
                if (this.f69793x > i6) {
                    m62519l2();
                }
                int i8 = i3 + 2;
                int i9 = ((bArr[i3 + 1] & 255) | (bArr[i3] << 8)) << 8;
                i3 += 3;
                iM61851m = base64Variant.m61851m(i9 | (bArr[i8] & 255), this.f69792w, this.f69793x);
                this.f69793x = iM61851m;
                i7--;
            } while (i7 > 0);
            byte[] bArr2 = this.f69792w;
            int i10 = iM61851m + 1;
            this.f69793x = i10;
            bArr2[iM61851m] = 92;
            this.f69793x = iM61851m + 2;
            bArr2[i10] = 110;
            iM61857s = base64Variant.m61857s();
        }
        int i11 = i4 - i3;
        if (i11 > 0) {
            if (this.f69793x > i6) {
                m62519l2();
            }
            int i12 = i3 + 1;
            int i13 = bArr[i3] << Ascii.DLE;
            if (i11 == 2) {
                i13 |= (bArr[i12] & 255) << 8;
            }
            this.f69793x = base64Variant.m61854p(i13, i11, this.f69792w, this.f69793x);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: w0 */
    public final void mo61968w0() throws IOException {
        if (!this.f69536j.m62062g()) {
            m61930a("Current context not Object but " + this.f69536j.m62065j());
        }
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62088m(this, this.f69536j.m62059d());
        } else {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr = this.f69792w;
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = 125;
        }
        this.f69536j = this.f69536j.m62369l();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: x1 */
    public final void mo61971x1(Object obj) throws IOException {
        mo62104i2("start an array");
        this.f69536j = this.f69536j.m62371n(obj);
        PrettyPrinter prettyPrinter = this.f69406b;
        if (prettyPrinter != null) {
            prettyPrinter.mo62084f(this);
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i3 = this.f69793x;
        this.f69793x = i3 + 1;
        bArr[i3] = 91;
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
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr = this.f69792w;
        int i4 = this.f69793x;
        this.f69793x = i4 + 1;
        bArr[i4] = 91;
    }

    @Override // com.fasterxml.jackson.core.base.GeneratorBase, com.fasterxml.jackson.core.JsonGenerator
    /* JADX INFO: renamed from: z0 */
    public void mo61974z0(SerializableString serializableString) throws IOException {
        if (this.f69406b != null) {
            m62516B2(serializableString);
            return;
        }
        int iM62379w = this.f69536j.m62379w(serializableString.getValue());
        if (iM62379w == 4) {
            m61930a("Can not write a field name, expecting a value");
        }
        if (iM62379w == 1) {
            if (this.f69793x >= this.f69794y) {
                m62519l2();
            }
            byte[] bArr = this.f69792w;
            int i3 = this.f69793x;
            this.f69793x = i3 + 1;
            bArr[i3] = 44;
        }
        if (this.f69709r) {
            m62506S2(serializableString);
            return;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr2 = this.f69792w;
        int i4 = this.f69793x;
        int i5 = i4 + 1;
        this.f69793x = i5;
        bArr2[i4] = this.f69791v;
        int iMo62091c = serializableString.mo62091c(bArr2, i5);
        if (iMo62091c < 0) {
            m62511v2(serializableString.mo62090b());
        } else {
            this.f69793x += iMo62091c;
        }
        if (this.f69793x >= this.f69794y) {
            m62519l2();
        }
        byte[] bArr3 = this.f69792w;
        int i6 = this.f69793x;
        this.f69793x = i6 + 1;
        bArr3[i6] = this.f69791v;
    }
}
