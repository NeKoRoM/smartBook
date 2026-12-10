package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.jq */
/* JADX INFO: loaded from: classes4.dex */
public class C4519jq implements InterfaceC4437hh {

    /* JADX INFO: renamed from: a */
    private String f55587a;

    /* JADX INFO: renamed from: b */
    private String f55588b;

    private C4519jq() {
    }

    /* JADX INFO: renamed from: a */
    public static C4519jq m49141a(C4337es c4337es, C4519jq c4519jq, C5018j c5018j) {
        if (c4337es == null) {
            throw new IllegalArgumentException("No node specified.");
        }
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified.");
        }
        if (c4519jq == null) {
            try {
                c4519jq = new C4519jq();
            } catch (Throwable th) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("VastSystemInfo", "Error occurred while initializing", th);
                }
                c5018j.m51997D().m49519a("VastSystemInfo", th);
                return null;
            }
        }
        if (!StringUtils.isValidString(c4519jq.f55587a)) {
            String strM47709d = c4337es.m47709d();
            if (StringUtils.isValidString(strM47709d)) {
                c4519jq.f55587a = strM47709d;
            }
        }
        if (!StringUtils.isValidString(c4519jq.f55588b)) {
            String str = (String) c4337es.m47704a().get("version");
            if (StringUtils.isValidString(str)) {
                c4519jq.f55588b = str;
            }
        }
        return c4519jq;
    }

    /* JADX INFO: renamed from: a */
    public static C4519jq m49142a(JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject == null) {
            return null;
        }
        C4519jq c4519jq = new C4519jq();
        c4519jq.f55587a = JsonUtils.getString(jSONObject, "name", null);
        c4519jq.f55588b = JsonUtils.getString(jSONObject, "version", null);
        return c4519jq;
    }

    @Override // com.applovin.impl.InterfaceC4437hh
    /* JADX INFO: renamed from: a */
    public JSONObject mo46259a() {
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putString(jSONObject, "name", this.f55587a);
        JsonUtils.putString(jSONObject, "version", this.f55588b);
        return jSONObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4519jq)) {
            return false;
        }
        C4519jq c4519jq = (C4519jq) obj;
        String str = this.f55587a;
        if (str == null ? c4519jq.f55587a != null : !str.equals(c4519jq.f55587a)) {
            return false;
        }
        String str2 = this.f55588b;
        String str3 = c4519jq.f55588b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        String str = this.f55587a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f55588b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "VastSystemInfo{name='" + this.f55587a + "', version='" + this.f55588b + "'}";
    }
}
