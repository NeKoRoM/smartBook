package com.mbridge.msdk.newreward.function.p304f;

import android.content.Context;
import android.os.Build;
import com.json.C12918ad;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.C16418Aa;
import com.mbridge.msdk.foundation.same.net.C16419a;
import com.mbridge.msdk.foundation.same.net.p265e.C16429b;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p244e.C16299b;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.f.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC16775a {

    /* JADX INFO: renamed from: a */
    private static Map<String, String> f124924a;

    /* JADX INFO: renamed from: a */
    protected final Map<String, String> m114172a() {
        if (f124924a == null) {
            C16436e c16436e = new C16436e();
            c16436e.m112603a(C12918ad.f95385A, "1");
            c16436e.m112603a(CommonUrlParts.OS_VERSION, Build.VERSION.RELEASE);
            Context contextM111984c = C16315c.m112030m().m111984c();
            c16436e.m112603a("package_name", C16485ab.m112901f(contextM111984c));
            c16436e.m112603a(CommonUrlParts.APP_VERSION, C16485ab.m112923q(contextM111984c));
            c16436e.m112603a("app_version_code", C16485ab.m112925r(contextM111984c) + "");
            c16436e.m112603a("orientation", C16485ab.m112927s(contextM111984c) + "");
            c16436e.m112603a("model", C16485ab.m112905h());
            c16436e.m112603a("brand", C16485ab.m112936x());
            c16436e.m112603a("gaid2", C16508f.m113133b());
            c16436e.m112603a(C12918ad.f95392D0, "");
            int iM112914m = C16485ab.m112914m(contextM111984c);
            c16436e.m112603a("network_type", iM112914m + "");
            c16436e.m112603a("network_str", C16485ab.m112890a(contextM111984c, iM112914m));
            c16436e.m112603a("language", C16485ab.m112929t(contextM111984c));
            c16436e.m112603a("timezone", C16485ab.m112938y());
            c16436e.m112603a("useragent", C16485ab.m112902g());
            c16436e.m112603a("sdk_version", MBConfiguration.SDK_VERSION);
            c16436e.m112603a("screen_size", C16485ab.m112908j(contextM111984c) + "x" + C16485ab.m112904h(contextM111984c));
            C16429b.m112578a(c16436e, "app_id", C16315c.m112030m().m111997k());
            c16436e.m112603a("band_width", C16419a.m112564a().m112565b() + "");
            c16436e.m112603a("open", C16393a.f123071S);
            if (!AbstractC16312b.m112004a()) {
                c16436e.m112603a("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                c16436e.m112603a("re_domain", "1");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strM111998l = C16315c.m112030m().m111998l();
            C16429b.m112578a(c16436e, "sign", strM111998l);
            c16436e.m112603a("ts", jCurrentTimeMillis + "");
            if (C16299b.m111872a()) {
                c16436e.m112603a("st", SameMD5.getMD5(strM111998l + jCurrentTimeMillis));
            } else {
                c16436e.m112603a("st", SameMD5.getMD5(jCurrentTimeMillis + strM111998l));
            }
            f124924a = c16436e.m112601a();
        }
        Map<String, String> map = f124924a;
        if (map != null) {
            String strM112559a = C16418Aa.m112559a();
            map.put("channel", strM112559a != null ? strM112559a : "");
        }
        return f124924a;
    }
}
