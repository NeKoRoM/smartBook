package com.json;

import com.json.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.nj */
/* JADX INFO: loaded from: classes3.dex */
public class C13840nj {

    /* JADX INFO: renamed from: a */
    private String f102320a;

    /* JADX INFO: renamed from: b */
    private JSONObject f102321b;

    /* JADX INFO: renamed from: c */
    private String f102322c;

    /* JADX INFO: renamed from: d */
    private String f102323d;

    public C13840nj(JSONObject jSONObject) {
        this.f102320a = jSONObject.optString(C14170v8.f.f104064b);
        this.f102321b = jSONObject.optJSONObject(C14170v8.f.f104065c);
        this.f102322c = jSONObject.optString("success");
        this.f102323d = jSONObject.optString(C14170v8.f.f104067e);
    }

    /* JADX INFO: renamed from: a */
    public String m97114a() {
        return this.f102323d;
    }

    /* JADX INFO: renamed from: b */
    public String m97115b() {
        return this.f102320a;
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m97116c() {
        return this.f102321b;
    }

    /* JADX INFO: renamed from: d */
    public String m97117d() {
        return this.f102322c;
    }

    /* JADX INFO: renamed from: e */
    public JSONObject m97118e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(C14170v8.f.f104064b, this.f102320a);
            jSONObject.put(C14170v8.f.f104065c, this.f102321b);
            jSONObject.put("success", this.f102322c);
            jSONObject.put(C14170v8.f.f104067e, this.f102323d);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }
}
