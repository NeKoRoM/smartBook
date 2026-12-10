package com.json.adqualitysdk.sdk.p209i;

import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import com.chartboost.sdk.Chartboost;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fy */
/* JADX INFO: loaded from: classes7.dex */
public final class C13156fy implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﱡ */
    private static int f98208 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static int f98209 = 147;

    /* JADX INFO: renamed from: ﻛ */
    private static boolean f98210 = true;

    /* JADX INFO: renamed from: ｋ */
    private static boolean f98211 = true;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f98212 = {246, 258, 256, 193, 251, 244, 261, 263, 245, 262, 247, 254, 214, 257, 248, 194, 202, 195};

    /* JADX INFO: renamed from: ﾒ */
    private static int f98213;

    /* JADX INFO: renamed from: ﻐ */
    private static String m92618(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f98212;
                int i4 = f98209;
                if (f98210) {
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
                if (f98211) {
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98208 = (f98213 + 97) % 128;
        String strIntern = m92618(null, null, 175 - AndroidCharacter.getMirror('0'), "\u0088\u008a\u0082\u0082\u0089\u0088\u0087\u0086\u0085\u008d\u0084\u008c\u008b\u008a\u0084\u0088\u008a\u0082\u0082\u0089\u0088\u0087\u0086\u0085\u0081\u0084\u0083\u0082\u0081").intern();
        f98208 = (f98213 + 75) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92618(null, null, TextUtils.indexOf("", "") + 127, "\u0088\u008a\u0082\u0082\u0089\u0088\u0087\u0086\u0085\u0081\u0090\u008a\u0087\u0082\u0088\u0081\u008f\u008e\u008e\u0082\u0081").intern(), m92618(null, null, 127 - View.resolveSizeAndState(0, 0, 0), "\u0092\u0084\u0091").intern());
        int i3 = f98208 + 53;
        f98213 = i3 % 128;
        if (i3 % 2 == 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98213 + 37) % 128;
        f98208 = i3;
        int i4 = i3 + 125;
        f98213 = i4 % 128;
        if (i4 % 2 == 0) {
            return Chartboost.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int i3 = f98213 + 41;
        f98208 = i3 % 128;
        String strIntern = m92618(null, null, i3 % 2 == 0 ? 8 - TextUtils.lastIndexOf("", 'E', 1, 0) : 126 - TextUtils.lastIndexOf("", '0', 0, 0), "\u0088\u008a\u0082\u0082\u0089\u0088\u0087\u0086\u0085\u0081").intern();
        int i4 = f98208 + 29;
        f98213 = i4 % 128;
        if (i4 % 2 == 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13036bm c13036bm = new C13036bm(m92618(null, null, View.MeasureSpec.getSize(0) + 127, "\u0088\u008a\u0082\u0082\u0089\u0088\u0087\u0086\u0085\u0081").intern());
        f98213 = (f98208 + 73) % 128;
        return c13036bm;
    }
}
