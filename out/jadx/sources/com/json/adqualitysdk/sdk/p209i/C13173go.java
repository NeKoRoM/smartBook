package com.json.adqualitysdk.sdk.p209i;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.moloco.sdk.publisher.Moloco;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.go */
/* JADX INFO: loaded from: classes10.dex */
public final class C13173go implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98287 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98288;

    /* JADX INFO: renamed from: ｋ */
    private static char[] f98289 = {30371, 63826, 26967, 55577, 18777, 47454, 10562, 39236, 2379, 31050, 59660, 22892, 51576, 14706, 43320, 6499, 35173, 63855, 26982, 55662, 18807, 47465, 10523, 39177, 2390, 31032, 59677, 22787, 51459, 14602, 43273, 'c', 36754, 8084, 44953, 16273, 53138, 24474, 61316, 32666, 3990, 40909, 12210, 49075, 20405, 57273, 28592, 65471, 18909, 50745, 22048, 'm', 36754, 8086, 44952, 16279, 53150};

    /* JADX INFO: renamed from: ﾒ */
    private static long f98290 = -6587718305574514691L;

    /* JADX INFO: renamed from: ﾒ */
    private static String m92636(char c3, int i3, int i4) {
        String str;
        synchronized (C13077d.f97765) {
            try {
                char[] cArr = new char[i3];
                C13077d.f97764 = 0;
                while (true) {
                    int i5 = C13077d.f97764;
                    if (i5 < i3) {
                        cArr[i5] = (char) ((((long) f98289[i4 + i5]) ^ (((long) i5) * f98290)) ^ ((long) c3));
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
        f98287 = (f98288 + 81) % 128;
        String strIntern = m92636((char) (30400 - Color.argb(0, 0, 0, 0)), View.resolveSizeAndState(0, 0, 0) + 31, Process.myPid() >> 22).intern();
        int i3 = f98287 + 89;
        f98288 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 0 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92636((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 16, 31 - (Process.myTid() >> 22)).intern(), m92636((char) (TextUtils.indexOf("", "", 0) + 18922), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 3, (ViewConfiguration.getLongPressTimeout() >> 16) + 48).intern());
        f98287 = (f98288 + 75) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98287 + 85) % 128;
        f98288 = i3;
        int i4 = i3 + 89;
        f98287 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 22 / 0;
        }
        return Moloco.class;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98288 = (f98287 + 83) % 128;
        String strIntern = m92636((char) (Process.myTid() >> 22), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 7, Color.red(0) + 51).intern();
        f98287 = (f98288 + 97) % 128;
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13043bt c13043bt = new C13043bt(m92636((char) TextUtils.indexOf("", "", 0), 6 - View.resolveSize(0, 0), AndroidCharacter.getMirror('0') + 3).intern());
        f98288 = (f98287 + 17) % 128;
        return c13043bt;
    }
}
