package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Vj */
/* JADX INFO: loaded from: classes13.dex */
public final class C23856Vj {

    /* JADX INFO: renamed from: a */
    public final String f163965a;

    /* JADX INFO: renamed from: b */
    public final String f163966b;

    /* JADX INFO: renamed from: c */
    public final String f163967c;

    /* JADX INFO: renamed from: d */
    public final String f163968d;

    /* JADX INFO: renamed from: e */
    public final String f163969e;

    /* JADX INFO: renamed from: f */
    public final int f163970f;

    /* JADX INFO: renamed from: g */
    public final int f163971g;

    public C23856Vj(JSONObject jSONObject) {
        this.f163965a = jSONObject.optString("analyticsSdkVersionName", "");
        this.f163966b = jSONObject.optString("kitBuildNumber", "");
        this.f163967c = jSONObject.optString("appVer", "");
        this.f163968d = jSONObject.optString("appBuild", "");
        this.f163969e = jSONObject.optString("osVer", "");
        this.f163970f = jSONObject.optInt("osApiLev", -1);
        this.f163971g = jSONObject.optInt("attribution_id", 0);
    }

    public final String toString() {
        return "SessionRequestParams(kitVersionName='" + this.f163965a + "', kitBuildNumber='" + this.f163966b + "', appVersion='" + this.f163967c + "', appBuild='" + this.f163968d + "', osVersion='" + this.f163969e + "', apiLevel=" + this.f163970f + ", attributionId=" + this.f163971g + ')';
    }
}
