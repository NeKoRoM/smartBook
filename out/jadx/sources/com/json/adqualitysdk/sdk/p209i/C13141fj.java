package com.json.adqualitysdk.sdk.p209i;

import android.os.SystemClock;
import android.text.TextUtils;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.fj */
/* JADX INFO: loaded from: classes9.dex */
public final class C13141fj extends AbstractC13149fr {

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98140 = {'c', 'o', 'n', 't', 'i', 'u', 'e', ';', 'd'};

    /* JADX INFO: renamed from: ｋ */
    private static char f98141 = 3;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98142 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98143 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static String m92597(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98140;
                char c3 = f98141;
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

    public final String toString() {
        f98142 = (f98143 + 39) % 128;
        String strIntern = m92597((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 8, (byte) (61 - TextUtils.getCapsMode("", 0, 0)), "\u0001\u0002\u0000\u0005\u0005\u0001\u0003\bx").intern();
        f98143 = (f98142 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.AbstractC13149fr
    /* JADX INFO: renamed from: ﻛ */
    public final C13098du mo92596(C13094dq c13094dq, C13059ci c13059ci) {
        C13098du c13098du = new C13098du(null);
        c13098du.m92530();
        int i3 = f98143 + InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL;
        f98142 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 56 / 0;
        }
        return c13098du;
    }
}
