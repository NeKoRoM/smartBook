package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.AbstractC16310a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.tracker.C17130e;
import com.mbridge.msdk.tracker.InterfaceC17131f;
import com.mbridge.msdk.tracker.InterfaceC17133h;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.c */
/* JADX INFO: loaded from: classes9.dex */
public class C16450c {

    /* JADX INFO: renamed from: a */
    private static final String f123343a = "c";

    /* JADX INFO: renamed from: a */
    public static JSONObject m112668a() {
        return C16442a.m112625a();
    }

    /* JADX INFO: renamed from: a */
    public static void m112669a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            jSONObject.remove("model");
            jSONObject.remove("brand");
            jSONObject.remove("screen_size");
            jSONObject.remove("sub_ip");
            jSONObject.remove("network_type");
            jSONObject.remove("useragent");
            jSONObject.remove(C12918ad.f95425U);
            jSONObject.remove("language");
            jSONObject.remove("network_str");
            jSONObject.remove("mnc");
            jSONObject.remove("mcc");
            jSONObject.remove(CommonUrlParts.OS_VERSION);
            jSONObject.remove("gp_version");
            jSONObject.remove("country_code");
        }
        if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
            jSONObject.remove(C16436e.f123296a);
            jSONObject.remove(C16436e.f123297b);
            jSONObject.remove("power_rate");
            jSONObject.remove("charging");
            jSONObject.remove("timezone");
        }
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            return;
        }
        jSONObject.remove(C12918ad.f95392D0);
        jSONObject.remove("gaid2");
        jSONObject.remove(CommonUrlParts.HUAWEI_OAID);
        jSONObject.remove("az_aid_info");
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ boolean m112670a(C17130e c17130e) {
        if (c17130e == null || TextUtils.isEmpty(c17130e.m114567a())) {
            return false;
        }
        String strM114567a = c17130e.m114567a();
        if (TextUtils.isEmpty(strM114567a)) {
            return false;
        }
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            return true;
        }
        return C16445b.m112633a(c16180gM111490b, strM114567a);
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC17131f m112671b() {
        return new InterfaceC17131f() { // from class: com.mbridge.msdk.foundation.same.report.c.1
            @Override // com.mbridge.msdk.tracker.InterfaceC17131f
            /* JADX INFO: renamed from: a */
            public final boolean mo112674a(C17130e c17130e) throws Exception {
                return C16450c.m112670a(c17130e);
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC17133h m112672c() {
        return new InterfaceC17133h() { // from class: com.mbridge.msdk.foundation.same.report.c.2
            @Override // com.mbridge.msdk.tracker.InterfaceC17133h
            /* JADX INFO: renamed from: a */
            public final JSONObject mo112675a(C17130e c17130e) {
                if (c17130e == null) {
                    return null;
                }
                JSONObject jSONObjectM114579d = c17130e.m114579d();
                if (jSONObjectM114579d == null) {
                    jSONObjectM114579d = new JSONObject();
                }
                try {
                    jSONObjectM114579d.put(C14170v8.h.f104159W, c17130e.m114567a());
                    Context contextM111984c = C16315c.m112030m().m111984c();
                    int iM112914m = C16485ab.m112914m(contextM111984c);
                    if (!jSONObjectM114579d.has("network_type")) {
                        jSONObjectM114579d.put("network_type", iM112914m);
                        jSONObjectM114579d.put("network_str", C16485ab.m112890a(contextM111984c, iM112914m));
                    }
                    if (!jSONObjectM114579d.has("st")) {
                        jSONObjectM114579d.put("st", System.currentTimeMillis());
                    }
                    String strOptString = jSONObjectM114579d.optString(MBridgeConstans.PROPERTIES_UNIT_ID, "");
                    if (!TextUtils.isEmpty(strOptString)) {
                        String str = AbstractC16310a.f122711b.get(strOptString);
                        jSONObjectM114579d.put("u_stid", str != null ? str : "");
                    }
                    if (!TextUtils.isEmpty(C16393a.f123074V) && !jSONObjectM114579d.has(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                        jSONObjectM114579d.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
                    }
                    if (!TextUtils.isEmpty(C16393a.f123083g) && !jSONObjectM114579d.has("c")) {
                        jSONObjectM114579d.put("c", C16393a.f123083g);
                    }
                } catch (Exception e3) {
                    C16489af.m112967b(C16450c.f123343a, e3.getMessage());
                }
                return jSONObjectM114579d;
            }
        };
    }
}
