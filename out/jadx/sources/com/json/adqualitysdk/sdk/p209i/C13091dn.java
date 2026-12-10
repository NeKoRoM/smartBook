package com.json.adqualitysdk.sdk.p209i;

import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.dn */
/* JADX INFO: loaded from: classes12.dex */
public final class C13091dn {

    /* JADX INFO: renamed from: ﮉ */
    private static int f97916 = 1;

    /* JADX INFO: renamed from: ﮐ */
    private static char[] f97917 = {382, 377, 360, 375, 364, 362, 374, 372, 373, 383, 379, 361, 381, 368, 380, 378, 332, 337};

    /* JADX INFO: renamed from: ﱟ */
    private static boolean f97918 = true;

    /* JADX INFO: renamed from: ﱡ */
    private static int f97919 = 263;

    /* JADX INFO: renamed from: ﺙ */
    private static boolean f97920 = true;

    /* JADX INFO: renamed from: ﻏ */
    private static int f97921;

    /* JADX INFO: renamed from: ﻐ */
    private boolean f97922;

    /* JADX INFO: renamed from: ﻛ */
    private String f97923;

    /* JADX INFO: renamed from: ｋ */
    private String f97924;

    /* JADX INFO: renamed from: ﾇ */
    private String f97925;

    /* JADX INFO: renamed from: ﾒ */
    private String f97926;

    public C13091dn(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f97923 = jSONObject.optString(m92487(null, null, 127 - ((Process.getThreadPriority(0) + 20) >> 6), "\u0082\u0085\u0084\u0084\u0083\u0082\u0081").intern());
            this.f97924 = jSONObject.optString(m92487(null, null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0089\u0087\u0088\u0088\u0087\u0086").intern());
            this.f97925 = jSONObject.optString(m92487(null, null, 127 - KeyEvent.normalizeMetaState(0), "\u0083\u0082\u008b\u008a\u0085").intern());
            this.f97926 = jSONObject.optString(m92487(null, null, 127 - TextUtils.indexOf("", ""), "\u0081\u0085\u008e\u008d\u008c\u0085\u0081").intern());
            this.f97922 = jSONObject.optBoolean(m92487(null, null, ((byte) KeyEvent.getModifierMetaStateMask()) + 128, "\u0090\u0092\u0083\u0082\u008b\u008a\u0091\u0085\u0090\u008f").intern());
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92487(String str, int[] iArr, int i3, String str2) throws UnsupportedEncodingException {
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
                char[] cArr2 = f97917;
                int i4 = f97919;
                if (f97918) {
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
                if (f97920) {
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

    /* JADX INFO: renamed from: ﻐ */
    public final boolean m92488() {
        int i3 = (f97921 + 123) % 128;
        f97916 = i3;
        boolean z2 = this.f97922;
        int i4 = i3 + 17;
        f97921 = i4 % 128;
        if (i4 % 2 == 0) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final String m92489() {
        int i3 = f97921;
        int i4 = i3 + 119;
        f97916 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        String str = this.f97924;
        f97916 = (i3 + 39) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m92490() {
        int i3 = (f97921 + 83) % 128;
        f97916 = i3;
        String str = this.f97925;
        f97921 = (i3 + 89) % 128;
        return str;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final String m92491() {
        int i3 = f97921 + 41;
        f97916 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97923;
        }
        int i4 = 52 / 0;
        return this.f97923;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final String m92492() {
        int i3 = f97921 + 97;
        f97916 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f97926;
        }
        throw null;
    }
}
