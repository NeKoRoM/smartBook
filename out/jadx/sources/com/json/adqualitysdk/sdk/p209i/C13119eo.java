package com.json.adqualitysdk.sdk.p209i;

import android.view.KeyEvent;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.eo */
/* JADX INFO: loaded from: classes4.dex */
public final class C13119eo extends AbstractC13118en {

    /* JADX INFO: renamed from: ﻐ */
    private static long f98078 = 6746711216542855982L;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98079 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98080;

    public C13119eo(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92579(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98078, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98078));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13109ee
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92564() {
        int i3 = f98080 + 85;
        f98079 = i3 % 128;
        if (i3 % 2 != 0) {
            return m92579("ډڴᅖ≅ॏᴹ", KeyEvent.keyCodeFromString("")).intern();
        }
        m92579("ډڴᅖ≅ॏᴹ", KeyEvent.keyCodeFromString("")).intern();
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ｋ */
    final boolean mo92573(Object obj, Object obj2) {
        int i3 = f98079;
        int i4 = i3 + 1;
        f98080 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (obj == obj2) {
            f98080 = (i3 + 75) % 128;
            return true;
        }
        f98080 = (i3 + 77) % 128;
        return false;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾇ */
    final boolean mo92574(String str, String str2) {
        f98080 = (f98079 + 11) % 128;
        boolean zEquals = str.equals(str2);
        f98080 = (f98079 + 59) % 128;
        return zEquals;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo92578(int i3) {
        int i4 = f98079 + 47;
        int i5 = i4 % 128;
        f98080 = i5;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (i3 != 0) {
            return false;
        }
        f98079 = (i5 + 97) % 128;
        return true;
    }
}
