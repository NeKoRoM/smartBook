package com.json.adqualitysdk.sdk.p209i;

import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.az */
/* JADX INFO: loaded from: classes3.dex */
public final class C13022az extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻏ */
    private static int f96790 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f96791 = 210;

    /* JADX INFO: renamed from: ﻛ */
    private static int f96792 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f96793 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f96794 = {279, 288, 275, 276, 286, 278};

    /* JADX INFO: renamed from: ﾒ */
    private static boolean f96795 = true;

    public C13022az(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m91184(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13273o.f99039) {
            try {
                char[] cArr2 = f96794;
                int i4 = f96791;
                if (f96793) {
                    int length = bArr.length;
                    C13273o.f99038 = length;
                    char[] cArr3 = new char[length];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i5 = C13273o.f99037;
                        int i6 = C13273o.f99038 - 1;
                        int i7 = C13273o.f99037;
                        cArr3[i5] = (char) (cArr2[bArr[i6 - i7] + i3] - i4);
                        C13273o.f99037 = i7 + 1;
                    }
                    return new String(cArr3);
                }
                if (f96795) {
                    int length2 = cArr.length;
                    C13273o.f99038 = length2;
                    char[] cArr4 = new char[length2];
                    C13273o.f99037 = 0;
                    while (C13273o.f99037 < C13273o.f99038) {
                        int i8 = C13273o.f99037;
                        int i9 = C13273o.f99038 - 1;
                        int i10 = C13273o.f99037;
                        cArr4[i8] = (char) (cArr2[cArr[i9 - i10] - i3] - i4);
                        C13273o.f99037 = i10 + 1;
                    }
                    return new String(cArr4);
                }
                int length3 = iArr.length;
                C13273o.f99038 = length3;
                char[] cArr5 = new char[length3];
                C13273o.f99037 = 0;
                while (C13273o.f99037 < C13273o.f99038) {
                    int i11 = C13273o.f99037;
                    int i12 = C13273o.f99038 - 1;
                    int i13 = C13273o.f99037;
                    cArr5[i11] = (char) (cArr2[iArr[i12 - i13] - i3] - i4);
                    C13273o.f99037 = i13 + 1;
                }
                return new String(cArr5);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﺙ */
    public final boolean mo91185() {
        int i3 = (f96790 + 55) % 128;
        f96792 = i3;
        int i4 = i3 + 69;
        f96790 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return true;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        f96790 = (f96792 + 25) % 128;
        return map;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        f96790 = (f96792 + 55) % 128;
        return null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        int i3 = f96792 + InterfaceC13347c3.d.b.f99513d;
        f96790 = i3 % 128;
        String strIntern = m91184((String) null, (int[]) null, i3 % 2 == 0 ? 79 - (ViewConfiguration.getKeyRepeatTimeout() >>> 44) : 127 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), "\u0086\u0081\u0085\u0084\u0083\u0082\u0081").intern();
        f96790 = (f96792 + 61) % 128;
        return strIntern;
    }
}
