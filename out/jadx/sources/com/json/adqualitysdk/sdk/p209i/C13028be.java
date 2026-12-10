package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.be */
/* JADX INFO: loaded from: classes3.dex */
public final class C13028be extends AbstractC13025bb {

    /* JADX INFO: renamed from: ﻐ */
    private static int f96912 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96915 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f96914 = {64858, 41560, 17228, 57414, 33143, 9847, 51053};

    /* JADX INFO: renamed from: ﻛ */
    private static long f96913 = -9144114150240919799L;

    public C13028be(String str) {
        super(str);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m91289(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f96914[i4 + i5]) ^ (((long) i5) * f96913)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﺙ */
    public final boolean mo91185() {
        int i3 = (f96912 + 89) % 128;
        f96915 = i3;
        int i4 = i3 + 125;
        f96912 = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻏ */
    public final boolean mo91208() {
        int i3 = f96915 + 105;
        f96912 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 8 / 0;
        }
        return true;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﻐ */
    final Map<String, AbstractC13025bb.a> mo91186() {
        HashMap map = new HashMap();
        f96915 = (f96912 + 27) % 128;
        return map;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    final Class mo91187(String str) {
        int i3 = (f96915 + 9) % 128;
        f96912 = i3;
        f96915 = (i3 + 65) % 128;
        return null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13025bb
    /* JADX INFO: renamed from: ﾇ */
    public final String mo91188() {
        char cGreen;
        int iIndexOf;
        int gidForName;
        int i3 = f96915 + 23;
        f96912 = i3 % 128;
        if (i3 % 2 != 0) {
            cGreen = (char) (Color.green(1) * 64799);
            iIndexOf = 74 - TextUtils.indexOf((CharSequence) "", (char) 24, 1, 1);
            gidForName = (-1) / Process.getGidForName("");
        } else {
            cGreen = (char) (64799 - Color.green(0));
            iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 8;
            gidForName = (-1) - Process.getGidForName("");
        }
        return m91289(cGreen, iIndexOf, gidForName).intern();
    }
}
