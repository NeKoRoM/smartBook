package com.apm.insight.runtime;

import androidx.annotation.Nullable;
import com.apm.insight.p034l.C3976k;
import com.apm.insight.p034l.C3981p;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.runtime.e */
/* JADX INFO: loaded from: classes5.dex */
public class C4015e {

    /* JADX INFO: renamed from: a */
    private static HashMap<String, C4015e> f52377a = new HashMap<>();

    /* JADX INFO: renamed from: b */
    private JSONObject f52378b = null;

    /* JADX INFO: renamed from: c */
    private JSONObject f52379c = null;

    /* JADX INFO: renamed from: d */
    private boolean f52380d = false;

    /* JADX INFO: renamed from: e */
    private String f52381e;

    public C4015e(JSONObject jSONObject, String str) {
        this.f52381e = str;
        m45324a(jSONObject);
        f52377a.put(this.f52381e, this);
        C3981p.m45041a((Object) ("after update aid " + str));
    }

    /* JADX INFO: renamed from: a */
    public static void m45323a(String str, JSONObject jSONObject) {
        C4015e c4015e = f52377a.get(str);
        if (c4015e != null) {
            c4015e.m45324a(jSONObject);
        } else {
            new C4015e(jSONObject, str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m45324a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        this.f52378b = jSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("error_module")) == null) {
            return;
        }
        this.f52380d = jSONObjectOptJSONObject.optInt("switcher") == 1 && jSONObjectOptJSONObject.optInt("err_sampling_rate") == 1;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m45325b(String str) {
        return f52377a.get(str) != null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static JSONObject m45326c(String str) {
        C4015e c4015e = f52377a.get(str);
        if (c4015e != null) {
            return c4015e.m45332a();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static C4015e m45327d(String str) {
        return f52377a.get(str);
    }

    /* JADX INFO: renamed from: e */
    public static long m45328e(String str) {
        C4015e c4015e = f52377a.get(str);
        if (c4015e == null) {
            return 3600000L;
        }
        try {
            return Long.decode(C3976k.m44978b(c4015e.m45332a(), "over_all", "get_settings_interval")).longValue() * 1000;
        } catch (Throwable unused) {
            return 3600000L;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m45329f(String str) {
        C4015e c4015e = f52377a.get(str);
        return c4015e != null && c4015e.m45334b();
    }

    /* JADX INFO: renamed from: g */
    public static boolean m45330g(String str) {
        C4015e c4015e = f52377a.get(str);
        return c4015e != null && c4015e.m45335c();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m45331h(String str) {
        C4015e c4015e = f52377a.get(str);
        return c4015e != null && c4015e.m45336d();
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public JSONObject m45332a() {
        return this.f52378b;
    }

    /* JADX INFO: renamed from: a */
    public boolean m45333a(String str) {
        if (this.f52378b == null) {
            return false;
        }
        return this.f52380d;
    }

    /* JADX INFO: renamed from: b */
    public boolean m45334b() {
        JSONObject jSONObject = this.f52378b;
        return jSONObject != null && 1 == C3976k.m44970a(jSONObject, 0, "crash_module", "switcher");
    }

    /* JADX INFO: renamed from: c */
    public boolean m45335c() {
        JSONObject jSONObject = this.f52378b;
        return jSONObject != null && 1 == C3976k.m44970a(jSONObject, 0, "crash_module", "switcher");
    }

    /* JADX INFO: renamed from: d */
    public boolean m45336d() {
        JSONObject jSONObject = this.f52378b;
        return jSONObject != null && 1 == C3976k.m44970a(jSONObject, 0, "crash_module", "switcher");
    }
}
