package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.amazon.device.ads.DTBAdRequest;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ga */
/* JADX INFO: loaded from: classes.dex */
public final class C13159ga implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﱟ */
    private static int f98231 = 0;

    /* JADX INFO: renamed from: ﺙ */
    private static int f98232 = 1;

    /* JADX INFO: renamed from: ﻐ */
    private static short[] f98233 = null;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98234 = -356790193;

    /* JADX INFO: renamed from: ｋ */
    private static int f98235 = -133464961;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98236 = 43;

    /* JADX INFO: renamed from: ﾒ */
    private static byte[] f98237 = {-92, -83, -45, -89, -81, -78, -51, -126, -34, -51, -77, -75, Ascii.SUB, -82, -94, -110, -20, -95, -39, -46, -76, -92, -107, -29, -34, -40, -68, -41, -81, -110, -28, -35, -81, 95, 83, 47, 35, 41, 69, 42, 82, 112, -30, 93, 95, 39, 77, 36, 43, 94, 35, 82, Ascii.f52489SI, 98, -7, -3, 9, Ascii.f52480CR, 3, -17, 4, -4, 0, 0, 0, 0};

    /* JADX INFO: renamed from: ﻛ */
    private static String m92622(int i3, int i4, int i5, short s2, byte b3) {
        String string;
        synchronized (C13271m.f99031) {
            try {
                StringBuilder sb = new StringBuilder();
                int i6 = f98236;
                int i7 = i5 + i6;
                int i8 = i7 == -1 ? 1 : 0;
                if (i8 != 0) {
                    byte[] bArr = f98237;
                    i7 = bArr != null ? (byte) (bArr[f98235 + i4] + i6) : (short) (f98233[f98235 + i4] + i6);
                }
                if (i7 > 0) {
                    C13271m.f99036 = ((i4 + i7) - 2) + f98235 + i8;
                    C13271m.f99032 = b3;
                    char c3 = (char) (i3 + f98234);
                    C13271m.f99033 = c3;
                    sb.append(c3);
                    C13271m.f99035 = C13271m.f99033;
                    C13271m.f99034 = 1;
                    while (C13271m.f99034 < i7) {
                        byte[] bArr2 = f98237;
                        if (bArr2 != null) {
                            int i9 = C13271m.f99036;
                            C13271m.f99036 = i9 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((byte) (bArr2[i9] + s2)) ^ C13271m.f99032));
                        } else {
                            short[] sArr = f98233;
                            int i10 = C13271m.f99036;
                            C13271m.f99036 = i10 - 1;
                            C13271m.f99033 = (char) (C13271m.f99035 + (((short) (sArr[i10] + s2)) ^ C13271m.f99032));
                        }
                        sb.append(C13271m.f99033);
                        C13271m.f99035 = C13271m.f99033;
                        C13271m.f99034++;
                    }
                }
                string = sb.toString();
            } catch (Throwable th) {
                throw th;
            }
        }
        return string;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98231 = (f98232 + InterfaceC13347c3.d.b.f99513d) % 128;
        String strIntern = m92622(356790291 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 133464961 - (ViewConfiguration.getEdgeSlop() >> 16), View.resolveSizeAndState(0, 0, 0) - 9, (short) ((-66) - TextUtils.lastIndexOf("", '0', 0)), (byte) (99 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)))).intern();
        int i3 = f98231 + 23;
        f98232 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92622(356790292 - TextUtils.indexOf("", "", 0, 0), 133464994 - Color.argb(0, 0, 0, 0), TextUtils.indexOf("", "") - 23, (short) (Process.getGidForName("") - 64), (byte) (29 - (Process.myPid() >> 22))).intern(), m92622(356790248 - ExpandableListView.getPackedPositionGroup(0L), 133465013 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (-40) - TextUtils.getOffsetBefore("", 0), (short) ((-60) - (ViewConfiguration.getEdgeSlop() >> 16)), (byte) ((-47) - Color.red(0))).intern());
        int i3 = f98231 + 107;
        f98232 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 52 / 0;
        }
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98232;
        int i4 = i3 + 71;
        f98231 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
        int i5 = i3 + 99;
        f98231 = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 39 / 0;
        }
        return DTBAdRequest.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98232 = (f98231 + 5) % 128;
        String strIntern = m92622(KeyEvent.normalizeMetaState(0) + 356790290, (ViewConfiguration.getScrollBarSize() >> 8) + 133465015, (-34) - (ViewConfiguration.getJumpTapTimeout() >> 16), (short) ((Process.myTid() >> 22) - 3), (byte) (TextUtils.indexOf("", "", 0) - 11)).intern();
        f98231 = (f98232 + 21) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13029bf c13029bf = new C13029bf(m92622(356790290 - TextUtils.indexOf("", "", 0, 0), 133465016 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 35, (short) ((ViewConfiguration.getScrollBarSize() >> 8) - 3), (byte) (Drawable.resolveOpacity(0, 0) - 11)).intern());
        int i3 = f98232 + 81;
        f98231 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 96 / 0;
        }
        return c13029bf;
    }
}
