package com.json.adqualitysdk.sdk.p209i;

import android.view.ViewConfiguration;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.eu */
/* JADX INFO: loaded from: classes10.dex */
public final class C13125eu extends AbstractC13115ek {

    /* JADX INFO: renamed from: ﻛ */
    private static long f98095 = 2435869614871768589L;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98096 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98097 = 1;

    public C13125eu(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92584(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98095, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98095));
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
        f98096 = (f98097 + 59) % 128;
        String strIntern = m92584("◀◭⩒㻠\uf682", 1 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern();
        f98096 = (f98097 + 105) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13115ek
    /* JADX INFO: renamed from: ﻛ */
    public final Number mo92576(Number number, Number number2) {
        if ((number instanceof Double) || (number2 instanceof Double)) {
            Double dValueOf = Double.valueOf(number.doubleValue() - number2.doubleValue());
            int i3 = f98096 + 5;
            f98097 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 82 / 0;
            }
            return dValueOf;
        }
        if (!(number instanceof Long)) {
            int i5 = f98096 + BuildConfig.API_LEVEL;
            f98097 = i5 % 128;
            if (i5 % 2 == 0) {
                boolean z2 = number2 instanceof Long;
                throw null;
            }
            if (!(number2 instanceof Long)) {
                return Integer.valueOf(number.intValue() - number2.intValue());
            }
        }
        return Long.valueOf(number.longValue() - number2.longValue());
    }
}
