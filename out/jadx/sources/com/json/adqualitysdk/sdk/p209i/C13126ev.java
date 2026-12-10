package com.json.adqualitysdk.sdk.p209i;

import android.util.TypedValue;
import android.view.ViewConfiguration;
import com.json.C13832nb;
import io.appmetrica.analytics.BuildConfig;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ev */
/* JADX INFO: loaded from: classes9.dex */
public final class C13126ev extends AbstractC13118en {

    /* JADX INFO: renamed from: ﻐ */
    private static char f98098 = 2;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98099 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98100 = {'!', C13832nb.f102278T, '\"', '#'};

    /* JADX INFO: renamed from: ﾇ */
    private static int f98101;

    public C13126ev(AbstractC13103dz abstractC13103dz, AbstractC13103dz abstractC13103dz2, C13090dm c13090dm) {
        super(abstractC13103dz, abstractC13103dz2, c13090dm);
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m92585(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98100;
                char c3 = f98098;
                char[] cArr3 = new char[i3];
                if (i3 % 2 != 0) {
                    i3--;
                    cArr3[i3] = (char) (cArr[i3] - b3);
                }
                if (i3 > 1) {
                    C13185h.f98356 = 0;
                    while (true) {
                        int i4 = C13185h.f98356;
                        if (i4 >= i3) {
                            break;
                        }
                        C13185h.f98355 = cArr[i4];
                        C13185h.f98358 = cArr[C13185h.f98356 + 1];
                        if (C13185h.f98355 == C13185h.f98358) {
                            cArr3[C13185h.f98356] = (char) (C13185h.f98355 - b3);
                            cArr3[C13185h.f98356 + 1] = (char) (C13185h.f98358 - b3);
                        } else {
                            C13185h.f98359 = C13185h.f98355 / c3;
                            C13185h.f98354 = C13185h.f98355 % c3;
                            C13185h.f98357 = C13185h.f98358 / c3;
                            C13185h.f98352 = C13185h.f98358 % c3;
                            if (C13185h.f98354 == C13185h.f98352) {
                                C13185h.f98359 = ((C13185h.f98359 + c3) - 1) % c3;
                                C13185h.f98357 = ((C13185h.f98357 + c3) - 1) % c3;
                                int i5 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i6 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i7 = C13185h.f98356;
                                cArr3[i7] = cArr2[i5];
                                cArr3[i7 + 1] = cArr2[i6];
                            } else if (C13185h.f98359 == C13185h.f98357) {
                                C13185h.f98354 = ((C13185h.f98354 + c3) - 1) % c3;
                                C13185h.f98352 = ((C13185h.f98352 + c3) - 1) % c3;
                                int i8 = (C13185h.f98359 * c3) + C13185h.f98354;
                                int i9 = (C13185h.f98357 * c3) + C13185h.f98352;
                                int i10 = C13185h.f98356;
                                cArr3[i10] = cArr2[i8];
                                cArr3[i10 + 1] = cArr2[i9];
                            } else {
                                int i11 = (C13185h.f98359 * c3) + C13185h.f98352;
                                int i12 = (C13185h.f98357 * c3) + C13185h.f98354;
                                int i13 = C13185h.f98356;
                                cArr3[i13] = cArr2[i11];
                                cArr3[i13 + 1] = cArr2[i12];
                            }
                        }
                        C13185h.f98356 += 2;
                    }
                }
                str2 = new String(cArr3);
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13109ee
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92564() {
        f98101 = (f98099 + 41) % 128;
        String strIntern = m92585((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2, (byte) (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0001\u0000").intern();
        int i3 = f98099 + 83;
        f98101 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 92 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ｋ */
    final boolean mo92573(Object obj, Object obj2) {
        int i3 = f98101;
        int i4 = i3 + 69;
        f98099 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (obj != obj2) {
            return true;
        }
        f98099 = (i3 + 97) % 128;
        return false;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾇ */
    final boolean mo92574(String str, String str2) {
        f98101 = (f98099 + 67) % 128;
        if (!str.equals(str2)) {
            return true;
        }
        int i3 = f98099 + BuildConfig.API_LEVEL;
        f98101 = i3 % 128;
        if (i3 % 2 == 0) {
            return false;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13118en
    /* JADX INFO: renamed from: ﾒ */
    final boolean mo92578(int i3) {
        int i4 = (f98099 + 19) % 128;
        f98101 = i4;
        if (i3 == 0) {
            return false;
        }
        int i5 = i4 + 53;
        f98099 = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return true;
    }
}
