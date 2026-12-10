package com.fasterxml.jackson.core.p195io;

import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.core.util.TextBuffer;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes5.dex */
public final class JsonStringEncoder {

    /* JADX INFO: renamed from: a */
    private static final char[] f69647a = CharTypes.m62225d();

    /* JADX INFO: renamed from: b */
    private static final byte[] f69648b = CharTypes.m62224c();

    /* JADX INFO: renamed from: c */
    private static final JsonStringEncoder f69649c = new JsonStringEncoder();

    /* JADX INFO: renamed from: a */
    private int m62277a(int i3, int i4, ByteArrayBuilder byteArrayBuilder, int i5) {
        byteArrayBuilder.m62799m(i5);
        byteArrayBuilder.m62790b(92);
        if (i4 < 0) {
            byteArrayBuilder.m62790b(117);
            if (i3 > 255) {
                byte[] bArr = f69648b;
                byteArrayBuilder.m62790b(bArr[i3 >> 12]);
                byteArrayBuilder.m62790b(bArr[(i3 >> 8) & 15]);
                i3 &= 255;
            } else {
                byteArrayBuilder.m62790b(48);
                byteArrayBuilder.m62790b(48);
            }
            byte[] bArr2 = f69648b;
            byteArrayBuilder.m62790b(bArr2[i3 >> 4]);
            byteArrayBuilder.m62790b(bArr2[i3 & 15]);
        } else {
            byteArrayBuilder.m62790b((byte) i4);
        }
        return byteArrayBuilder.m62796j();
    }

    /* JADX INFO: renamed from: b */
    private int m62278b(int i3, char[] cArr) {
        cArr[1] = (char) i3;
        return 2;
    }

    /* JADX INFO: renamed from: c */
    private int m62279c(int i3, char[] cArr) {
        cArr[1] = 'u';
        char[] cArr2 = f69647a;
        cArr[4] = cArr2[i3 >> 4];
        cArr[5] = cArr2[i3 & 15];
        return 6;
    }

    /* JADX INFO: renamed from: d */
    private static int m62280d(int i3, int i4) {
        if (i4 >= 56320 && i4 <= 57343) {
            return ((i3 - 55296) << 10) + 65536 + (i4 - Utf8.LOG_SURROGATE_HEADER);
        }
        throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i3) + ", second 0x" + Integer.toHexString(i4) + "; illegal combination");
    }

    /* JADX INFO: renamed from: e */
    private static void m62281e(int i3) {
        throw new IllegalArgumentException(UTF8Writer.m62336c(i3));
    }

    /* JADX INFO: renamed from: f */
    static int m62282f(int i3) {
        return Math.min(Math.max(24, i3 + 6 + (i3 >> 1)), 32000);
    }

    /* JADX INFO: renamed from: g */
    static int m62283g(int i3) {
        return Math.min(Math.max(16, i3 + Math.min((i3 >> 3) + 6, 1000)), 32000);
    }

    /* JADX INFO: renamed from: h */
    private char[] m62284h() {
        return new char[]{'\\', 0, '0', '0', 0, 0};
    }

    /* JADX INFO: renamed from: j */
    public static JsonStringEncoder m62285j() {
        return f69649c;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00df  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8 A[SYNTHETIC] */
    /* JADX INFO: renamed from: i */
    public byte[] m62286i(String str) {
        int i3;
        int i4;
        int length = str.length();
        int iM62282f = m62282f(length);
        byte[] bArrM62794g = new byte[iM62282f];
        ByteArrayBuilder byteArrayBuilderM62789h = null;
        int i5 = 0;
        int i6 = 0;
        loop0: while (i5 < length) {
            int i7 = i5 + 1;
            char cCharAt = str.charAt(i5);
            while (cCharAt <= 127) {
                if (i6 >= iM62282f) {
                    if (byteArrayBuilderM62789h == null) {
                        byteArrayBuilderM62789h = ByteArrayBuilder.m62789h(bArrM62794g, i6);
                    }
                    byte[] bArrM62794g2 = byteArrayBuilderM62789h.m62794g();
                    i6 = 0;
                    bArrM62794g = bArrM62794g2;
                    iM62282f = bArrM62794g2.length;
                }
                int i8 = i6 + 1;
                bArrM62794g[i6] = (byte) cCharAt;
                if (i7 >= length) {
                    i6 = i8;
                    break loop0;
                }
                char cCharAt2 = str.charAt(i7);
                i7++;
                cCharAt = cCharAt2;
                i6 = i8;
            }
            if (byteArrayBuilderM62789h == null) {
                byteArrayBuilderM62789h = ByteArrayBuilder.m62789h(bArrM62794g, i6);
            }
            if (i6 >= iM62282f) {
                bArrM62794g = byteArrayBuilderM62789h.m62794g();
                iM62282f = bArrM62794g.length;
                i6 = 0;
            }
            if (cCharAt < 2048) {
                i3 = i6 + 1;
                bArrM62794g[i6] = (byte) ((cCharAt >> 6) | PsExtractor.AUDIO_STREAM);
            } else {
                if (cCharAt < 55296 || cCharAt > 57343) {
                    int i9 = i6 + 1;
                    bArrM62794g[i6] = (byte) ((cCharAt >> '\f') | 224);
                    if (i9 >= iM62282f) {
                        bArrM62794g = byteArrayBuilderM62789h.m62794g();
                        iM62282f = bArrM62794g.length;
                        i9 = 0;
                    }
                    bArrM62794g[i9] = (byte) (((cCharAt >> 6) & 63) | 128);
                    i3 = i9 + 1;
                } else {
                    if (cCharAt > 56319) {
                        m62281e(cCharAt);
                    }
                    if (i7 >= length) {
                        m62281e(cCharAt);
                    }
                    int i10 = i7 + 1;
                    int iM62280d = m62280d(cCharAt, str.charAt(i7));
                    if (iM62280d > 1114111) {
                        m62281e(iM62280d);
                    }
                    int i11 = i6 + 1;
                    bArrM62794g[i6] = (byte) ((iM62280d >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                    if (i11 >= iM62282f) {
                        bArrM62794g = byteArrayBuilderM62789h.m62794g();
                        iM62282f = bArrM62794g.length;
                        i11 = 0;
                    }
                    int i12 = i11 + 1;
                    bArrM62794g[i11] = (byte) (((iM62280d >> 12) & 63) | 128);
                    if (i12 >= iM62282f) {
                        byte[] bArrM62794g3 = byteArrayBuilderM62789h.m62794g();
                        i12 = 0;
                        bArrM62794g = bArrM62794g3;
                        iM62282f = bArrM62794g3.length;
                    }
                    int i13 = i12 + 1;
                    bArrM62794g[i12] = (byte) (((iM62280d >> 6) & 63) | 128);
                    i4 = iM62280d;
                    i5 = i10;
                    i3 = i13;
                }
                if (i3 >= iM62282f) {
                    byte[] bArrM62794g4 = byteArrayBuilderM62789h.m62794g();
                    i3 = 0;
                    bArrM62794g = bArrM62794g4;
                    iM62282f = bArrM62794g4.length;
                }
                bArrM62794g[i3] = (byte) ((i4 & 63) | 128);
                i6 = i3 + 1;
            }
            i4 = cCharAt;
            i5 = i7;
            if (i3 >= iM62282f) {
                byte[] bArrM62794g5 = byteArrayBuilderM62789h.m62794g();
                i3 = 0;
                bArrM62794g = bArrM62794g5;
                iM62282f = bArrM62794g5.length;
            }
            bArrM62794g[i3] = (byte) ((i4 & 63) | 128);
            i6 = i3 + 1;
        }
        return byteArrayBuilderM62789h == null ? Arrays.copyOfRange(bArrM62794g, 0, i6) : byteArrayBuilderM62789h.m62793e(i6);
    }

    /* JADX INFO: renamed from: k */
    public char[] m62287k(String str) {
        int length = str.length();
        char[] cArrM62840p = new char[m62283g(length)];
        int[] iArrM62226e = CharTypes.m62226e();
        int length2 = iArrM62226e.length;
        TextBuffer textBufferM62823q = null;
        char[] cArrM62284h = null;
        int i3 = 0;
        int i4 = 0;
        loop0: while (i3 < length) {
            while (true) {
                char cCharAt = str.charAt(i3);
                if (cCharAt >= length2 || iArrM62226e[cCharAt] == 0) {
                    if (i4 >= cArrM62840p.length) {
                        if (textBufferM62823q == null) {
                            textBufferM62823q = TextBuffer.m62823q(cArrM62840p);
                        }
                        cArrM62840p = textBufferM62823q.m62840p();
                        i4 = 0;
                    }
                    int i5 = i4 + 1;
                    cArrM62840p[i4] = cCharAt;
                    i3++;
                    if (i3 >= length) {
                        i4 = i5;
                        break loop0;
                    }
                    i4 = i5;
                }
            }
            if (cArrM62284h == null) {
                cArrM62284h = m62284h();
            }
            int i6 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            int i7 = iArrM62226e[cCharAt2];
            int iM62279c = i7 < 0 ? m62279c(cCharAt2, cArrM62284h) : m62278b(i7, cArrM62284h);
            int i8 = i4 + iM62279c;
            if (i8 > cArrM62840p.length) {
                int length3 = cArrM62840p.length - i4;
                if (length3 > 0) {
                    System.arraycopy(cArrM62284h, 0, cArrM62840p, i4, length3);
                }
                if (textBufferM62823q == null) {
                    textBufferM62823q = TextBuffer.m62823q(cArrM62840p);
                }
                cArrM62840p = textBufferM62823q.m62840p();
                int i9 = iM62279c - length3;
                System.arraycopy(cArrM62284h, length3, cArrM62840p, 0, i9);
                i4 = i9;
            } else {
                System.arraycopy(cArrM62284h, 0, cArrM62840p, i4, iM62279c);
                i4 = i8;
            }
            i3 = i6;
        }
        if (textBufferM62823q == null) {
            return Arrays.copyOfRange(cArrM62840p, 0, i4);
        }
        textBufferM62823q.m62827E(i4);
        return textBufferM62823q.m62832g();
    }

    /* JADX INFO: renamed from: l */
    public byte[] m62288l(String str) {
        int i3;
        int i4;
        int i5;
        int length = str.length();
        byte[] bArrM62794g = new byte[m62282f(length)];
        ByteArrayBuilder byteArrayBuilderM62789h = null;
        int i6 = 0;
        int iM62277a = 0;
        loop0: while (i6 < length) {
            int[] iArrM62226e = CharTypes.m62226e();
            while (true) {
                char cCharAt = str.charAt(i6);
                if (cCharAt > 127 || iArrM62226e[cCharAt] != 0) {
                    break;
                }
                if (iM62277a >= bArrM62794g.length) {
                    if (byteArrayBuilderM62789h == null) {
                        byteArrayBuilderM62789h = ByteArrayBuilder.m62789h(bArrM62794g, iM62277a);
                    }
                    bArrM62794g = byteArrayBuilderM62789h.m62794g();
                    iM62277a = 0;
                }
                int i7 = iM62277a + 1;
                bArrM62794g[iM62277a] = (byte) cCharAt;
                i6++;
                if (i6 >= length) {
                    iM62277a = i7;
                    break loop0;
                }
                iM62277a = i7;
            }
            if (byteArrayBuilderM62789h == null) {
                byteArrayBuilderM62789h = ByteArrayBuilder.m62789h(bArrM62794g, iM62277a);
            }
            if (iM62277a >= bArrM62794g.length) {
                bArrM62794g = byteArrayBuilderM62789h.m62794g();
                iM62277a = 0;
            }
            int i8 = i6 + 1;
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 <= 127) {
                iM62277a = m62277a(cCharAt2, iArrM62226e[cCharAt2], byteArrayBuilderM62789h, iM62277a);
                bArrM62794g = byteArrayBuilderM62789h.m62795i();
            } else {
                if (cCharAt2 <= 2047) {
                    i5 = iM62277a + 1;
                    bArrM62794g[iM62277a] = (byte) ((cCharAt2 >> 6) | PsExtractor.AUDIO_STREAM);
                    i4 = (cCharAt2 & '?') | 128;
                } else {
                    if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                        int i9 = iM62277a + 1;
                        bArrM62794g[iM62277a] = (byte) ((cCharAt2 >> '\f') | 224);
                        if (i9 >= bArrM62794g.length) {
                            bArrM62794g = byteArrayBuilderM62789h.m62794g();
                            i9 = 0;
                        }
                        bArrM62794g[i9] = (byte) (((cCharAt2 >> 6) & 63) | 128);
                        i3 = i9 + 1;
                        i4 = (cCharAt2 & '?') | 128;
                    } else {
                        if (cCharAt2 > 56319) {
                            m62281e(cCharAt2);
                        }
                        if (i8 >= length) {
                            m62281e(cCharAt2);
                        }
                        int i10 = i6 + 2;
                        int iM62280d = m62280d(cCharAt2, str.charAt(i8));
                        if (iM62280d > 1114111) {
                            m62281e(iM62280d);
                        }
                        int i11 = iM62277a + 1;
                        bArrM62794g[iM62277a] = (byte) ((iM62280d >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        if (i11 >= bArrM62794g.length) {
                            bArrM62794g = byteArrayBuilderM62789h.m62794g();
                            i11 = 0;
                        }
                        int i12 = i11 + 1;
                        bArrM62794g[i11] = (byte) (((iM62280d >> 12) & 63) | 128);
                        if (i12 >= bArrM62794g.length) {
                            bArrM62794g = byteArrayBuilderM62789h.m62794g();
                            i12 = 0;
                        }
                        int i13 = i12 + 1;
                        bArrM62794g[i12] = (byte) (((iM62280d >> 6) & 63) | 128);
                        i4 = (iM62280d & 63) | 128;
                        i3 = i13;
                        i8 = i10;
                    }
                    i5 = i3;
                }
                if (i5 >= bArrM62794g.length) {
                    bArrM62794g = byteArrayBuilderM62789h.m62794g();
                    i5 = 0;
                }
                bArrM62794g[i5] = (byte) i4;
                iM62277a = i5 + 1;
            }
            i6 = i8;
        }
        return byteArrayBuilderM62789h == null ? Arrays.copyOfRange(bArrM62794g, 0, iM62277a) : byteArrayBuilderM62789h.m62793e(iM62277a);
    }
}
