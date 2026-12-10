package com.json.adqualitysdk.sdk.p209i;

import android.view.ViewConfiguration;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ex */
/* JADX INFO: loaded from: classes3.dex */
public final class C13128ex extends AbstractC13115ek {

    /* JADX INFO: renamed from: ｋ */
    private static int f98110 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static long f98111 = -3495691581044012604L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98112 = 1;

    public C13128ex(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ﻐ */
    private static String m92587(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13131f.f98117) {
            try {
                C13131f.f98116 = i3;
                char[] cArr2 = new char[cArr.length];
                C13131f.f98118 = 0;
                while (true) {
                    int i4 = C13131f.f98118;
                    if (i4 < cArr.length) {
                        cArr2[i4] = (char) (((long) (cArr[i4] ^ (C13131f.f98116 * i4))) ^ f98111);
                        C13131f.f98118++;
                    } else {
                        str2 = new String(cArr2);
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
        f98112 = (f98110 + 63) % 128;
        String strIntern = m92587("䧡", 52667 - (ViewConfiguration.getJumpTapTimeout() >> 16)).intern();
        int i3 = f98110 + 49;
        f98112 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13115ek
    /* JADX INFO: renamed from: ﻛ */
    public final Number mo92576(Number number, Number number2) {
        int i3 = f98110 + 25;
        int i4 = i3 % 128;
        f98112 = i4;
        if (i3 % 2 == 0) {
            boolean z2 = number instanceof Double;
            throw null;
        }
        if (!(number instanceof Double)) {
            int i5 = i4 + 51;
            f98110 = i5 % 128;
            if (i5 % 2 != 0) {
                boolean z3 = number2 instanceof Double;
                throw null;
            }
            if (!(number2 instanceof Double)) {
                if ((number instanceof Long) || (number2 instanceof Long)) {
                    return Long.valueOf(number.longValue() % number2.longValue());
                }
                Integer numValueOf = Integer.valueOf(number.intValue() % number2.intValue());
                int i6 = f98110 + 13;
                f98112 = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 96 / 0;
                }
                return numValueOf;
            }
        }
        Double dValueOf = Double.valueOf(number.doubleValue() % number2.doubleValue());
        f98112 = (f98110 + 21) % 128;
        return dValueOf;
    }
}
