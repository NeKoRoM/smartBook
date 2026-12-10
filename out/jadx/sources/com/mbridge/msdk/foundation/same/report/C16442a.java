package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.C16418Aa;
import com.mbridge.msdk.foundation.same.net.C16419a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16528z;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C16442a {
    /* JADX INFO: renamed from: a */
    public static JSONObject m112625a() {
        JSONObject jSONObject;
        Context contextM111984c = C16315c.m112030m().m111984c();
        try {
            jSONObject = C16466i.m112812a(contextM111984c).m112605c();
        } catch (Exception e3) {
            C16489af.m112968b("CommonDeviceInfo", "getCommonProperty error", e3);
            jSONObject = null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            if (TextUtils.isEmpty(C16393a.f123074V)) {
                C16393a.f123074V = C16303a.m111877a().m111880a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
            }
            if (!TextUtils.isEmpty(C16393a.f123074V)) {
                jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
            }
            if (TextUtils.isEmpty(C16393a.f123083g)) {
                C16393a.f123083g = C16303a.m111877a().m111880a("c");
            }
            if (!TextUtils.isEmpty(C16393a.f123083g)) {
                jSONObject.put("c", C16393a.f123083g);
            }
            jSONObject.put("open", C16393a.f123071S);
            String strM112559a = C16418Aa.m112559a();
            if (strM112559a == null) {
                strM112559a = "";
            }
            jSONObject.put("channel", strM112559a);
            jSONObject.put("band_width", C16419a.m112564a().m112565b());
            if (!AbstractC16312b.m112004a()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            JSONObject jSONObjectM112626a = m112626a(c16180gM111490b);
            if (jSONObjectM112626a != null) {
                String string = jSONObjectM112626a.toString();
                if (!TextUtils.isEmpty(string)) {
                    String strM113185b = C16528z.m113185b(string);
                    if (!TextUtils.isEmpty(strM113185b)) {
                        jSONObject.put("dvi", strM113185b);
                    }
                }
            }
            jSONObject.put("app_id", C16315c.m112030m().m111997k());
            jSONObject.put("m_sdk", "msdk");
            jSONObject.put("lqswt", String.valueOf(1));
            jSONObject.put("network_available", String.valueOf(C16494ak.m113086m(contextM111984c)));
            String strM111375r = "UNKNOWN";
            if (c16180gM111490b != null) {
                strM111375r = c16180gM111490b.m111375r();
                jSONObject.put("a_stid", c16180gM111490b.m111340d());
            }
            jSONObject.put("country_code", strM111375r);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static JSONObject m112626a(C16180g c16180g) {
        try {
            return C16466i.m112813a(C16315c.m112030m().m111984c(), c16180g);
        } catch (Exception unused) {
            return null;
        }
    }
}
