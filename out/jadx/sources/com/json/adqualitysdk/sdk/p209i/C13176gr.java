package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import net.pubnative.lite.sdk.HyBid;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gr */
/* JADX INFO: loaded from: classes2.dex */
public final class C13176gr implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98298 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98299 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static char f98300 = 55180;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98301;

    /* JADX INFO: renamed from: ﾒ */
    private static long f98302;

    /* JADX INFO: renamed from: ｋ */
    private static String m92639(String str, String str2, String str3, char c3, int i3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (C13239j.f98781) {
            try {
                char[] cArr4 = (char[]) cArr.clone();
                char[] cArr5 = (char[]) cArr3.clone();
                cArr4[0] = (char) (c3 ^ cArr4[0]);
                cArr5[2] = (char) (cArr5[2] + ((char) i3));
                int length = cArr2.length;
                char[] cArr6 = new char[length];
                C13239j.f98779 = 0;
                while (true) {
                    int i4 = C13239j.f98779;
                    if (i4 < length) {
                        int i5 = (i4 + 2) % 4;
                        int i6 = (i4 + 3) % 4;
                        int i7 = cArr4[i4 % 4] * 32718;
                        char c4 = cArr5[i5];
                        char c5 = (char) ((i7 + c4) % Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        C13239j.f98780 = c5;
                        cArr5[i6] = (char) (((cArr4[i6] * 32718) + c4) / Settings.DEFAULT_INITIAL_WINDOW_SIZE);
                        cArr4[i6] = c5;
                        int i8 = C13239j.f98779;
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f98302) ^ ((long) f98301)) ^ ((long) f98300));
                        C13239j.f98779 = i8 + 1;
                    } else {
                        str4 = new String(cArr6);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str4;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        f98299 = (f98298 + 23) % 128;
        String strIntern = m92639("\u0000\u0000\u0000\u0000", "ٶ멺朳ੳ寉滇ձ氊䫱\udbe0턞\udfe5탃ꍇ⏨眾㹖о䡁鵼\u0dfa\uddc0国\uf2e9祓㼨茳겳", "卤졾碜摕", (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 21879), ViewConfiguration.getJumpTapTimeout() >> 16).intern();
        f98298 = (f98299 + 31) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92639("\u0000\u0000\u0000\u0000", "毊\ua95c롷裡홥鵦럘㳁鈝뵽穖ﭷ\u0ad2⠌쾡씳䰠\uea94ิ㹓", "ꑇ胐ܩ칱", (char) View.getDefaultSize(0, 0), ViewConfiguration.getMaximumDrawingCacheSize() >> 24).intern(), m92639("\u0000\u0000\u0000\u0000", "➡ࡆ䕜", "ᱲㆸᖅ賓", (char) (25621 - View.resolveSizeAndState(0, 0, 0)), (-2060339172) - Color.green(0)).intern());
        f98298 = (f98299 + 87) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98299;
        f98298 = (i3 + 63) % 128;
        f98298 = (i3 + 101) % 128;
        return HyBid.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98299 = (f98298 + 121) % 128;
        String strIntern = m92639("\u0000\u0000\u0000\u0000", "ᬜ㇝拚瘽晲譯燂嗬㹢", "\uf60f绠掫\udd6f", (char) KeyEvent.getDeadChar(0, 0), (-1417748234) - Color.red(0)).intern();
        f98299 = (f98298 + 121) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13048by c13048by = new C13048by(m92639("\u0000\u0000\u0000\u0000", "ᬜ㇝拚瘽晲譯燂嗬㹢", "\uf60f绠掫\udd6f", (char) (KeyEvent.getMaxKeyCode() >> 16), (-1417748234) - KeyEvent.normalizeMetaState(0)).intern());
        int i3 = f98299 + 15;
        f98298 = i3 % 128;
        if (i3 % 2 == 0) {
            return c13048by;
        }
        throw null;
    }
}
