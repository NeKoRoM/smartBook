package com.json.adqualitysdk.sdk.p209i;

import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.hi */
/* JADX INFO: loaded from: classes7.dex */
public enum EnumC13194hi {
    f98403(-1),
    f98400(0),
    f98404(1),
    f98401(2),
    f98402(3),
    f98398(4),
    f98396(5),
    f98397(6),
    f98399(7);


    /* JADX INFO: renamed from: ﭖ */
    private static char[] f98392 = null;

    /* JADX INFO: renamed from: ﮉ */
    private static int f98394 = 1;

    /* JADX INFO: renamed from: ﮌ */
    private static int f98395;

    /* JADX INFO: renamed from: ﱟ */
    private final int f98405;

    static {
        m92664();
        int i3 = f98394 + InterfaceC13347c3.d.b.f99518i;
        f98395 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    EnumC13194hi(int i3) {
        this.f98405 = i3;
    }

    public static EnumC13194hi valueOf(String str) {
        int i3 = f98395 + 19;
        f98394 = i3 % 128;
        if (i3 % 2 != 0) {
            return (EnumC13194hi) Enum.valueOf(EnumC13194hi.class, str);
        }
        Enum.valueOf(EnumC13194hi.class, str);
        throw null;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC13194hi[] valuesCustom() {
        f98395 = (f98394 + 65) % 128;
        EnumC13194hi[] enumC13194hiArr = (EnumC13194hi[]) values().clone();
        int i3 = f98394 + 5;
        f98395 = i3 % 128;
        if (i3 % 2 == 0) {
            return enumC13194hiArr;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻐ */
    static void m92664() {
        f98392 = new char[]{'*', 'Q', 'L', 'L', 'N', 'S', 'R', '\"', 'I', 'N', 'G', 'E', 'K', '(', 'H', 'B', 'G', 'F', 'D', 'F', 'R', 'V', 'G', 'G', 'I', ' ', 'G', 'G', 'M', 'T', 'N', 'V', 'T', 'F', '*', 'N', 'F', 'F', 'T', 'Y', 'L', 'I', 'Q', '\"', 'I', 'G', 'G', 'V', 'W', 'P', 'H', '*', 'K', 'D', 'K', 'M', 'F', '\'', 'R', 'P', 'P', '_', 'Z', 'R', 'P', 'R', 'S', '\"', 'F', 'T', 'R', 'H', 'H', 'I', 'Q', 'K'};
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92665(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
        String str2;
        Object bytes = str;
        if (str != null) {
            bytes = str.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        synchronized (C13158g.f98230) {
            try {
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = iArr[2];
                int i6 = iArr[3];
                char[] cArr = new char[i4];
                System.arraycopy(f98392, i3, cArr, 0, i4);
                if (bArr != null) {
                    char[] cArr2 = new char[i4];
                    C13158g.f98229 = 0;
                    char c3 = 0;
                    while (true) {
                        int i7 = C13158g.f98229;
                        if (i7 >= i4) {
                            break;
                        }
                        if (bArr[i7] == 1) {
                            cArr2[i7] = (char) (((cArr[i7] << 1) + 1) - c3);
                        } else {
                            cArr2[i7] = (char) ((cArr[i7] << 1) - c3);
                        }
                        c3 = cArr2[i7];
                        C13158g.f98229 = i7 + 1;
                    }
                    cArr = cArr2;
                }
                if (i6 > 0) {
                    char[] cArr3 = new char[i4];
                    System.arraycopy(cArr, 0, cArr3, 0, i4);
                    int i8 = i4 - i6;
                    System.arraycopy(cArr3, 0, cArr, i8, i6);
                    System.arraycopy(cArr3, i6, cArr, 0, i8);
                }
                if (z2) {
                    char[] cArr4 = new char[i4];
                    C13158g.f98229 = 0;
                    while (true) {
                        int i9 = C13158g.f98229;
                        if (i9 >= i4) {
                            break;
                        }
                        cArr4[i9] = cArr[(i4 - i9) - 1];
                        C13158g.f98229 = i9 + 1;
                    }
                    cArr = cArr4;
                }
                if (i5 > 0) {
                    C13158g.f98229 = 0;
                    while (true) {
                        int i10 = C13158g.f98229;
                        if (i10 >= i4) {
                            break;
                        }
                        cArr[i10] = (char) (cArr[i10] - iArr[2]);
                        C13158g.f98229 = i10 + 1;
                    }
                }
                str2 = new String(cArr);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static EnumC13194hi m92666(int i3) {
        int i4 = f98395;
        int i5 = i4 + 45;
        f98394 = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
        switch (i3) {
            case -1:
                return f98403;
            case 0:
                return f98400;
            case 1:
                return f98404;
            case 2:
                return f98401;
            case 3:
                return f98402;
            case 4:
                return f98398;
            case 5:
                return f98396;
            case 6:
                return f98397;
            case 7:
                return f98399;
            default:
                int i6 = i4 + 85;
                f98394 = i6 % 128;
                if (i6 % 2 != 0) {
                    return null;
                }
                throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public final int m92667() {
        int i3 = f98395;
        int i4 = this.f98405;
        int i5 = i3 + 79;
        f98394 = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }
}
