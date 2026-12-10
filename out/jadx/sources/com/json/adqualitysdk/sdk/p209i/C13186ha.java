package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.yandex.mobile.ads.common.MobileAds;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ha */
/* JADX INFO: loaded from: classes8.dex */
public final class C13186ha implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98360 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98361;

    /* JADX INFO: renamed from: ﾇ */
    private static char[] f98362 = {50207, 11461, 5565, 32464, 26461, 18483, 45334, 39362, 33449, 60290, 56334, 50467, 11803, 5824, 32673, 24730, 18809, 45668, 39697, 33786, 62647, 56796, 50811, 12073, 4097, 30967, 25007, 19072, 45882, 41999, 36103, 62964, 57045, 51078, 10357, 4479, 31232, 25313, 29213, 39623, 41916, 51346, 53571, 65075, 1806, 12235, 13500, 23947, 27149, 29493, 38935, 41166, 51630, 54929, 65382, '7', 59640, 53660, 'y', 59575, 53698, 47846, 41789, 35926};

    /* JADX INFO: renamed from: ﾒ */
    private static long f98363 = 3961563510166644950L;

    /* JADX INFO: renamed from: ﻛ */
    private static String m92651(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98362[i4 + i5]) ^ (((long) i5) * f98363)) ^ ((long) c3));
                        C13077d.f97764 = i5 + 1;
                    } else {
                        str = new String(cArr);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        char cKeyCodeFromString;
        int iAxisFromString;
        int i3 = f98360 + 65;
        f98361 = i3 % 128;
        if (i3 % 2 != 0) {
            cKeyCodeFromString = (char) (50300 << KeyEvent.keyCodeFromString(""));
            iAxisFromString = 91 / MotionEvent.axisFromString("");
        } else {
            cKeyCodeFromString = (char) (50300 - KeyEvent.keyCodeFromString(""));
            iAxisFromString = MotionEvent.axisFromString("") + 39;
        }
        return m92651(cKeyCodeFromString, iAxisFromString, KeyEvent.getDeadChar(0, 0)).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92651((char) (29309 - ImageFormat.getBitsPerPixel(0)), 17 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 38).intern(), m92651((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 2 - Process.getGidForName(""), 54 - TextUtils.lastIndexOf("", '0')).intern());
        int i3 = f98360 + 63;
        f98361 = i3 % 128;
        if (i3 % 2 == 0) {
            return bVar;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98360 + 41;
        f98361 = i3 % 128;
        if (i3 % 2 == 0) {
            return MobileAds.class;
        }
        int i4 = 76 / 0;
        return MobileAds.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        char cBlue;
        int doubleTapTimeout;
        int iKeyCodeFromString;
        int i3 = f98361 + 69;
        f98360 = i3 % 128;
        if (i3 % 2 == 0) {
            cBlue = (char) Color.blue(1);
            doubleTapTimeout = 86 - (ViewConfiguration.getDoubleTapTimeout() % 55);
            iKeyCodeFromString = 19 << KeyEvent.keyCodeFromString("");
        } else {
            cBlue = (char) Color.blue(0);
            doubleTapTimeout = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 6;
            iKeyCodeFromString = KeyEvent.keyCodeFromString("") + 58;
        }
        String strIntern = m92651(cBlue, doubleTapTimeout, iKeyCodeFromString).intern();
        f98361 = (f98360 + 49) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13056cf c13056cf = new C13056cf(m92651((char) TextUtils.getOffsetAfter("", 0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 6, 58 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))).intern());
        int i3 = f98361 + 121;
        f98360 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 14 / 0;
        }
        return c13056cf;
    }
}
