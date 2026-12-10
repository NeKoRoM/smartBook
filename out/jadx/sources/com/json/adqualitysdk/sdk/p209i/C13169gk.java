package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gk */
/* JADX INFO: loaded from: classes.dex */
public final class C13169gk implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static char f98274 = 6;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98275 = {'c', 'o', 'm', '.', 'f', 'y', 'b', 'e', 'r', 'i', 'n', 'a', 't', 'v', 's', 'd', 'k', 'x', 'l', 'I', 'A', 'M', 'g', '/', '7', '0', 'h', 'j', 'p', 'q', 'u', 'w', 'z', '{', '|', '}'};

    /* JADX INFO: renamed from: ｋ */
    private static int f98276 = 0;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98277 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static String m92632(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98275;
                char c3 = f98274;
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
        f98277 = (f98276 + 119) % 128;
        String strIntern = m92632(55 - Drawable.resolveOpacity(0, 0), (byte) (56 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), "\u0001\u0002\u0003\u0004\u0005\u0000\u0007\b\t\u0002\n\u000b\u000b\b\t\u0006\u0006\u0012\u0007\u000f\t\u0001\u000f\u0010\u000f\u0004\u000b\r\r\u0006\t\u000b\u0006\u0017\u0001\u0015¥¥\b\t\u0006\u0005\u000f\u0006\u0013\r\u0015\u000e\u0017\t\u000b\u0006\u0013\n©").intern();
        int i3 = f98276 + 67;
        f98277 = i3 % 128;
        if (i3 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92632(Color.red(0) + 22, (byte) (57 - ExpandableListView.getPackedPositionGroup(0L)), "\u0001\u0002§§\u0006\u0001\r\u0000\u000e\u0014\u0015\u000b§§\b\t\u0006\u0005\u000f\u0006\u0013\r").intern(), m92632((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3, (byte) (9 - Color.red(0)), "\u001b\u00009").intern());
        f98277 = (f98276 + 99) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98276 + 41) % 128;
        f98277 = i3;
        f98276 = (i3 + 45) % 128;
        return InneractiveAdManager.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int defaultSize;
        int iGreen;
        int i3 = f98276 + 83;
        f98277 = i3 % 128;
        if (i3 % 2 == 0) {
            defaultSize = 104 << View.getDefaultSize(0, 1);
            iGreen = 92 >> Color.green(0);
        } else {
            defaultSize = View.getDefaultSize(0, 0) + 11;
            iGreen = 33 - Color.green(0);
        }
        String strIntern = m92632(defaultSize, (byte) iGreen, "\n\u000b\u000b\b\t\u0006\u0006\u0012\u0007\u000f\u0086").intern();
        f98277 = (f98276 + 13) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13037bn c13037bn = new C13037bn(m92632(MotionEvent.axisFromString("") + 12, (byte) (33 - KeyEvent.normalizeMetaState(0)), "\n\u000b\u000b\b\t\u0006\u0006\u0012\u0007\u000f\u0086").intern());
        int i3 = f98276 + 101;
        f98277 = i3 % 128;
        if (i3 % 2 != 0) {
            return c13037bn;
        }
        throw null;
    }
}
