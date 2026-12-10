package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.json.InterfaceC13347c3;
import tv.superawesome.sdk.publisher.AwesomeAds;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gs */
/* JADX INFO: loaded from: classes4.dex */
public final class C13177gs implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98303 = 0;

    /* JADX INFO: renamed from: ﻛ */
    private static char[] f98304 = {61863, 9613, 22957, 36312, 41222, 54635, 2374, 15545, 20722, 33996, 47142, 60440, '\\', 14262, 27526, 40869, 45856, 59167, 7016, 20229, 25219, 38638, 51905, 65063, 4730, 17992, 32171, 37262, 50625, 63861, 11554, 16764, 29878, 43144, 56556, 61638, 9238, 22618, 35911, 41912, 'c', 54343, 43070, 31766, 20677, 9387, 63620, 52599, 41266, 29979, 18879, 7627, 61845, 50808, 39509, 28202, 17121, 5855, 60085, 48779, 37711, 26405, 15125, '7', 54278, 43104, 's', 54365, 43040, 31773, 20690, 9385, 63623, 52605, 41267, 29959, 18941, 7645};

    /* JADX INFO: renamed from: ﾇ */
    private static long f98305 = 5552839483994854440L;

    /* JADX INFO: renamed from: ﾒ */
    private static int f98306 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static String m92640(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98304[i4 + i5]) ^ (((long) i5) * f98305)) ^ ((long) c3));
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
        int i3 = f98306 + 41;
        f98303 = i3 % 128;
        return (i3 % 2 != 0 ? m92640((char) (Color.rgb(0, 0, 1) - 16715309), 55 % TextUtils.lastIndexOf("", 'd', 1, 1), (-1) / ExpandableListView.getPackedPositionChild(0L)) : m92640((char) ((-16715309) - Color.rgb(0, 0, 0)), TextUtils.lastIndexOf("", '0', 0, 0) + 41, (-1) - ExpandableListView.getPackedPositionChild(0L))).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92640((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), 23 - TextUtils.getOffsetBefore("", 0), Color.alpha(0) + 40).intern(), m92640((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (ViewConfiguration.getFadingEdgeLength() >> 16) + 3, TextUtils.lastIndexOf("", '0', 0) + 64).intern());
        f98306 = (f98303 + 101) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = f98306 + InterfaceC13347c3.d.b.f99516g;
        int i4 = i3 % 128;
        f98303 = i4;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i5 = i4 + 71;
        f98306 = i5 % 128;
        if (i5 % 2 != 0) {
            return AwesomeAds.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98303 = (f98306 + 67) % 128;
        String strIntern = m92640((char) (Process.myTid() >> 22), (ViewConfiguration.getEdgeSlop() >> 16) + 12, 66 - (ViewConfiguration.getWindowTouchSlop() >> 8)).intern();
        f98303 = (f98306 + 29) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13052cb c13052cb = new C13052cb(m92640((char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 11 - Process.getGidForName(""), TextUtils.lastIndexOf("", '0', 0) + 67).intern());
        f98303 = (f98306 + 83) % 128;
        return c13052cb;
    }
}
