package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import com.json.mediationsdk.impressionData.ImpressionData;
import io.appmetrica.analytics.billinginterface.internal.config.BillingConfig;
import io.appmetrica.analytics.coreutils.internal.parsing.RemoteConfigJsonUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import io.appmetrica.analytics.networktasks.internal.RetryPolicyConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Zk */
/* JADX INFO: loaded from: classes8.dex */
public final class C23953Zk {

    /* JADX INFO: renamed from: a */
    public final C24495ua f164314a;

    /* JADX INFO: renamed from: b */
    public final C23798T9 f164315b;

    /* JADX INFO: renamed from: c */
    public final C23854Vh f164316c;

    /* JADX INFO: renamed from: d */
    public final C23754Rd f164317d;

    /* JADX INFO: renamed from: e */
    public final C23571Jl f164318e;

    /* JADX INFO: renamed from: f */
    public final C24383q2 f164319f;

    /* JADX INFO: renamed from: g */
    public final C24566x3 f164320g;

    /* JADX INFO: renamed from: h */
    public final C24331o2 f164321h;

    /* JADX INFO: renamed from: i */
    public final C24022cb f164322i;

    /* JADX INFO: renamed from: j */
    public final C23499Gl f164323j;

    /* JADX INFO: renamed from: k */
    public final C23849Vc f164324k;

    /* JADX INFO: renamed from: l */
    public final C23339A9 f164325l;

    public C23953Zk() {
        this(new C24022cb(), new C24495ua(), new C23798T9(), new C23854Vh(), new C23754Rd(), new C23571Jl(), new C24566x3(), new C24383q2(), new C24331o2(), new C23499Gl(), new C23849Vc(), new C23339A9());
    }

    public C23953Zk(C24022cb c24022cb, C24495ua c24495ua, C23798T9 c23798t9, C23854Vh c23854Vh, C23754Rd c23754Rd, C23571Jl c23571Jl, C24566x3 c24566x3, C24383q2 c24383q2, C24331o2 c24331o2, C23499Gl c23499Gl, C23849Vc c23849Vc, C23339A9 c23339a9) {
        this.f164314a = c24495ua;
        this.f164315b = c23798t9;
        this.f164316c = c23854Vh;
        this.f164317d = c23754Rd;
        this.f164318e = c23571Jl;
        this.f164320g = c24566x3;
        this.f164319f = c24383q2;
        this.f164321h = c24331o2;
        this.f164322i = c24022cb;
        this.f164323j = c23499Gl;
        this.f164324k = c23849Vc;
        this.f164325l = c23339a9;
    }

    /* JADX INFO: renamed from: a */
    public final void m144846a(C24085el c24085el, C23968ab c23968ab) {
        long jOptLong;
        long jOptLong2;
        String string;
        ArrayList arrayListM145877a;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4 = c23968ab.optJSONObject("queries");
        if (jSONObjectOptJSONObject4 != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject4.optJSONObject("list")) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("host")) != null) {
            c24085el.f164733g = jSONObjectOptJSONObject3.optString("url", null);
        }
        Object jSONObject = new JSONObject();
        try {
            jSONObject = c23968ab.get("distribution_customization");
        } catch (Throwable unused) {
        }
        JSONObject jSONObjectOptJSONObject5 = ((JSONObject) jSONObject).optJSONObject("clids");
        if (jSONObjectOptJSONObject5 != null) {
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObjectOptJSONObject5.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject6 = jSONObjectOptJSONObject5.optJSONObject(next);
                if (jSONObjectOptJSONObject6 != null && jSONObjectOptJSONObject6.has("value")) {
                    map.put(next, jSONObjectOptJSONObject6.getString("value"));
                }
            }
            c24085el.f164736j = AbstractC23523Hl.m144225a((Map) map);
        }
        JSONObject jSONObjectOptJSONObject7 = c23968ab.optJSONObject(CommonUrlParts.LOCALE);
        String string2 = "";
        c24085el.f164739m = (jSONObjectOptJSONObject7 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)) == null || !jSONObjectOptJSONObject.optBoolean("reliable", false)) ? "" : jSONObjectOptJSONObject.optString("value", "");
        JSONObject jSONObjectOptJSONObject8 = c23968ab.optJSONObject("time");
        if (jSONObjectOptJSONObject8 != null) {
            try {
                c24085el.f164738l = Long.valueOf(jSONObjectOptJSONObject8.getLong("max_valid_difference_seconds"));
            } catch (Throwable unused2) {
            }
        }
        C24584xl c24584xl = new C24584xl();
        JSONObject jSONObjectOptJSONObject9 = c23968ab.optJSONObject("stat_sending");
        if (jSONObjectOptJSONObject9 != null) {
            c24584xl.f165971a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject9, "disabled_reporting_interval_seconds", c24584xl.f165971a);
        }
        this.f164318e.getClass();
        c24085el.f164742p = new C23547Il(c24584xl.f165971a);
        this.f164315b.getClass();
        C24480tl c24480tl = new C24480tl();
        try {
            Object jSONObject2 = new JSONObject();
            try {
                jSONObject2 = c23968ab.get("features");
            } catch (Throwable unused3) {
            }
            JSONObject jSONObjectOptJSONObject10 = ((JSONObject) jSONObject2).optJSONObject("list");
            if (jSONObjectOptJSONObject10 != null) {
                C24567x4 c24567x4 = new C24567x4();
                c24567x4.f165935a = C23798T9.m144622a(jSONObjectOptJSONObject10, "permissions_collecting", c24480tl.f165787a);
                c24567x4.f165936b = C23798T9.m144622a(jSONObjectOptJSONObject10, "features_collecting", c24480tl.f165788b);
                c24567x4.f165937c = C23798T9.m144622a(jSONObjectOptJSONObject10, "google_aid", c24480tl.f165789c);
                c24567x4.f165938d = C23798T9.m144622a(jSONObjectOptJSONObject10, "sim_info", c24480tl.f165790d);
                c24567x4.f165939e = C23798T9.m144622a(jSONObjectOptJSONObject10, "huawei_oaid", c24480tl.f165791e);
                c24567x4.f165940f = jSONObjectOptJSONObject10.has("ssl_pinning") ? Boolean.valueOf(jSONObjectOptJSONObject10.getJSONObject("ssl_pinning").getBoolean("enabled")) : null;
                c24085el.f164728b = new C24619z4(c24567x4);
            }
        } catch (Throwable unused4) {
        }
        this.f164314a.getClass();
        try {
            Object jSONObject3 = new JSONObject();
            try {
                jSONObject3 = c23968ab.get("query_hosts");
            } catch (Throwable unused5) {
            }
            JSONObject jSONObjectOptJSONObject11 = ((JSONObject) jSONObject3).optJSONObject("list");
            if (jSONObjectOptJSONObject11 != null) {
                try {
                    string = jSONObjectOptJSONObject11.getJSONObject("get_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused6) {
                    string = "";
                }
                if (!TextUtils.isEmpty(string)) {
                    c24085el.f164730d = string;
                }
                ArrayList arrayListM145877a2 = C24495ua.m145877a(jSONObjectOptJSONObject11, "report");
                if (!AbstractC24168hn.m145266a((Collection) arrayListM145877a2)) {
                    c24085el.f164731e = arrayListM145877a2;
                }
                try {
                    string2 = jSONObjectOptJSONObject11.getJSONObject("report_ad").getJSONArray("urls").getString(0);
                } catch (Throwable unused7) {
                }
                if (!TextUtils.isEmpty(string2)) {
                    c24085el.f164732f = string2;
                }
                ArrayList arrayListM145877a3 = C24495ua.m145877a(jSONObjectOptJSONObject11, "startup");
                if (!AbstractC24168hn.m145266a((Collection) arrayListM145877a3)) {
                    c24085el.f164729c = arrayListM145877a3;
                }
                ArrayList arrayListM145877a4 = C24495ua.m145877a(jSONObjectOptJSONObject11, "diagnostic");
                if (!AbstractC24168hn.m145266a((Collection) arrayListM145877a4)) {
                    c24085el.f164740n = arrayListM145877a4;
                }
                HashMap map2 = new HashMap();
                Iterator<String> itKeys2 = jSONObjectOptJSONObject11.keys();
                while (itKeys2.hasNext()) {
                    String next2 = itKeys2.next();
                    if (!C24495ua.f165820a.contains(next2) && (arrayListM145877a = C24495ua.m145877a(jSONObjectOptJSONObject11, next2)) != null) {
                        map2.put(next2, arrayListM145877a);
                    }
                }
                c24085el.f164741o = map2;
            }
        } catch (Throwable unused8) {
        }
        this.f164316c.getClass();
        C24610yl c24610yl = new C24610yl();
        JSONObject jSONObjectOptJSONObject12 = c23968ab.optJSONObject("retry_policy");
        int iOptInt = c24610yl.f166035w;
        int iOptInt2 = c24610yl.f166036x;
        if (jSONObjectOptJSONObject12 != null) {
            iOptInt = jSONObjectOptJSONObject12.optInt("max_interval_seconds", iOptInt);
            iOptInt2 = jSONObjectOptJSONObject12.optInt("exponential_multiplier", c24610yl.f166036x);
        }
        c24085el.f164743q = new RetryPolicyConfig(iOptInt, iOptInt2);
        this.f164317d.getClass();
        if (c24085el.f164728b.f166050a) {
            JSONObject jSONObjectOptJSONObject13 = c23968ab.optJSONObject("permissions_collecting");
            C24532vl c24532vl = new C24532vl();
            if (jSONObjectOptJSONObject13 != null) {
                jOptLong = jSONObjectOptJSONObject13.optLong("check_interval_seconds", c24532vl.f165882a);
                jOptLong2 = jSONObjectOptJSONObject13.optLong("force_send_interval_seconds", c24532vl.f165883b);
            } else {
                jOptLong = c24532vl.f165882a;
                jOptLong2 = c24532vl.f165883b;
            }
            c24085el.f164737k = new C23707Pd(jOptLong, jOptLong2);
        }
        C24357p2 c24357p2 = this.f164319f.f165548a;
        C24376pl c24376pl = new C24376pl();
        JSONObject jSONObjectOptJSONObject14 = c23968ab.optJSONObject("auto_inapp_collecting");
        if (jSONObjectOptJSONObject14 != null) {
            c24376pl.f165537a = jSONObjectOptJSONObject14.optInt("send_frequency_seconds", c24376pl.f165537a);
            c24376pl.f165538b = jSONObjectOptJSONObject14.optInt("first_collecting_inapp_max_age_seconds", c24376pl.f165538b);
        }
        c24357p2.getClass();
        c24085el.f164744r = new BillingConfig(c24376pl.f165537a, c24376pl.f165538b);
        C24566x3 c24566x3 = this.f164320g;
        c24566x3.getClass();
        C24402ql c24402ql = new C24402ql();
        JSONObject jSONObjectOptJSONObject15 = c23968ab.optJSONObject("cache_control");
        if (jSONObjectOptJSONObject15 != null) {
            c24402ql.f165604a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject15, "last_known_location_ttl", c24402ql.f165604a);
        }
        c24566x3.f165934a.getClass();
        c24085el.f164745s = new C24488u3(c24402ql.f165604a);
        this.f164321h.getClass();
        C24331o2.m145601a(c24085el, c23968ab);
        C23499Gl c23499Gl = this.f164323j;
        c23499Gl.getClass();
        JSONObject jSONObjectOptJSONObject16 = c23968ab.optJSONObject("startup_update");
        C24558wl c24558wl = new C24558wl();
        Integer numM144920a = AbstractC23995bb.m144920a(jSONObjectOptJSONObject16, "interval_seconds", null);
        if (numM144920a != null) {
            c24558wl.f165920a = numM144920a.intValue();
        }
        c23499Gl.f163298a.getClass();
        c24085el.f164747u = new C23451El(c24558wl.f165920a);
        Map<String, C23538Ic> mapMo143940b = this.f164324k.f163954a.mo143940b();
        C23825Uc c23825Uc = new C23825Uc(c23968ab);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, C23538Ic> entry : mapMo143940b.entrySet()) {
            Object objInvoke = c23825Uc.invoke(entry);
            if (objInvoke != null) {
                linkedHashMap.put(entry.getKey(), objInvoke);
            }
        }
        c24085el.f164748v = linkedHashMap;
        C24624z9 c24624z9 = this.f164325l.f162947a;
        C24454sl c24454sl = new C24454sl();
        JSONObject jSONObjectOptJSONObject17 = c23968ab.optJSONObject("external_attribution");
        if (jSONObjectOptJSONObject17 != null) {
            c24454sl.f165716a = RemoteConfigJsonUtils.extractMillisFromSecondsOrDefault(jSONObjectOptJSONObject17, "collecting_interval_seconds", c24454sl.f165716a);
        }
        c24624z9.getClass();
        c24085el.f164749w = new C24598y9(c24454sl.f165716a);
    }
}
