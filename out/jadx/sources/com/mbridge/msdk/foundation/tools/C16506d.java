package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.d */
/* JADX INFO: loaded from: classes12.dex */
public class C16506d {

    /* JADX INFO: renamed from: a */
    public int f123582a;

    /* JADX INFO: renamed from: b */
    public int f123583b;

    /* JADX INFO: renamed from: c */
    public String f123584c;

    /* JADX INFO: renamed from: d */
    public String f123585d;

    /* JADX INFO: renamed from: e */
    public String f123586e;

    /* JADX INFO: renamed from: f */
    public String f123587f;

    /* JADX INFO: renamed from: g */
    public String f123588g;

    /* JADX INFO: renamed from: h */
    public String f123589h;

    /* JADX INFO: renamed from: j */
    public String f123591j;

    /* JADX INFO: renamed from: k */
    public String f123592k;

    /* JADX INFO: renamed from: m */
    public int f123594m;

    /* JADX INFO: renamed from: n */
    public String f123595n;

    /* JADX INFO: renamed from: o */
    public String f123596o;

    /* JADX INFO: renamed from: p */
    public String f123597p;

    /* JADX INFO: renamed from: r */
    public String f123599r;

    /* JADX INFO: renamed from: s */
    public String f123600s;

    /* JADX INFO: renamed from: t */
    public String f123601t;

    /* JADX INFO: renamed from: v */
    public String f123603v;

    /* JADX INFO: renamed from: q */
    public String f123598q = "android";

    /* JADX INFO: renamed from: i */
    public String f123590i = C16485ab.m112915m();

    /* JADX INFO: renamed from: u */
    public String f123602u = C16485ab.m112934w();

    /* JADX INFO: renamed from: l */
    public String f123593l = C16508f.m113135c();

    public C16506d(Context context) {
        int iM112914m = C16485ab.m112914m(context);
        this.f123595n = String.valueOf(iM112914m);
        this.f123596o = C16485ab.m112890a(context, iM112914m);
        this.f123591j = C16485ab.m112903g(context);
        this.f123586e = C16315c.m112030m().m111980b();
        this.f123585d = C16315c.m112030m().m111997k();
        this.f123601t = String.valueOf(C16494ak.m113066f(context));
        this.f123600s = String.valueOf(C16494ak.m113064e(context));
        this.f123599r = String.valueOf(C16494ak.m113059d(context));
        this.f123603v = C16315c.m112030m().m111995i().toString();
        this.f123588g = C16485ab.m112936x();
        this.f123594m = C16494ak.m113017a();
        if (context.getResources().getConfiguration().orientation == 2) {
            this.f123597p = C14170v8.h.f104129C;
        } else {
            this.f123597p = C14170v8.h.f104131D;
        }
        this.f123587f = C16393a.f123074V;
        this.f123589h = C16393a.f123083g;
        this.f123592k = C16485ab.m112916n();
        this.f123584c = C16508f.m113137d();
        this.f123582a = C16508f.m113128a();
        this.f123583b = AbstractC16312b.m112006b() ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject mo113126a() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                jSONObject.put(C14170v8.h.f104137G, this.f123590i);
                jSONObject.put("system_version", this.f123602u);
                jSONObject.put("network_type", this.f123595n);
                jSONObject.put("network_type_str", this.f123596o);
                jSONObject.put("device_ua", this.f123591j);
                jSONObject.put("has_wx", C16485ab.m112933v(C16315c.m112030m().m111984c()));
                jSONObject.put("integrated_wx", C16485ab.m112940z());
                jSONObject.put("opensdk_ver", C16485ab.m112930u() + "");
                jSONObject.put("wx_api_ver", C16485ab.m112894c(C16315c.m112030m().m111994h()) + "");
                jSONObject.put("brand", this.f123588g);
                jSONObject.put("mnc", C16485ab.m112913l(C16315c.m112030m().m111984c()));
                jSONObject.put("mcc", C16485ab.m112911k(C16315c.m112030m().m111984c()));
                jSONObject.put("adid_limit", this.f123582a);
                jSONObject.put("adid_limit_dev", this.f123583b);
            }
            jSONObject.put("plantform", this.f123598q);
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
                jSONObject.put("google_ad_id", this.f123593l);
                jSONObject.put("az_aid_info", this.f123584c);
            }
            jSONObject.put("appkey", this.f123586e);
            jSONObject.put("appId", this.f123585d);
            jSONObject.put(CommonUrlParts.SCREEN_WIDTH, this.f123601t);
            jSONObject.put(CommonUrlParts.SCREEN_HEIGHT, this.f123600s);
            jSONObject.put("orientation", this.f123597p);
            jSONObject.put("scale", this.f123599r);
            jSONObject.put(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, this.f123587f);
            jSONObject.put("c", this.f123589h);
            jSONObject.put("web_env", this.f123603v);
            jSONObject.put("f", this.f123592k);
            jSONObject.put("misk_spt", this.f123594m);
            if (C16485ab.m112922q() != 0) {
                jSONObject.put("tun", C16485ab.m112922q());
            }
            jSONObject.put(C16436e.f123298c, C16313c.m112025j().m112019f() + "");
            if (C16313c.m112025j().m112027c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("adid_limit", this.f123582a);
                jSONObject2.put("adid_limit_dev", this.f123583b);
                jSONObject.put("dvi", C16528z.m113185b(jSONObject2.toString()));
            }
            if (!AbstractC16312b.m112004a()) {
                jSONObject.put("dev_source", "2");
            }
            if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
                jSONObject.put("re_domain", "1");
            }
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return jSONObject;
    }
}
