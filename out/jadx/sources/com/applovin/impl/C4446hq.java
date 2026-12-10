package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.hq */
/* JADX INFO: loaded from: classes14.dex */
public class C4446hq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private final String f54999a;

    /* JADX INFO: renamed from: b */
    private final String f55000b;

    private C4446hq(String str, String str2) {
        this.f54999a = str;
        this.f55000b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C4446hq m48600a(C4337es c4337es, C5018j c5018j) {
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        try {
            return new C4446hq((String) c4337es.m47704a().get("apiFramework"), c4337es.m47709d());
        } catch (Throwable th) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52228a("VastJavaScriptResource", "Error occurred while initializing", th);
            }
            c5018j.m51997D().m49519a("VastJavaScriptResource", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4446hq m48601a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        return new C4446hq(JsonUtils.getString(jSONObject, "api_framework", null), JsonUtils.getString(jSONObject, "javascript_resource_url", null));
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "api_framework", this.f54999a);
        JsonUtils.putString(jSONObject, "javascript_resource_url", this.f55000b);
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public String m48602b() {
        return this.f54999a;
    }

    /* JADX INFO: renamed from: c */
    public String m48603c() {
        return this.f55000b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4446hq c4446hq = (C4446hq) obj;
        String str = this.f54999a;
        if (str == null ? c4446hq.f54999a != null : !str.equals(c4446hq.f54999a)) {
            return false;
        }
        String str2 = this.f55000b;
        String str3 = c4446hq.f55000b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        String str = this.f54999a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f55000b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VastJavaScriptResource{apiFramework='" + this.f54999a + "', javascriptResourceUrl='" + this.f55000b + "'}";
    }
}
