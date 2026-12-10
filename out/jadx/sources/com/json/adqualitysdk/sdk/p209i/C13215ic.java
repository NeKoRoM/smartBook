package com.json.adqualitysdk.sdk.p209i;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.UUID;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ic */
/* JADX INFO: loaded from: classes13.dex */
public final class C13215ic {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98533 = 0;

    /* JADX INFO: renamed from: ﾇ */
    private static int f98536 = 1;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98535 = {'a', 35425, 5242, 40543, 10323, 45602, 15422, 50742, 20497, 56035, 'I', 35420, 5205, 40552, 10361, 45597, 15387, 50761, 20535, 56037, 25829, 61126, 30913, 689, 36023, 5765, 41123, 10903, 46447, 16239, 51529, 21343, 56602, 26411, 61709, 31505, 1507, 36839, 6593, 41949, 11681, 47028, 16787, 29501, 63774, 26389, 60735, 23334, 49499, 20227, 46435, 8998, 43423, 6029, 40367, 2985, 29141, 65420, 26078, 54208, 22981, 50722, 19500, 47643, 8193, 44651, 5230, 33362, 2087, 30424, 64702, 27305, 53412, 24274, 50376, 12990, 47350, 9957, 37661, 6407, 34599, 3365, 31555, 57667, 28541, 54568, 17298, 51598, 14323, 11418, 42642, 14488, 45750, 1200, 40588, 4312, 60150, 31935, 62986, 18461, 's', 35424, 5233, 40512, 10320, 45610, 15476, 50702, 20509, 56041, 25843, 61143, 30933, 695, 36023, 5765, 41113, 10907};

    /* JADX INFO: renamed from: ﻛ */
    private static long f98534 = 4338732512859556367L;

    /* JADX INFO: renamed from: ﻐ */
    private static String m92883(Context context) {
        f98536 = (f98533 + 125) % 128;
        SharedPreferences sharedPreferences = context.getSharedPreferences(m92886((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 11497), TextUtils.getCapsMode("", 0, 0) + 11, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 88).intern(), 0);
        String string = sharedPreferences.getString(m92886((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 18 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), Color.green(0) + 100).intern(), null);
        if (!TextUtils.isEmpty(string)) {
            return string;
        }
        f98533 = (f98536 + 53) % 128;
        String string2 = UUID.randomUUID().toString();
        sharedPreferences.edit().putString(m92886((char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1), 18 - TextUtils.indexOf("", "", 0), 100 - TextUtils.indexOf("", "", 0)).intern(), string2).commit();
        f98536 = (f98533 + 105) % 128;
        return string2;
    }

    /* JADX INFO: renamed from: ｋ */
    public static String m92884(Context context) {
        String string = Settings.Secure.getString(context.getApplicationContext().getContentResolver(), m92886((char) TextUtils.indexOf("", ""), ((byte) KeyEvent.getModifierMetaStateMask()) + Ascii.f52493VT, TextUtils.lastIndexOf("", '0') + 1).intern());
        if (string == null) {
            f98536 = (f98533 + 121) % 128;
            m92887(m92886((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 33 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 10 - ((Process.getThreadPriority(0) + 20) >> 6)).intern(), m92886((char) (29566 - (Process.myPid() >> 22)), (KeyEvent.getMaxKeyCode() >> 16) + 46, View.combineMeasuredStates(0, 0) + 43).intern());
            string = m92883(context);
        }
        f98536 = (f98533 + 101) % 128;
        return string;
    }

    /* JADX INFO: renamed from: ｋ */
    public static void m92885(String str, String str2) {
        int i3 = f98533 + 55;
        f98536 = i3 % 128;
        int i4 = i3 % 2;
        C13270l.m93292(str, str2);
        if (i4 == 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: ﾇ */
    private static String m92886(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98535[i4 + i5]) ^ (((long) i5) * f98534)) ^ ((long) c3));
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

    /* JADX INFO: renamed from: ﾒ */
    private static void m92887(String str, String str2) {
        int i3 = f98533 + 3;
        f98536 = i3 % 128;
        int i4 = i3 % 2;
        C13270l.m93301(str, str2);
        if (i4 == 0) {
            throw null;
        }
    }
}
