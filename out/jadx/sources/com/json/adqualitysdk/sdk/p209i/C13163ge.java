package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fyber.FairBid;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ge */
/* JADX INFO: loaded from: classes4.dex */
public final class C13163ge implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻛ */
    private static int f98245 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98246 = {'c', 'o', 'm', '.', 'f', 'y', 'b', 'e', 'r', 'F', 'a', 'i', 'B', 'd', 'n', 't', 's', '/', '7', '0', 'g', 'h', 'j', 'k', 'l'};

    /* JADX INFO: renamed from: ﾇ */
    private static int f98247 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static char f98248 = 5;

    /* JADX INFO: renamed from: ﻐ */
    private static String m92625(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98246;
                char c3 = f98248;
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
        int iIndexOf;
        byte trimmedLength;
        int i3 = f98247 + 67;
        f98245 = i3 % 128;
        if (i3 % 2 != 0) {
            iIndexOf = 43 % TextUtils.indexOf("", "");
            trimmedLength = (byte) (102 % TextUtils.getTrimmedLength(""));
        } else {
            iIndexOf = 17 - TextUtils.indexOf("", "");
            trimmedLength = (byte) (16 - TextUtils.getTrimmedLength(""));
        }
        String strIntern = m92625(iIndexOf, trimmedLength, "\u0001\u0002\u0003\u0004\u0000\t\u0007\b\r\b\u0005\u000e\r\u0006\r\ft").intern();
        f98245 = (f98247 + 7) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92625(18 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (byte) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 89), "\u0001\u0002ÇÇ\u0005\u0002\u0010\u0000\u0006\u0012\u0013\u0002\u000b\f\t\u0007\f\u000e").intern(), m92625(3 - View.resolveSize(0, 0), (byte) (83 - Color.blue(0)), "\u0017\b\u0083").intern());
        int i3 = f98247 + 83;
        f98245 = i3 % 128;
        if (i3 % 2 == 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98247 + 45) % 128;
        f98245 = i3;
        f98247 = (i3 + 63) % 128;
        return FairBid.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98247 = (f98245 + 97) % 128;
        String strIntern = m92625(Color.alpha(0) + 7, (byte) (TextUtils.getCapsMode("", 0, 0) + 85), "\u0000\u000e\r\u0006\u000b\u0010¹").intern();
        int i3 = f98245 + 85;
        f98247 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13035bl c13035bl = new C13035bl(m92625(7 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (byte) (85 - ExpandableListView.getPackedPositionType(0L)), "\u0000\u000e\r\u0006\u000b\u0010¹").intern());
        int i3 = f98247 + 43;
        f98245 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 65 / 0;
        }
        return c13035bl;
    }
}
