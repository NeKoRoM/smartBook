package com.json.adqualitysdk.sdk.p209i;

import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.json.InterfaceC13347c3;
import com.smaato.sdk.core.SmaatoSdk;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gp */
/* JADX INFO: loaded from: classes8.dex */
public final class C13174gp implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static char[] f98291 = {'c', 'o', 'm', '.', 's', 'a', 't', 'd', 'k', 'r', 'e', 'S', 'n', '/', '7', '0'};

    /* JADX INFO: renamed from: ﻛ */
    private static int f98292 = 1;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98293 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98294 = 4;

    /* JADX INFO: renamed from: ｋ */
    private static String m92637(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98291;
                char c3 = f98294;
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

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98293 = (f98292 + 85) % 128;
        String strIntern = m92637(TextUtils.indexOf("", "", 0) + 29, (byte) (36 - View.MeasureSpec.getMode(0)), "\u0001\u0002\u0003\u0000\u0006\u0000\u0085\u0085\u0005\u0002\u0000\u0007\u0004\u000b\u0000\u0001\u0005\r\u000b\u0002\n\u0003\u0085\u0085\u0005\u0002\u000f\u000b\u008f").intern();
        f98292 = (f98293 + 53) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92637(17 - View.getDefaultSize(0, 0), (byte) (3 - (ViewConfiguration.getScrollBarSize() >> 8)), "\u0001\u0002qq\b\u0002\u0005\u0002\b\u0005\f\u0005\u0001\u0006\u0006\u0007r").intern(), m92637((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 3, (byte) (12 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), "\u000f\u0002<").intern());
        f98293 = (f98292 + 61) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98293 + 35) % 128;
        f98292 = i3;
        int i4 = i3 + 27;
        f98293 = i4 % 128;
        if (i4 % 2 == 0) {
            return SmaatoSdk.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98292 = (f98293 + 125) % 128;
        String strIntern = m92637(6 - KeyEvent.keyCodeFromString(""), (byte) (110 - TextUtils.indexOf("", "", 0, 0)), "\u0006\u0000ÏÏ\u0005\u0002").intern();
        f98292 = (f98293 + 9) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13047bx c13047bx = new C13047bx(m92637(TextUtils.lastIndexOf("", '0') + 7, (byte) ((ViewConfiguration.getJumpTapTimeout() >> 16) + InterfaceC13347c3.d.b.f99517h), "\u0006\u0000ÏÏ\u0005\u0002").intern());
        int i3 = f98292 + 37;
        f98293 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13047bx;
        }
        throw null;
    }
}
