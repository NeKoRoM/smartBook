package com.mbridge.msdk.reward.p310c.p311a;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.p271a.InterfaceC16454a;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.c.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C17052a {

    /* JADX INFO: renamed from: a */
    private static volatile C17052a f125391a;

    private C17052a() {
    }

    /* JADX INFO: renamed from: a */
    public static C17052a m114486a() {
        if (f125391a == null) {
            synchronized (C17052a.class) {
                try {
                    if (f125391a == null) {
                        f125391a = new C17052a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f125391a;
    }

    /* JADX INFO: renamed from: a */
    public final void m114487a(String str, C16456c c16456c) {
        C16456c c16456c2;
        List<CampaignEx> listM112713h;
        try {
            if (c16456c == null) {
                try {
                    c16456c2 = new C16456c();
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            } else {
                c16456c2 = c16456c;
            }
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            if (c17517aM115791b != null) {
                c16456c2.m112714h(c17517aM115791b.m115765b());
                c16456c2.m112709f(c17517aM115791b.m115768c());
            }
            if (c16456c != null) {
                try {
                    int iM112717j = c16456c.m112717j();
                    String strM112715i = c16456c.m112715i();
                    if (TextUtils.isEmpty(strM112715i) && (listM112713h = c16456c.m112713h()) != null && listM112713h.size() > 0 && listM112713h.get(0) != null) {
                        strM112715i = listM112713h.get(0).getCampaignUnitId();
                        iM112717j = listM112713h.get(0).getAdType();
                        c16456c.m112692b(iM112717j);
                        c16456c.m112702d(strM112715i);
                    }
                    C17519c c17519cM115786a = C17518b.m115780a().m115786a(C16315c.m112030m().m111997k(), strM112715i, iM112717j == 287);
                    if (c17519cM115786a != null) {
                        c16456c.m112712g(c17519cM115786a.m115844l());
                        c16456c.m112726n(c17519cM115786a.m115842k());
                    }
                } catch (Exception e4) {
                    if (MBridgeConstans.DEBUG) {
                        e4.printStackTrace();
                    }
                }
            }
            C16457d.m112733a().m112740a(c16456c);
            C16457d.m112733a().m112745a(str, c16456c, (InterfaceC16454a) null);
        } catch (Exception e5) {
            if (MBridgeConstans.DEBUG) {
                e5.printStackTrace();
            }
        }
    }
}
