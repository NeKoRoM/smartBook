package com.json.adqualitysdk.sdk.p209i;

import com.applovin.exoplayer2.common.base.Ascii;
import com.p346my.target.common.MyTargetManager;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gq */
/* JADX INFO: loaded from: classes5.dex */
public final class C13175gq implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98295 = {135, 264, 259, 257, 260, 260, 244, 253, 265, 259, 265, 262, 247, 259, 256, 218, 235, 267, 267, 266, 267, 262, 229, 238, 265, 259, 265, 262, 263, 238, 240, 272, 234, 234, 267, 262, 'E', 130, '|', 130, Ascii.MAX, 128, 140, 137, 'd', 'g', 136, 134, 135, 129, 'z', Ascii.MAX, 132, 132, Ascii.MAX, 27, '2', '/', ':', 'l', 'f', 'l', 'i', 'j', 'v', 's'};

    /* JADX INFO: renamed from: ﻛ */
    private static int f98296 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98297 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static String m92638(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98295, i3, cArr, 0, i4);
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        int i3 = f98296 + 85;
        f98297 = i3 % 128;
        String strIntern = (i3 % 2 == 0 ? m92638("\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000", true, new int[]{0, 36, 157, 0}) : m92638("\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000", true, new int[]{0, 36, 157, 0})).intern();
        int i4 = f98297 + 1;
        f98296 = i4 % 128;
        if (i4 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92638("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", true, new int[]{36, 19, 22, 0}).intern(), m92638("\u0001\u0001\u0000", false, new int[]{55, 3, 0, 0}).intern());
        int i3 = f98296 + 81;
        f98297 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 72 / 0;
        }
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98296 + 31;
        f98297 = i3 % 128;
        if (i3 % 2 != 0) {
            return MyTargetManager.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98296 = (f98297 + 59) % 128;
        String strIntern = m92638("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000", true, new int[]{58, 8, 0, 0}).intern();
        int i3 = f98297 + 21;
        f98296 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13042bs c13042bs = new C13042bs(m92638("\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000", true, new int[]{58, 8, 0, 0}).intern());
        int i3 = f98297 + 69;
        f98296 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 81 / 0;
        }
        return c13042bs;
    }
}
