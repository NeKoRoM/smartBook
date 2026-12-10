package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import okio.Utf8;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hy */
/* JADX INFO: loaded from: classes4.dex */
public class C13210hy {

    /* JADX INFO: renamed from: ﮐ */
    private static int f98503 = 0;

    /* JADX INFO: renamed from: ﱡ */
    private static int f98504 = 1;

    /* JADX INFO: renamed from: ﺙ */
    private static char f98505;

    /* JADX INFO: renamed from: ﻏ */
    private static char f98506;

    /* JADX INFO: renamed from: ﻐ */
    private static /* synthetic */ boolean f98507;

    /* JADX INFO: renamed from: ﻛ */
    private static final byte[] f98508;

    /* JADX INFO: renamed from: ｋ */
    private static final byte[] f98509;

    /* JADX INFO: renamed from: ﾇ */
    private static char f98510;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98511;

    static {
        m92859();
        f98504 = (f98503 + 11) % 128;
        f98507 = true;
        f98509 = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f98508 = new byte[]{-9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -5, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, -5, -9, -9, -9, -9, -9, -9, -9, -9, -9, -9, 62, -9, -9, -9, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -9, -9, -9, -1, -9, -9, -9, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52480CR, Ascii.f52490SO, Ascii.f52489SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.f52481EM, -9, -9, -9, -9, -9, -9, Ascii.SUB, Ascii.ESC, Ascii.f52483FS, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52492US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -9, -9, -9, -9, -9};
    }

    private C13210hy() {
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92858(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98506)) ^ ((c4 >>> 5) + f98505)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98511) ^ ((c5 + i5) ^ ((c5 << 4) + f98510))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﻐ */
    static void m92859() {
        f98506 = (char) 27430;
        f98511 = (char) 58575;
        f98505 = (char) 807;
        f98510 = (char) 13546;
    }

    /* JADX INFO: renamed from: ﻐ */
    public static byte[] m92860(String str) throws C13213ia {
        f98503 = (f98504 + 53) % 128;
        byte[] bytes = str.getBytes();
        byte[] bArrM92867 = m92867(bytes, bytes.length);
        int i3 = f98504 + 75;
        f98503 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 5 / 0;
        }
        return bArrM92867;
    }

    /* JADX INFO: renamed from: ﻐ */
    private static byte[] m92861(byte[] bArr, int i3, int i4, byte[] bArr2) {
        int i5 = ((i4 + 2) / 3) << 2;
        int i6 = i5 + (i5 / Integer.MAX_VALUE);
        byte[] bArr3 = new byte[i6];
        int i7 = i4 - 2;
        f98504 = (f98503 + 97) % 128;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (i8 < i7) {
            int i11 = (f98504 + 23) % 128;
            f98503 = i11;
            int i12 = ((bArr[i8] << Ascii.CAN) >>> 8) | ((bArr[i8 + 1] << Ascii.CAN) >>> 16) | ((bArr[i8 + 2] << Ascii.CAN) >>> 24);
            bArr3[i9] = bArr2[i12 >>> 18];
            int i13 = i9 + 1;
            bArr3[i13] = bArr2[(i12 >>> 12) & 63];
            bArr3[i9 + 2] = bArr2[(i12 >>> 6) & 63];
            bArr3[i9 + 3] = bArr2[i12 & 63];
            i10 += 4;
            if (i10 == Integer.MAX_VALUE) {
                int i14 = i11 + 95;
                f98504 = i14 % 128;
                if (i14 % 2 == 0) {
                    bArr3[i9 - 4] = 61;
                    i9 += 6;
                } else {
                    bArr3[i9 + 4] = 10;
                    i9 = i13;
                }
                i10 = 0;
            }
            i8 += 3;
            i9 += 4;
            f98504 = (i11 + InterfaceC13347c3.d.b.f99513d) % 128;
        }
        if (i8 < i4) {
            m92866(bArr, i8, i4 - i8, bArr3, i9, bArr2);
            if (i10 + 4 == Integer.MAX_VALUE) {
                bArr3[i9 + 4] = 10;
                i9++;
            }
            i9 += 4;
        }
        if (!f98507) {
            int i15 = f98504 + 53;
            f98503 = i15 % 128;
            if (i15 % 2 != 0) {
                throw null;
            }
            if (i9 != i6) {
                throw new AssertionError();
            }
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: ｋ */
    private static int m92862(byte[] bArr, byte[] bArr2, int i3, byte[] bArr3) {
        int i4 = f98504;
        int i5 = i4 + 119;
        f98503 = i5 % 128;
        if (i5 % 2 == 0 ? bArr[2] == 61 : bArr[5] == 63) {
            bArr2[i3] = (byte) ((((bArr3[bArr[1]] << Ascii.CAN) >>> 12) | ((bArr3[bArr[0]] << Ascii.CAN) >>> 6)) >>> 16);
            return 1;
        }
        byte b3 = bArr[3];
        if (b3 == 61) {
            int i6 = ((bArr3[bArr[2]] << Ascii.CAN) >>> 18) | ((bArr3[bArr[0]] << Ascii.CAN) >>> 6) | ((bArr3[bArr[1]] << Ascii.CAN) >>> 12);
            bArr2[i3] = (byte) (i6 >>> 16);
            bArr2[i3 + 1] = (byte) (i6 >>> 8);
            f98503 = (i4 + 35) % 128;
            return 2;
        }
        int i7 = ((bArr3[bArr[2]] << Ascii.CAN) >>> 18) | ((bArr3[bArr[0]] << Ascii.CAN) >>> 6) | ((bArr3[bArr[1]] << Ascii.CAN) >>> 12) | ((bArr3[b3] << Ascii.CAN) >>> 24);
        bArr2[i3] = (byte) (i7 >> 16);
        bArr2[i3 + 1] = (byte) (i7 >> 8);
        bArr2[i3 + 2] = (byte) i7;
        return 3;
    }

    /* JADX INFO: renamed from: ｋ */
    public static String m92863(byte[] bArr) {
        int i3 = f98503 + 43;
        f98504 = i3 % 128;
        if (i3 % 2 == 0) {
            m92864(bArr, bArr.length, f98509);
            throw null;
        }
        String strM92864 = m92864(bArr, bArr.length, f98509);
        f98504 = (f98503 + 99) % 128;
        return strM92864;
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92864(byte[] bArr, int i3, byte[] bArr2) {
        byte[] bArrM92861 = m92861(bArr, 0, i3, bArr2);
        String str = new String(bArrM92861, 0, bArrM92861.length);
        f98503 = (f98504 + 1) % 128;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r12 <= 1) goto L23;
     */
    /* JADX INFO: renamed from: ﾇ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m92865(byte[] bArr, int i3, int i4, byte[] bArr2) throws C13213ia {
        byte[] bArr3 = new byte[((i4 * 3) / 4) + 2];
        byte[] bArr4 = new byte[4];
        int i5 = 0;
        int iM92862 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte b3 = (byte) (bArr[i6] & Ascii.DEL);
            byte b4 = bArr2[b3];
            if (b4 < -5) {
                StringBuilder sb = new StringBuilder();
                sb.append(m92858("\ue3ebᕥ\udc6f\uf679\ue3ebᕥ\u0ab1㳙\uf041뀺鱜\ueedaꨒ鴽ʡ瀗\ueca4珋\uef84茈柧綵\ue94f\uf2ba쎇䐶ʯ蚉鴟㙖", (ViewConfiguration.getTapTimeout() >> 16) + 30).intern());
                sb.append(i6);
                sb.append(m92858("\uddbdꬤ", TextUtils.getOffsetBefore("", 0) + 2).intern());
                sb.append((int) bArr[i6]);
                sb.append(m92858("Ꝍ췳\uf128ꀺ稅㤁寚뿦\ud8da\u0cb4", (ViewConfiguration.getScrollDefaultDelay() >> 16) + 9).intern());
                throw new C13213ia(sb.toString());
            }
            if (b4 >= -1) {
                if (b3 == 61) {
                    int i7 = i4 - i6;
                    byte b5 = (byte) (bArr[i4 - 1] & Ascii.DEL);
                    if (i5 != 0) {
                        int i8 = (f98504 + 61) % 128;
                        f98503 = i8;
                        if (i5 != 1) {
                            if (i5 != 3 || i7 <= 2) {
                                if (i5 == 4) {
                                    f98504 = (i8 + InterfaceC13347c3.d.b.f99513d) % 128;
                                }
                                if (b5 != 61 && b5 != 10) {
                                    throw new C13213ia(m92858("נ㑍ꩂ鉸땕㖿\udc6f\uf679旃⬂\t㑒ஃ챊\uef84茈痸렧娈隟旃⬂獦뷰\udc6f\uf679Ｉ蝟\ue5d0퍒獦뷰\ue28e䗓얓剃瞲꜀㋶\udc9e", 39 - Color.green(0)).intern());
                                }
                                break;
                                break;
                            }
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(m92858("\uef6b뭖㩺T娈隟\ue27b豛뤓⣸봆쟁蕠\uf5b2喝핱薧覩寚뿦\u0ab1㳙⨗\u135c仧↔奯鉅솂Śꆏ䂌䝡\ue331掱蝺颌ﻹ\udd5eﺕנ㑍ꩂ鉸땕㖿\udc6f\uf679旃⬂\t㑒ஃ챊槼㢂颌ﻹᲫꚏ\u0ab1㳙鴟㙖", 64 - View.resolveSize(0, 0)).intern());
                            sb2.append(i6);
                            throw new C13213ia(sb2.toString());
                        }
                    }
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(m92858("娈隟旃⬂獦뷰\udc6f\uf679\uef6b뭖㩺T娈隟\ue27b豛뤓⣸봆쟁蕠\uf5b2喝핱ʯ蚉鴟㙖뤓⣸봆쟁颌ﻹᲫꚏ\u0ab1㳙鴟㙖", TextUtils.indexOf("", "", 0) + 40).intern());
                    sb3.append(i6);
                    throw new C13213ia(sb3.toString());
                }
                int i9 = i5 + 1;
                bArr4[i5] = b3;
                if (i9 == 4) {
                    iM92862 += m92862(bArr4, bArr3, iM92862, bArr2);
                    f98504 = (f98503 + 87) % 128;
                    i5 = 0;
                } else {
                    i5 = i9;
                }
            }
        }
        if (i5 != 0) {
            if (i5 == 1) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(m92858("\u0a7a㯯\ue28e䗓刾綢署\ueb0e柧綵띓\ue98a娈隟\ue27b豛徍楩鳥⍆Ꜫ圷봆쟁̶\ua87f槼㢂颌ﻹᲫꚏ\u0ab1㳙鴟㙖", 36 - Color.green(0)).intern());
                sb4.append(i4 - 1);
                throw new C13213ia(sb4.toString());
            }
            bArr4[i5] = 61;
            iM92862 += m92862(bArr4, bArr3, iM92862, bArr2);
        }
        byte[] bArr5 = new byte[iM92862];
        System.arraycopy(bArr3, 0, bArr5, 0, iM92862);
        return bArr5;
    }

    /* JADX INFO: renamed from: ﾇ */
    private static byte[] m92866(byte[] bArr, int i3, int i4, byte[] bArr2, int i5, byte[] bArr3) {
        int i6;
        int i7;
        if (i4 > 0) {
            int i8 = f98503 + 49;
            f98504 = i8 % 128;
            i6 = i8 % 2 == 0 ? (bArr[i3] / 41) >> 73 : (bArr[i3] << Ascii.CAN) >>> 8;
        } else {
            f98503 = (f98504 + 105) % 128;
            i6 = 0;
        }
        if (i4 > 1) {
            i7 = (bArr[i3 + 1] << Ascii.CAN) >>> 16;
            f98504 = (f98503 + InterfaceC13347c3.d.b.f99513d) % 128;
        } else {
            i7 = 0;
        }
        int i9 = i6 | i7 | (i4 > 2 ? (bArr[i3 + 2] << Ascii.CAN) >>> 24 : 0);
        if (i4 == 1) {
            bArr2[i5] = bArr3[i9 >>> 18];
            bArr2[i5 + 1] = bArr3[(i9 >>> 12) & 63];
            bArr2[i5 + 2] = 61;
            bArr2[i5 + 3] = 61;
            return bArr2;
        }
        if (i4 == 2) {
            bArr2[i5] = bArr3[i9 >>> 18];
            bArr2[i5 + 1] = bArr3[(i9 >>> 12) & 63];
            bArr2[i5 + 2] = bArr3[(i9 >>> 6) & 63];
            bArr2[i5 + 3] = 61;
            return bArr2;
        }
        if (i4 != 3) {
            return bArr2;
        }
        bArr2[i5] = bArr3[i9 >>> 18];
        bArr2[i5 + 1] = bArr3[(i9 >>> 12) & 63];
        bArr2[i5 + 2] = bArr3[(i9 >>> 6) & 63];
        bArr2[i5 + 3] = bArr3[i9 & 63];
        return bArr2;
    }

    /* JADX INFO: renamed from: ﾒ */
    private static byte[] m92867(byte[] bArr, int i3) throws C13213ia {
        int i4 = f98504 + 71;
        f98503 = i4 % 128;
        byte[] bArrM92865 = i4 % 2 != 0 ? m92865(bArr, 1, i3, f98508) : m92865(bArr, 0, i3, f98508);
        f98503 = (f98504 + 45) % 128;
        return bArrM92865;
    }
}
