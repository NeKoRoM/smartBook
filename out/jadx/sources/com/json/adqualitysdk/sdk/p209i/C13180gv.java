package com.json.adqualitysdk.sdk.p209i;

import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.qq.e.comm.managers.GDTAdSdk;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.gv */
/* JADX INFO: loaded from: classes.dex */
public final class C13180gv implements InterfaceC13162gd {

    /* JADX INFO: renamed from: ﻐ */
    private static int f98334 = 1;

    /* JADX INFO: renamed from: ﻛ */
    private static int f98335 = 0;

    /* JADX INFO: renamed from: ｋ */
    private static long f98336 = 7901083279161797992L;

    /* JADX INFO: renamed from: ﻐ */
    private static String m92647(String str, int i3) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (C13212i.f98522) {
            try {
                char[] cArrM92874 = C13212i.m92874(f98336, cArr, i3);
                C13212i.f98521 = 4;
                while (true) {
                    int i4 = C13212i.f98521;
                    if (i4 < cArrM92874.length) {
                        C13212i.f98520 = i4 - 4;
                        int i5 = C13212i.f98521;
                        cArrM92874[i5] = (char) (((long) (cArrM92874[i5] ^ cArrM92874[i5 % 4])) ^ (((long) C13212i.f98520) * f98336));
                        C13212i.f98521++;
                    } else {
                        str2 = new String(cArrM92874, 4, cArrM92874.length - 4);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return str2;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻐ */
    public final String mo92608() {
        int i3 = f98335 + 61;
        f98334 = i3 % 128;
        int i4 = i3 % 2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        return m92647("膶趷胶臕瑞₰\uda4b籈㑧\ueece邨짣\uead8镼䚉\u074bꄻ䏑שׂ崧坘\u0e3e뇁ꪃ\u0de4둌昨\ue041쀲拋ᰧ㷂皅⤛튭", i4 == 0 ? 0 - (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) : 1 - (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1))).intern();
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﻛ */
    public final C13238iz.b mo92609() {
        C13238iz.b bVar = new C13238iz.b(m92647("줙\u1af1\ueef5쥺歖럶둋挀糜禚ﻱ훡ꈫȪ⣊ᡚ\ue99c퓗锦䈫ῷ饭", ViewConfiguration.getKeyRepeatTimeout() >> 16).intern(), m92647("⒭㙚䙦⒚Ⓓ鬜ᲆ", ExpandableListView.getPackedPositionType(0L)).intern());
        f98334 = (f98335 + 49) % 128;
        return bVar;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ｋ */
    public final Class mo92610() {
        int i3 = (f98335 + 7) % 128;
        f98334 = i3;
        int i4 = i3 + 51;
        f98335 = i4 % 128;
        if (i4 % 2 == 0) {
            return GDTAdSdk.class;
        }
        throw null;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾇ */
    public final String mo92611() {
        f98335 = (f98334 + 69) % 128;
        String strIntern = m92647("ɡ\udacc딗ȕ톫矁\uefa9\ud9f0랤릪ꔓ", Drawable.resolveOpacity(0, 0)).intern();
        int i3 = f98334 + 69;
        f98335 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 12 / 0;
        }
        return strIntern;
    }

    @Override // com.json.adqualitysdk.sdk.p209i.InterfaceC13162gd
    /* JADX INFO: renamed from: ﾒ */
    public final AbstractC13025bb mo92612() {
        C13049bz c13049bz = new C13049bz(m92647("ɡ\udacc딗ȕ톫矁\uefa9\ud9f0랤릪ꔓ", KeyEvent.getMaxKeyCode() >> 16).intern());
        int i3 = f98335 + 69;
        f98334 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 81 / 0;
        }
        return c13049bz;
    }
}
