package com.json.adqualitysdk.sdk.p209i;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.em */
/* JADX INFO: loaded from: classes10.dex */
public final class C13117em extends AbstractC13115ek {

    /* JADX INFO: renamed from: ﺙ */
    private static int f98072 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static char f98073 = 26267;

    /* JADX INFO: renamed from: ﻛ */
    private static char f98074 = 39629;

    /* JADX INFO: renamed from: ｋ */
    private static int f98075 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static char f98076 = 21541;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98077 = 13414;

    public C13117em(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static String m92577(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13265k.f98996) {
            try {
                char[] cArr2 = new char[cArr.length];
                C13265k.f98995 = 0;
                char[] cArr3 = new char[2];
                while (true) {
                    int i4 = C13265k.f98995;
                    if (i4 < cArr.length) {
                        cArr3[0] = cArr[i4];
                        cArr3[1] = cArr[i4 + 1];
                        int i5 = 58224;
                        for (int i6 = 0; i6 < 16; i6++) {
                            char c3 = cArr3[1];
                            char c4 = cArr3[0];
                            char c5 = (char) (c3 - (((c4 + i5) ^ ((c4 << 4) + f98074)) ^ ((c4 >>> 5) + f98073)));
                            cArr3[1] = c5;
                            cArr3[0] = (char) (c4 - (((c5 >>> 5) + f98076) ^ ((c5 + i5) ^ ((c5 << 4) + f98077))));
                            i5 -= 40503;
                        }
                        int i7 = C13265k.f98995;
                        cArr2[i7] = cArr3[0];
                        cArr2[i7 + 1] = cArr3[1];
                        C13265k.f98995 = i7 + 2;
                    } else {
                        str2 = new String(cArr2, 0, i3);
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
        int i3 = f98075 + 47;
        f98072 = i3 % 128;
        String strIntern = m92577("䈷퀓", i3 % 2 == 0 ? ViewConfiguration.getJumpTapTimeout() + 1 : 1 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern();
        f98075 = (f98072 + 63) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13115ek
    /* JADX INFO: renamed from: ﻛ */
    public final Number mo92576(Number number, Number number2) {
        int i3 = f98075;
        f98072 = (i3 + 29) % 128;
        if ((number instanceof Double) || (number2 instanceof Double)) {
            return Double.valueOf(number.doubleValue() / number2.doubleValue());
        }
        if (!(number instanceof Long)) {
            f98072 = (i3 + 17) % 128;
            if (!(number2 instanceof Long)) {
                return Integer.valueOf(number.intValue() / number2.intValue());
            }
        }
        return Long.valueOf(number.longValue() / number2.longValue());
    }
}
