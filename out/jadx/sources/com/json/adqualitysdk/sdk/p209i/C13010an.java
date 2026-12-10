package com.json.adqualitysdk.sdk.p209i;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.an */
/* JADX INFO: loaded from: classes5.dex */
public final class C13010an {

    /* JADX INFO: renamed from: ﻐ */
    private static char f96482 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static long f96483 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static int f96484 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f96485 = 1;

    /* JADX INFO: renamed from: ﾒ */
    private static int f96486 = -1722800235;

    /* JADX INFO: renamed from: ｋ */
    public static Class m90954() {
        String strIntern;
        boolean z2;
        int i3 = f96484 + 101;
        f96485 = i3 % 128;
        if (i3 % 2 == 0) {
            strIntern = m90955("\u0000\u0000\u0000\u0000", "佁㵤픝릐覀Ᲊ컙魣桉晋迯\ud8fa跞@\ue83f䭍盲T㜐魩ꬼ䌉㴄\ue85d縕딇갠ந\udc23ҡ鉊㎤揮\ue880ќ\u171a䱏鼈헷\u19ad\uf0c3簒漢粱絑燣ꂘ蒖걊\ud855뒪餴䒺\ue120블뒜쇝坞䔾江", "❂뭠ꢽꯪ", (char) ((-1) / (AudioTrack.getMaxVolume() > 2.0f ? 1 : (AudioTrack.getMaxVolume() == 2.0f ? 0 : -1))), ViewConfiguration.getScrollBarSize() - 71).intern();
            z2 = true;
        } else {
            strIntern = m90955("\u0000\u0000\u0000\u0000", "佁㵤픝릐覀Ᲊ컙魣桉晋迯\ud8fa跞@\ue83f䭍盲T㜐魩ꬼ䌉㴄\ue85d縕딇갠ந\udc23ҡ鉊㎤揮\ue880ќ\u171a䱏鼈헷\u19ad\uf0c3簒漢粱絑燣ꂘ蒖걊\ud855뒪餴䒺\ue120블뒜쇝坞䔾江", "❂뭠ꢽꯪ", (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), ViewConfiguration.getScrollBarSize() >> 8).intern();
            z2 = false;
        }
        return C13266ka.m93229(strIntern, z2);
    }

    /* JADX INFO: renamed from: ｋ */
    private static String m90955(String str, String str2, String str3, char c3, int i3) {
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
                        cArr6[i8] = (char) (((((long) (c5 ^ cArr2[i8])) ^ f96483) ^ ((long) f96486)) ^ ((long) f96482));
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

    /* JADX INFO: renamed from: ｋ */
    public static void m90956(Object obj, BroadcastReceiver broadcastReceiver) {
        f96484 = (f96485 + 79) % 128;
        try {
            C13266ka.m93223(obj, m90955("\u0000\u0000\u0000\u0000", "홁覤\uf118ភ揬䇖峼ᢝ焇玅쮽쭑\ue95b噕켬\ud890\udb55䔮", "즌틀\uf79b\udda6", (char) (42743 - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), TextUtils.getCapsMode("", 0, 0)).intern(), Arrays.asList(broadcastReceiver)).invoke(obj, broadcastReceiver);
            f96484 = (f96485 + 117) % 128;
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m90957(Object obj, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        f96484 = (f96485 + 95) % 128;
        try {
            C13266ka.m93223(obj, m90955("\u0000\u0000\u0000\u0000", "\ueb88꺇\uda17嚆扅\ue9f6璄ꁈ\uf8cb\ud835趄⽝椈巌痌㜼", "樬\uf28e듅\ue08e", (char) ((ViewConfiguration.getScrollDefaultDelay() >> 16) + 36532), 1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))).intern(), Arrays.asList(broadcastReceiver, intentFilter)).invoke(obj, broadcastReceiver, intentFilter);
            int i3 = f96484 + 25;
            f96485 = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    public static Object m90958(Context context) {
        f96485 = (f96484 + 19) % 128;
        try {
            return C13266ka.m93223(m90954(), m90955("\u0000\u0000\u0000\u0000", "\ueb2b\u0cba濺Ⳡ\udec0팘칡唒膵燶攱", "짆仐끪텳", (char) (ViewConfiguration.getScrollBarSize() >> 8), ExpandableListView.getPackedPositionType(0L) + 1783550153).intern(), Arrays.asList(context)).invoke(null, context);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            int i3 = f96485 + 97;
            f96484 = i3 % 128;
            if (i3 % 2 == 0) {
                return null;
            }
            throw null;
        }
    }
}
