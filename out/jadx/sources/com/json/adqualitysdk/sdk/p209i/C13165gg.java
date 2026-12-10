package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facebook.ads.AdSettings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gg */
/* JADX INFO: loaded from: classes5.dex */
public final class C13165gg implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98255 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98256 = {'c', 'o', 'm', '.', 'f', 'a', 'e', 'b', 'k', 'd', 's', 'A', 'S', 't', 'i', 'n', 'g', 'r', '/', '7', '0', 'h', 'j', 'l', 'p'};

    /* JADX INFO: renamed from: ｋ */
    private static char f98257 = 5;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98258;

    /* JADX INFO: renamed from: ﾇ */
    private static String m92627(int i3, byte b3, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13185h.f98353) {
            try {
                char[] cArr2 = f98256;
                char c3 = f98257;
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
        int packedPositionGroup;
        int i3 = f98258 + 29;
        f98255 = i3 % 128;
        if (i3 % 2 == 0) {
            iIndexOf = TextUtils.indexOf("", "", 0, 0) + 14;
            packedPositionGroup = ExpandableListView.getPackedPositionGroup(1L) + 85;
        } else {
            iIndexOf = 27 - TextUtils.indexOf("", "", 0, 0);
            packedPositionGroup = 97 - ExpandableListView.getPackedPositionGroup(0L);
        }
        return m92627(iIndexOf, (byte) packedPositionGroup, "\u0001\u0002\u0003\u0004\u0000\t\u0001\u0005\u0006\u0002\u0003\u0006\u0000\b\u0005\u000e\u0001\r\u0007\u000e\b\u000b\u000e\n\u0010\u0011Ô").intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92627(18 - MotionEvent.axisFromString(""), (byte) (Color.rgb(0, 0, 0) + 16777280), "\u0001\u0002®®\u0005\u0001\u000b\u0003\u000f\f\u0013\u0003\n\u0005\u0007\b¯¯«").intern(), m92627((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 3, (byte) (TextUtils.indexOf("", "", 0) + 33), "\u0012\u0004Q").intern());
        int i3 = f98255 + 81;
        f98258 = i3 % 128;
        if (i3 % 2 == 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98258 + 49) % 128;
        f98255 = i3;
        f98258 = (i3 + 107) % 128;
        return AdSettings.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        int i3 = f98255 + 23;
        f98258 = i3 % 128;
        int i4 = i3 % 2;
        long zoomControlsTimeout = ViewConfiguration.getZoomControlsTimeout();
        String strIntern = (i4 != 0 ? m92627(90 >> (zoomControlsTimeout > 0L ? 1 : (zoomControlsTimeout == 0L ? 0 : -1)), (byte) (60 / Color.argb(1, 0, 1, 1)), "\u0000\t\u0001\u0005\u0006\u0002\u0003\u0006") : m92627((zoomControlsTimeout > 0L ? 1 : (zoomControlsTimeout == 0L ? 0 : -1)) + 7, (byte) (Color.argb(0, 0, 0, 0) + 57), "\u0000\t\u0001\u0005\u0006\u0002\u0003\u0006")).intern();
        int i5 = f98258 + 45;
        f98255 = i5 % 128;
        if (i5 % 2 != 0) {
            return strIntern;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13034bk c13034bk = new C13034bk(m92627(ExpandableListView.getPackedPositionType(0L) + 8, (byte) (57 - ExpandableListView.getPackedPositionType(0L)), "\u0000\t\u0001\u0005\u0006\u0002\u0003\u0006").intern());
        int i3 = f98255 + 41;
        f98258 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13034bk;
        }
        throw null;
    }
}
