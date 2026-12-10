package com.mbridge.msdk.newreward.function.p304f;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p265e.C16429b;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.net.p266f.C16437f;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16513k;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.f.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C16779e extends AbstractC16775a {

    /* JADX INFO: renamed from: c */
    private final int f124938c;

    /* JADX INFO: renamed from: d */
    private final String f124939d;

    /* JADX INFO: renamed from: e */
    private final String f124940e;

    /* JADX INFO: renamed from: f */
    private final boolean f124941f;

    /* JADX INFO: renamed from: g */
    private final String f124942g;

    /* JADX INFO: renamed from: h */
    private int f124943h;

    /* JADX INFO: renamed from: a */
    private final Map<String, String> f124936a = new HashMap();

    /* JADX INFO: renamed from: i */
    private boolean f124944i = false;

    /* JADX INFO: renamed from: b */
    private final Context f124937b = C16315c.m112030m().m111984c();

    public C16779e(int i3, String str, String str2, boolean z2, String str3) {
        this.f124938c = i3;
        this.f124939d = str;
        this.f124940e = str2;
        this.f124941f = z2;
        this.f124942g = str3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114184a(int i3) {
        this.f124943h = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m114185a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f124936a.put(C16436e.f123300e, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m114186a(Map<String, String> map) {
        if (this.f124936a == null || map == null || map.isEmpty()) {
            return;
        }
        this.f124936a.putAll(map);
    }

    /* JADX INFO: renamed from: a */
    public final void m114187a(boolean z2) {
        this.f124944i = z2;
    }

    /* JADX INFO: renamed from: b */
    public final int m114188b() {
        return this.f124938c;
    }

    /* JADX INFO: renamed from: b */
    public final void m114189b(int i3) {
        this.f124936a.put("offset", String.valueOf(i3));
    }

    /* JADX INFO: renamed from: b */
    public final void m114190b(String str) {
        if (TextUtils.isEmpty(str) || !C16299b.m111872a()) {
            return;
        }
        this.f124936a.put("install_ids", str);
    }

    /* JADX INFO: renamed from: c */
    public final String m114191c() {
        return this.f124939d;
    }

    /* JADX INFO: renamed from: c */
    public final void m114192c(int i3) {
        this.f124936a.put("req_type", String.valueOf(i3));
    }

    /* JADX INFO: renamed from: c */
    public final void m114193c(String str) {
        if (!TextUtils.isEmpty(str) && C16299b.m111872a() && C16299b.m111872a()) {
            this.f124936a.put("ttc_ids", str);
        }
    }

    /* JADX INFO: renamed from: d */
    public final String m114194d() {
        return this.f124940e;
    }

    /* JADX INFO: renamed from: d */
    public final void m114195d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f124936a.put(C16436e.f123301f, str);
    }

    /* JADX INFO: renamed from: e */
    public final String m114196e() {
        return this.f124942g;
    }

    /* JADX INFO: renamed from: e */
    public final void m114197e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f124936a.put(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, str);
    }

    /* JADX INFO: renamed from: f */
    public final Map<String, String> m114198f() {
        int iM115860t;
        int iM115862u;
        Map<String, String> mapM114172a = m114172a();
        if (mapM114172a != null) {
            this.f124936a.putAll(mapM114172a);
        }
        C16436e c16436e = new C16436e(this.f124936a);
        if (C16299b.m111872a()) {
            c16436e.m112603a("gp_version", C16513k.m113142d(this.f124937b));
        }
        c16436e.m112603a("version_flag", "1");
        if (C16299b.m111872a()) {
            C16313c.m112024c(true);
        }
        c16436e.m112603a("misk_spt", String.valueOf(C16494ak.m113017a()));
        String strM113054c = C16494ak.m113054c();
        if (!TextUtils.isEmpty(strM113054c)) {
            c16436e.m112603a("misk_spt_det", strM113054c);
        }
        String str = this.f124940e;
        if (str != null) {
            String customInfoByUnitId = CustomInfoManager.getInstance().getCustomInfoByUnitId(str, this.f124941f ? 7 : 8);
            if (!TextUtils.isEmpty(customInfoByUnitId)) {
                c16436e.m112603a("ch_info", customInfoByUnitId);
            }
            C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), str);
            if (c16184kM111494d != null && !TextUtils.isEmpty(c16184kM111494d.m111420a())) {
                c16436e.m112603a("u_stid", c16184kM111494d.m111420a());
            }
        }
        String strM112475a = C16395b.m112475a(this.f124940e, "reward");
        C16429b.m112578a(c16436e, MBridgeConstans.PROPERTIES_UNIT_ID, this.f124940e);
        if (!TextUtils.isEmpty(this.f124939d)) {
            C16429b.m112578a(c16436e, MBridgeConstans.PLACEMENT_ID, this.f124939d);
        }
        C17519c c17519cM115785a = C17518b.m115780a().m115785a(C16315c.m112030m().m111997k(), this.f124940e);
        if (c17519cM115785a != null) {
            iM115860t = c17519cM115785a.m115860t();
            iM115862u = c17519cM115785a.m115862u();
        } else {
            iM115860t = 0;
            iM115862u = 0;
        }
        C16429b.m112578a(c16436e, "ad_num", String.valueOf(iM115860t));
        C16429b.m112578a(c16436e, "tnum", String.valueOf(this.f124938c != 287 ? iM115862u : 1));
        C16429b.m112578a(c16436e, "only_impression", "1");
        C16429b.m112578a(c16436e, "ping_mode", "1");
        C16429b.m112578a(c16436e, C16436e.f123299d, strM112475a);
        C16429b.m112578a(c16436e, CampaignEx.JSON_KEY_AD_SOURCE_ID, "1");
        String str2 = C16436e.f123301f;
        String str3 = MBridgeGlobalCommon.SESSION_ID;
        if (str3 == null) {
            str3 = "";
        }
        C16429b.m112578a(c16436e, str2, str3);
        C16429b.m112578a(c16436e, "ad_type", String.valueOf(this.f124938c));
        if (!TextUtils.isEmpty(this.f124942g)) {
            C16429b.m112578a(c16436e, "token", this.f124942g);
        }
        if (this.f124938c == 287) {
            int i3 = this.f124943h;
            if (i3 == C16393a.f123061I || i3 == C16393a.f123060H) {
                C16429b.m112578a(c16436e, "ivrwd", "1");
            } else {
                C16429b.m112578a(c16436e, "ivrwd", "0");
            }
        }
        if (c17519cM115785a != null && !TextUtils.isEmpty(c17519cM115785a.m115842k())) {
            C16429b.m112578a(c16436e, "u_stid", c17519cM115785a.m115842k());
        }
        C17517a c17517aM115791b = C17518b.m115780a().m115791b();
        if (c17517aM115791b != null && !TextUtils.isEmpty(c17517aM115791b.m115765b())) {
            C16429b.m112578a(c16436e, "r_stid", c17517aM115791b.m115765b());
        }
        C16429b.m112578a(c16436e, "rw_plus", this.f124944i ? "1" : "0");
        String strM113062d = C16494ak.m113062d(this.f124940e);
        if (!TextUtils.isEmpty(strM113062d)) {
            C16429b.m112578a(c16436e, "j", strM113062d);
        }
        C16437f.m112607a(c16436e, this.f124937b);
        C16437f.m112606a(c16436e);
        C16437f.m112610c(c16436e);
        C16437f.m112612e(c16436e);
        C16437f.m112613f(c16436e);
        return c16436e.m112601a();
    }
}
