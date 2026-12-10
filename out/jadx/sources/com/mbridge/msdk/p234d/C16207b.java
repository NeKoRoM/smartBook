package com.mbridge.msdk.p234d;

import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;

/* JADX INFO: renamed from: com.mbridge.msdk.d.b */
/* JADX INFO: loaded from: classes8.dex */
public class C16207b {

    /* JADX INFO: renamed from: com.mbridge.msdk.d.b$a */
    /* JADX INFO: loaded from: classes.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        static C16207b f122104a = new C16207b();
    }

    private C16207b() {
    }

    public static C16207b getInstance() {
        return a.f122104a;
    }

    public void addInterstitialList(String str, String str2) {
        try {
            C16206a.a.f122103a.m111706b(str, str2);
        } catch (Exception e3) {
            C16489af.m112967b("TimerController", "addInterstitialList error:" + e3.getMessage());
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            C16206a.a.f122103a.m111705a(str, str2);
        } catch (Exception e3) {
            C16489af.m112967b("TimerController", "addRewardList error:" + e3.getMessage());
        }
    }

    public void start() {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        int iM111369o = c16180gM111490b.m111369o();
        if (iM111369o > 0) {
            C16206a.a.f122103a.m111704a(iM111369o * 1000);
        }
    }
}
