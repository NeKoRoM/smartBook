package com.mbridge.msdk.foundation.same.report.p267a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.entity.C16384h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C16450c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.tracker.C17130e;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16443a {

    /* JADX INFO: renamed from: a */
    protected Context f123320a;

    /* JADX INFO: renamed from: b */
    protected C16384h f123321b;

    public C16443a(C16384h c16384h) {
        this.f123321b = c16384h;
        Context contextM111984c = C16315c.m112030m().m111984c();
        this.f123320a = contextM111984c;
        if (this.f123321b == null || contextM111984c == null) {
            return;
        }
        int iM112914m = C16485ab.m112914m(contextM111984c);
        this.f123321b.m112335d(iM112914m);
        this.f123321b.m112333c(C16485ab.m112890a(this.f123320a, iM112914m));
    }

    /* JADX INFO: renamed from: a */
    public final void m112627a() {
        if (this.f123321b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("time", this.f123321b.m112328b());
                jSONObject.put(CampaignEx.JSON_KEY_HB, this.f123321b.m112339h());
                jSONObject.put("fb", this.f123321b.m112336e());
                jSONObject.put("num", this.f123321b.m112331c());
                jSONObject.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, this.f123321b.m112325a());
                jSONObject.put("timeout", this.f123321b.m112340i());
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.f123321b.m112334d());
                if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                    jSONObject.put("network_type", this.f123321b.m112338g());
                    jSONObject.put("network_str", this.f123321b.m112337f());
                }
                C17130e c17130e = new C17130e("2000006");
                c17130e.m114575b(0);
                c17130e.m114568a(0);
                c17130e.m114572a(jSONObject);
                c17130e.m114570a(C16450c.m112672c());
                C16457d.m112733a().m112754c().m114640a(c17130e);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112628a(int i3) {
        C16384h c16384h = this.f123321b;
        if (c16384h != null) {
            c16384h.m112329b(i3);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112629a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f123321b.m112327a(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m112630b(int i3) {
        C16384h c16384h = this.f123321b;
        if (c16384h != null) {
            c16384h.m112326a(i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112631b(String str) {
        C16384h c16384h = this.f123321b;
        if (c16384h != null) {
            c16384h.m112330b(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m112632c(int i3) {
        C16384h c16384h = this.f123321b;
        if (c16384h != null) {
            c16384h.m112332c(i3);
        }
    }
}
