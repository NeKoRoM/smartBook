package com.json.adqualitysdk.sdk.p209i;

import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fv */
/* JADX INFO: loaded from: classes5.dex */
public final class C13153fv implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98193 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98194 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98195 = {23, ';', ']', 'p', 'n', '`', 'a', 'r', 's', 'j', 'd', 'S', 'R', 'Z', 'c', 'k', 'f', 'j', 'n', 'v', 'n', 'i', 'n', 'M', 'K', 'm', 'p', 'n', 'p', 'q', 'r', 's', 'j', 'd', 'I', 'G', 'b', 'j', 's', 'k', 'f', 'j', 'n', 'v', 'v', 'k', 'g', 'L', 'P', 'k', 'g', 175, 180, 163, 165, 174, 174, 175, 163, 179, 170, 164, 165, 178, 161, 168, 179, 177, 164, 161, 'o', 179, 178, 23, '/', '3', '9', 't', '|', 132, Ascii.MAX, 'v', '{', '}', 'v', 'y', 128};

    /* JADX INFO: renamed from: ﾇ */
    private static String m92614(String str, boolean z2, int[] iArr) throws UnsupportedEncodingException {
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
                System.arraycopy(f98195, i3, cArr, 0, i4);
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
        int i3 = f98194 + 93;
        f98193 = i3 % 128;
        String strIntern = (i3 % 2 != 0 ? m92614("\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", true, new int[]{0, 51, 0, 20}) : m92614("\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001", false, new int[]{0, 51, 0, 20})).intern();
        f98194 = (f98193 + 65) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92614(null, true, new int[]{51, 22, 64, 8}).intern(), m92614("\u0000\u0000\u0001", false, new int[]{73, 3, 0, 2}).intern());
        f98194 = (f98193 + 85) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98193 + 25;
        f98194 = i3 % 128;
        if (i3 % 2 != 0) {
            return IronSourceAdQuality.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98194 = (f98193 + 27) % 128;
        String strIntern = m92614("\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", false, new int[]{76, 11, 18, 0}).intern();
        int i3 = f98194 + InterfaceC13347c3.d.b.f99516g;
        f98193 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 42 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13030bg c13030bg = new C13030bg(m92614("\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001", false, new int[]{76, 11, 18, 0}).intern());
        int i3 = f98193 + 17;
        f98194 = i3 % 128;
        if (i3 % 2 != 0) {
            return c13030bg;
        }
        throw null;
    }
}
