package com.mbridge.msdk.foundation.same.net.p266f;

import android.content.Context;
import android.text.TextUtils;
import com.json.C12918ad;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16492ai;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.p244e.C16300c;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.f */
/* JADX INFO: loaded from: classes12.dex */
public final class C16437f {
    /* JADX INFO: renamed from: a */
    public static void m112606a(C16436e c16436e) {
        c16436e.m112603a("api_version", C16393a.f123080d);
    }

    /* JADX INFO: renamed from: a */
    public static void m112607a(C16436e c16436e, Context context) {
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            c16436e.m112603a("withGP", C16485ab.m112932v() + "");
            c16436e.m112603a("has_wx", C16485ab.m112933v(context) + "");
            c16436e.m112603a("integrated_wx", C16485ab.m112940z() + "");
            c16436e.m112603a("opensdk_ver", C16485ab.m112930u() + "");
            c16436e.m112603a("wx_api_ver", C16485ab.m112894c(C16315c.m112030m().m111994h()) + "");
            c16436e.m112603a("mnc", C16485ab.m112913l(C16315c.m112030m().m111984c()));
            c16436e.m112603a("mcc", C16485ab.m112911k(C16315c.m112030m().m111984c()));
            String strM112906i = C16485ab.m112906i();
            if (!TextUtils.isEmpty(strM112906i)) {
                c16436e.m112603a("hardware", strM112906i);
            }
            C16313c.m112025j();
            if (C16303a.m111877a().m111879a(MBridgeConstans.AUTHORITY_DNT, 0) == 1) {
                c16436e.m112603a("dnt", "1");
            }
            c16436e.m112603a(C16436e.f123298c, C16313c.m112025j().m112019f() + "");
            c16436e.m112603a("adid_limit", C16508f.m113128a() + "");
            c16436e.m112603a("adid_limit_dev", AbstractC16312b.m112006b() ? "1" : "0");
        }
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
            c16436e.m112603a(C16436e.f123296a, C16492ai.m112994b() + "");
            c16436e.m112603a(C16436e.f123297b, C16492ai.m112991a() + "");
            c16436e.m112603a(C16436e.f123302g, C16485ab.m112916n());
        }
        c16436e.m112603a("pkg_source", C16485ab.m112891a(C16485ab.m112901f(context), context));
        if (C16315c.m112030m().m111995i() != null) {
            c16436e.m112603a("web_env", C16315c.m112030m().m111995i().toString());
        }
        c16436e.m112603a("http_req", "2");
        C16438g.m112618a(c16436e, context);
        m112608a(c16436e, true);
        m112614g(c16436e);
        m112609b(c16436e);
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        if (c16180gM111490b.m111271K() == 1) {
            c16436e.m112603a("gdpr_consent", C16313c.m112025j().m112020g() + "");
        } else if (c16180gM111490b.m111299aH()) {
            c16436e.m112603a("gdpr_consent", C16313c.m112025j().m112020g() + "");
        }
        String strM112022i = C16313c.m112025j().m112022i();
        if (!TextUtils.isEmpty(strM112022i)) {
            c16436e.m112603a("tc_string", strM112022i);
        }
        m112615h(c16436e);
        m112616i(c16436e);
        C16438g.m112617a(c16436e);
    }

    /* JADX INFO: renamed from: a */
    private static void m112608a(C16436e c16436e, boolean z2) {
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (c16180gM111490b != null) {
            if (!TextUtils.isEmpty(c16180gM111490b.m111340d()) && z2) {
                c16436e.m112603a("a_stid", c16180gM111490b.m111340d());
            }
            try {
                C16438g.m112619a(c16436e, contextM111984c, z2, c16180gM111490b);
            } catch (Exception e3) {
                C16489af.m112967b("CommonRequestParamsForAdd", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m112609b(C16436e c16436e) {
        try {
            if (TextUtils.isEmpty(C16393a.f123074V)) {
                C16393a.f123074V = C16303a.m111877a().m111880a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B);
            }
            if (!TextUtils.isEmpty(C16393a.f123074V)) {
                c16436e.m112603a(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C16393a.f123074V);
            }
            if (TextUtils.isEmpty(C16393a.f123083g)) {
                C16393a.f123083g = C16303a.m111877a().m111880a("c");
            }
            if (TextUtils.isEmpty(C16393a.f123083g)) {
                return;
            }
            c16436e.m112603a("c", C16393a.f123083g);
        } catch (Exception e3) {
            C16489af.m112967b("CommonRequestParamsForAdd", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m112610c(C16436e c16436e) {
        c16436e.m112603a("dyview_type", C16393a.f123099w);
    }

    /* JADX INFO: renamed from: d */
    public static void m112611d(C16436e c16436e) {
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            c16436e.m112603a("withGP", C16485ab.m112932v() + "");
            c16436e.m112603a("has_wx", C16485ab.m112933v(C16315c.m112030m().m111984c()) + "");
            c16436e.m112603a("integrated_wx", C16485ab.m112940z() + "");
            c16436e.m112603a("opensdk_ver", C16485ab.m112930u() + "");
            c16436e.m112603a("wx_api_ver", C16485ab.m112894c(C16315c.m112030m().m111994h()) + "");
            c16436e.m112603a("mnc", C16485ab.m112913l(C16315c.m112030m().m111984c()));
            c16436e.m112603a("mcc", C16485ab.m112911k(C16315c.m112030m().m111984c()));
            String strM112906i = C16485ab.m112906i();
            if (!TextUtils.isEmpty(strM112906i)) {
                c16436e.m112603a("hardware", strM112906i);
            }
            c16436e.m112603a("adid_limit", C16508f.m113128a() + "");
            c16436e.m112603a("adid_limit_dev", AbstractC16312b.m112006b() ? "1" : "0");
        }
        if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
            c16436e.m112603a(C16436e.f123302g, C16485ab.m112916n());
        }
        C16438g.m112620b(c16436e);
        m112608a(c16436e, false);
        m112614g(c16436e);
        m112609b(c16436e);
        m112615h(c16436e);
        m112616i(c16436e);
    }

    /* JADX INFO: renamed from: e */
    public static void m112612e(C16436e c16436e) {
        if (C16485ab.m112922q() == 0) {
            return;
        }
        c16436e.m112603a("tun", C16485ab.m112922q() + "");
    }

    /* JADX INFO: renamed from: f */
    public static void m112613f(C16436e c16436e) {
        if (c16436e != null) {
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                c16436e.m112602a("model");
                c16436e.m112602a("brand");
                c16436e.m112602a("screen_size");
                c16436e.m112602a("sub_ip");
                c16436e.m112602a("network_type");
                c16436e.m112602a("useragent");
                c16436e.m112602a(C12918ad.f95425U);
                c16436e.m112602a("language");
                c16436e.m112602a("network_str");
                c16436e.m112602a(CommonUrlParts.OS_VERSION);
                c16436e.m112602a("country_code");
                c16436e.m112602a("cronet_env");
                c16436e.m112602a("adid_limit");
                c16436e.m112602a("adid_limit_dev");
            }
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_OTHER)) {
                c16436e.m112602a(C16436e.f123296a);
                c16436e.m112602a(C16436e.f123297b);
                c16436e.m112602a("power_rate");
                c16436e.m112602a("charging");
                c16436e.m112602a("timezone");
            }
            if (!C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                c16436e.m112602a(C12918ad.f95392D0);
                c16436e.m112602a("gaid2");
                c16436e.m112602a("az_aid_info");
            }
            C16438g.m112621c(c16436e);
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m112614g(C16436e c16436e) {
        int iM112928t = C16485ab.m112928t();
        if (iM112928t != -1) {
            c16436e.m112603a("unknown_source", iM112928t + "");
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m112615h(C16436e c16436e) {
        String strM113138e = C16508f.m113138e();
        if (TextUtils.isEmpty(strM113138e)) {
            return;
        }
        c16436e.m112603a("az_aid_info", strM113138e);
    }

    /* JADX INFO: renamed from: i */
    private static void m112616i(C16436e c16436e) {
        String str = C16300c.f122653a;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        c16436e.m112603a("cronet_env", str);
    }
}
