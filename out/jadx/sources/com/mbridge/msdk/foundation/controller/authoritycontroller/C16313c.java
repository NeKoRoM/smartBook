package com.mbridge.msdk.foundation.controller.authoritycontroller;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.controller.authoritycontroller.c */
/* JADX INFO: loaded from: classes7.dex */
public class C16313c extends AbstractC16312b {

    /* JADX INFO: renamed from: c */
    private static volatile C16313c f122743c;

    private C16313c() {
        m112016c();
    }

    /* JADX INFO: renamed from: c */
    public static void m112024c(boolean z2) {
    }

    /* JADX INFO: renamed from: j */
    public static C16313c m112025j() {
        if (f122743c == null) {
            synchronized (C16313c.class) {
                try {
                    if (f122743c == null) {
                        f122743c = new C16313c();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122743c;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m112026k() {
        return true;
    }

    @Override // com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b
    /* JADX INFO: renamed from: b */
    public final int mo112014b(String str) {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            return c16180gM111490b.m111326aw();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return c16180gM111490b.m111325av();
        }
        if (str.equals(MBridgeConstans.AUTHORITY_SERIAL_ID)) {
            return c16180gM111490b.m111327ax();
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m112027c(String str) {
        boolean z2;
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
            z2 = true;
        } else {
            z2 = false;
        }
        int iM111314ak = c16180gM111490b.m111314ak();
        boolean z3 = iM111314ak != 0 ? iM111314ak == 1 && mo112014b(str) == 1 : m112010a(str) == 1 && mo112014b(str) == 1;
        if (str.equals(MBridgeConstans.AUTHORITY_OTHER)) {
            z3 = m112010a(str) == 1;
        }
        if (str.equals(MBridgeConstans.AUTHORITY_DEVICE_ID) && m112025j().m112020g() == 2) {
            return (c16180gM111490b.m111299aH() || z2 || m112010a(str) != 1) ? false : true;
        }
        return z3;
    }
}
