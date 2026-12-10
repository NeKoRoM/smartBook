package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.View;
import com.json.InterfaceC13347c3;
import com.json.adqualitysdk.sdk.ISAdQualityDeviceIdType;
import io.appmetrica.analytics.BuildConfig;
import java.util.HashMap;
import java.util.Map;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.al */
/* JADX INFO: loaded from: classes3.dex */
public final class C13008al {

    /* JADX INFO: renamed from: ﭖ */
    private static int f96462 = 0;

    /* JADX INFO: renamed from: ﭴ */
    private static int f96463 = 1;

    /* JADX INFO: renamed from: ﭸ */
    private static char f96464 = 10969;

    /* JADX INFO: renamed from: ﺙ */
    private static int f96465;

    /* JADX INFO: renamed from: ﻏ */
    private static long f96466;

    /* JADX INFO: renamed from: ﮐ */
    private ISAdQualityDeviceIdType f96467;

    /* JADX INFO: renamed from: ﻐ */
    private String f96470 = "";

    /* JADX INFO: renamed from: ﾒ */
    private String f96474 = m90934("\u0000\u0000\u0000\u0000", "蔶狀킒貒왜僣░", "⒨㟆̓䉭", (char) View.resolveSizeAndState(0, 0, 0), 322422307 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)).intern();

    /* JADX INFO: renamed from: ﾇ */
    private boolean f96473 = true;

    /* JADX INFO: renamed from: ｋ */
    private String f96472 = "";

    /* JADX INFO: renamed from: ﻛ */
    private boolean f96471 = false;

    /* JADX INFO: renamed from: ﱡ */
    private Map<String, String> f96469 = new HashMap();

    /* JADX INFO: renamed from: ﱟ */
    private boolean f96468 = false;

    /* JADX INFO: renamed from: ﾒ */
    private static String m90934(String str, String str2, String str3, char c3, int i3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr3.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96466) ^ ((long) f96465)) ^ ((long) f96464));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    /* JADX INFO: renamed from: ﮐ */
    public final void m90935() {
        int i3 = f96463 + 11;
        int i4 = i3 % 128;
        f96462 = i4;
        int i5 = i3 % 2;
        this.f96468 = true;
        f96463 = (i4 + 13) % 128;
    }

    /* JADX INFO: renamed from: ﱟ */
    public final ISAdQualityDeviceIdType m90936() {
        int i3 = f96462 + 5;
        f96463 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f96467;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﱡ */
    public final boolean m90937() {
        int i3 = f96462 + 29;
        f96463 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f96468;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﻏ */
    public final Map<String, String> m90938() {
        int i3 = f96463 + 23;
        int i4 = i3 % 128;
        f96462 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        Map<String, String> map = this.f96469;
        f96463 = (i4 + 99) % 128;
        return map;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final String m90939() {
        int i3 = f96462 + 5;
        f96463 = i3 % 128;
        if (i3 % 2 != 0) {
            return this.f96470;
        }
        int i4 = 11 / 0;
        return this.f96470;
    }

    /* JADX INFO: renamed from: ﻐ */
    public final void m90940(String str) {
        int i3 = f96463;
        int i4 = i3 + 117;
        f96462 = i4 % 128;
        int i5 = i4 % 2;
        this.f96472 = str;
        if (i5 != 0) {
            throw null;
        }
        int i6 = i3 + 7;
        f96462 = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized String m90941() {
        int i3 = f96462 + 73;
        f96463 = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        return this.f96474;
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m90942(ISAdQualityDeviceIdType iSAdQualityDeviceIdType) {
        int i3 = f96463 + 89;
        f96462 = i3 % 128;
        int i4 = i3 % 2;
        this.f96467 = iSAdQualityDeviceIdType;
        if (i4 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final synchronized void m90943(String str) {
        int i3 = (f96462 + 117) % 128;
        f96463 = i3;
        this.f96474 = str;
        int i4 = i3 + 67;
        f96462 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public final void m90944(boolean z2) {
        int i3 = (f96463 + 31) % 128;
        f96462 = i3;
        this.f96473 = z2;
        int i4 = i3 + 31;
        f96463 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public final String m90945() {
        int i3 = f96463 + 99;
        f96462 = i3 % 128;
        if (i3 % 2 == 0) {
            return this.f96472;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ｋ */
    public final void m90946(String str) {
        int i3 = (f96462 + 49) % 128;
        f96463 = i3;
        this.f96470 = str;
        f96462 = (i3 + 19) % 128;
    }

    /* JADX INFO: renamed from: ﾇ */
    public final boolean m90947() {
        boolean z2;
        int i3 = f96462 + 79;
        int i4 = i3 % 128;
        f96463 = i4;
        if (i3 % 2 == 0) {
            z2 = this.f96471;
            int i5 = 89 / 0;
        } else {
            z2 = this.f96471;
        }
        int i6 = i4 + 49;
        f96462 = i6 % 128;
        if (i6 % 2 == 0) {
            return z2;
        }
        throw null;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m90948(Map<String, String> map) {
        int i3 = f96462 + 71;
        int i4 = i3 % 128;
        f96463 = i4;
        int i5 = i3 % 2;
        this.f96469 = map;
        if (i5 == 0) {
            int i6 = 80 / 0;
        }
        f96462 = (i4 + 33) % 128;
    }

    /* JADX INFO: renamed from: ﾒ */
    public final void m90949(boolean z2) {
        int i3 = f96462;
        this.f96471 = z2;
        int i4 = i3 + 43;
        f96463 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public final boolean m90950() {
        int i3 = f96462 + InterfaceC13347c3.d.b.f99513d;
        int i4 = i3 % 128;
        f96463 = i4;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z2 = this.f96473;
        f96462 = (i4 + BuildConfig.API_LEVEL) % 128;
        return z2;
    }
}
