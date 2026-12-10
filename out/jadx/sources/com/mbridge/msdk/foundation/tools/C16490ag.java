package com.mbridge.msdk.foundation.tools;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.HashMap;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ag */
/* JADX INFO: loaded from: classes6.dex */
public final class C16490ag {

    /* JADX INFO: renamed from: a */
    private static final char[] f123519a;

    /* JADX INFO: renamed from: b */
    private static final byte[] f123520b = new byte[128];

    /* JADX INFO: renamed from: c */
    private static Map<Character, Character> f123521c;

    /* JADX INFO: renamed from: d */
    private static char[] f123522d;

    static {
        char[] cArr = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        f123519a = cArr;
        HashMap map = new HashMap();
        f123521c = map;
        map.put('A', 'v');
        f123521c.put('B', 'S');
        f123521c.put('C', 'o');
        f123521c.put('D', 'a');
        f123521c.put('E', 'j');
        f123521c.put('F', 'c');
        f123521c.put('G', '7');
        f123521c.put('H', 'd');
        f123521c.put('I', 'R');
        f123521c.put('J', 'z');
        f123521c.put('K', 'p');
        f123521c.put('L', 'W');
        f123521c.put('M', 'i');
        f123521c.put('N', 'f');
        f123521c.put('O', 'G');
        f123521c.put('P', 'y');
        f123521c.put('Q', 'N');
        f123521c.put('R', 'x');
        f123521c.put('S', 'Z');
        f123521c.put('T', 'n');
        f123521c.put('U', 'V');
        f123521c.put('V', '5');
        f123521c.put('W', 'k');
        f123521c.put('X', '+');
        f123521c.put('Y', 'D');
        f123521c.put('Z', 'H');
        f123521c.put('a', 'L');
        f123521c.put('b', 'Y');
        f123521c.put('c', 'h');
        f123521c.put('d', 'J');
        f123521c.put('e', '4');
        f123521c.put('f', '6');
        f123521c.put('g', 'l');
        f123521c.put('h', 't');
        f123521c.put('i', '0');
        f123521c.put('j', 'U');
        f123521c.put('k', '3');
        f123521c.put('l', 'Q');
        f123521c.put('m', 'r');
        f123521c.put('n', 'g');
        f123521c.put('o', 'E');
        f123521c.put('p', 'u');
        f123521c.put('q', 'q');
        f123521c.put('r', '8');
        f123521c.put('s', 's');
        f123521c.put('t', 'w');
        f123521c.put('u', '/');
        f123521c.put('v', 'X');
        f123521c.put('w', 'M');
        f123521c.put('x', 'e');
        f123521c.put('y', 'B');
        f123521c.put('z', 'A');
        f123521c.put('0', 'T');
        f123521c.put('1', '2');
        f123521c.put('2', 'F');
        f123521c.put('3', 'b');
        f123521c.put('4', '9');
        f123521c.put('5', 'P');
        f123521c.put('6', '1');
        f123521c.put('7', 'O');
        f123521c.put('8', 'I');
        f123521c.put('9', 'K');
        f123521c.put('+', 'm');
        f123521c.put('/', 'C');
        f123522d = new char[cArr.length];
        int i3 = 0;
        int i4 = 0;
        while (true) {
            char[] cArr2 = f123519a;
            if (i4 >= cArr2.length) {
                break;
            }
            f123522d[i4] = f123521c.get(Character.valueOf(cArr2[i4])).charValue();
            i4++;
        }
        int i5 = 0;
        while (true) {
            byte[] bArr = f123520b;
            if (i5 >= bArr.length) {
                break;
            }
            bArr[i5] = Ascii.DEL;
            i5++;
        }
        while (true) {
            char[] cArr3 = f123522d;
            if (i3 >= cArr3.length) {
                return;
            }
            f123520b[cArr3[i3]] = (byte) i3;
            i3++;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m112972a(char[] cArr, byte[] bArr, int i3) {
        try {
            char c3 = cArr[3];
            char c4 = c3 == '=' ? (char) 2 : (char) 3;
            char c5 = cArr[2];
            if (c5 == '=') {
                c4 = 1;
            }
            byte[] bArr2 = f123520b;
            byte b3 = bArr2[cArr[0]];
            byte b4 = bArr2[cArr[1]];
            byte b5 = bArr2[c5];
            byte b6 = bArr2[c3];
            if (c4 == 1) {
                bArr[i3] = (byte) (((b4 >> 4) & 3) | ((b3 << 2) & 252));
                return 1;
            }
            if (c4 == 2) {
                bArr[i3] = (byte) ((3 & (b4 >> 4)) | ((b3 << 2) & 252));
                bArr[i3 + 1] = (byte) (((b4 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b5 >> 2) & 15));
                return 2;
            }
            if (c4 != 3) {
                throw new RuntimeException("Internal Error");
            }
            bArr[i3] = (byte) (((b3 << 2) & 252) | ((b4 >> 4) & 3));
            bArr[i3 + 1] = (byte) (((b4 << 4) & PsExtractor.VIDEO_STREAM_MASK) | ((b5 >> 2) & 15));
            bArr[i3 + 2] = (byte) (((b5 << 6) & PsExtractor.AUDIO_STREAM) | (b6 & Utf8.REPLACEMENT_BYTE));
            return 3;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m112973a(String str) {
        byte[] bArrM112976c = m112976c(str);
        if (bArrM112976c == null || bArrM112976c.length <= 0) {
            return null;
        }
        return new String(bArrM112976c);
    }

    /* JADX INFO: renamed from: a */
    private static String m112974a(byte[] bArr, int i3, int i4) {
        if (i4 <= 0) {
            return "";
        }
        try {
            char[] cArr = new char[((i4 / 3) << 2) + 4];
            int i5 = 0;
            while (i4 >= 3) {
                int i6 = ((bArr[i3] & 255) << 16) + ((bArr[i3 + 1] & 255) << 8) + (bArr[i3 + 2] & 255);
                char[] cArr2 = f123522d;
                cArr[i5] = cArr2[i6 >> 18];
                cArr[i5 + 1] = cArr2[(i6 >> 12) & 63];
                int i7 = i5 + 3;
                cArr[i5 + 2] = cArr2[(i6 >> 6) & 63];
                i5 += 4;
                cArr[i7] = cArr2[i6 & 63];
                i3 += 3;
                i4 -= 3;
            }
            if (i4 == 1) {
                int i8 = bArr[i3] & 255;
                char[] cArr3 = f123522d;
                cArr[i5] = cArr3[i8 >> 2];
                cArr[i5 + 1] = cArr3[(i8 << 4) & 63];
                int i9 = i5 + 3;
                cArr[i5 + 2] = C13832nb.f102278T;
                i5 += 4;
                cArr[i9] = C13832nb.f102278T;
            } else if (i4 == 2) {
                int i10 = ((bArr[i3] & 255) << 8) + (bArr[i3 + 1] & 255);
                char[] cArr4 = f123522d;
                cArr[i5] = cArr4[i10 >> 10];
                cArr[i5 + 1] = cArr4[(i10 >> 4) & 63];
                int i11 = i5 + 3;
                cArr[i5 + 2] = cArr4[(i10 << 2) & 63];
                i5 += 4;
                cArr[i11] = C13832nb.f102278T;
            }
            return new String(cArr, 0, i5);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m112975b(String str) {
        byte[] bytes = str.getBytes();
        return m112974a(bytes, 0, bytes.length);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:2:0x0000, B:5:0x0009, B:7:0x0019, B:9:0x001d, B:13:0x002c, B:15:0x0032, B:17:0x0037, B:23:0x004c, B:19:0x003d, B:21:0x0044, B:10:0x0023, B:27:0x0055), top: B:31:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0044 A[Catch: Exception -> 0x005b, TryCatch #0 {Exception -> 0x005b, blocks: (B:2:0x0000, B:5:0x0009, B:7:0x0019, B:9:0x001d, B:13:0x002c, B:15:0x0032, B:17:0x0037, B:23:0x004c, B:19:0x003d, B:21:0x0044, B:10:0x0023, B:27:0x0055), top: B:31:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x004b  */
    /* JADX INFO: renamed from: c */
    private static byte[] m112976c(String str) {
        int i3;
        int i4;
        try {
            int length = str.length();
            char[] cArr = new char[length < 259 ? length : 259];
            int i5 = ((length >> 2) * 3) + 3;
            byte[] bArr = new byte[i5];
            int i6 = 0;
            int iM112972a = 0;
            int i7 = 0;
            while (i6 < length) {
                int i8 = i6 + 256;
                if (i8 <= length) {
                    str.getChars(i6, i8, cArr, i7);
                    i3 = i7 + 256;
                } else {
                    str.getChars(i6, length, cArr, i7);
                    i3 = (length - i6) + i7;
                }
                int i9 = i7;
                while (i7 < i3) {
                    char c3 = cArr[i7];
                    if (c3 != '=') {
                        byte[] bArr2 = f123520b;
                        if (c3 < bArr2.length && bArr2[c3] != 127) {
                            i4 = i9 + 1;
                            cArr[i9] = c3;
                            if (i4 == 4) {
                                iM112972a += m112972a(cArr, bArr, iM112972a);
                                i9 = 0;
                            } else {
                                i9 = i4;
                            }
                        }
                    } else {
                        i4 = i9 + 1;
                        cArr[i9] = c3;
                        if (i4 == 4) {
                            iM112972a += m112972a(cArr, bArr, iM112972a);
                            i9 = 0;
                        } else {
                            i9 = i4;
                        }
                    }
                    i7++;
                }
                i6 = i8;
                i7 = i9;
            }
            if (iM112972a == i5) {
                return bArr;
            }
            byte[] bArr3 = new byte[iM112972a];
            System.arraycopy(bArr, 0, bArr3, 0, iM112972a);
            return bArr3;
        } catch (Exception unused) {
            return null;
        }
    }
}
