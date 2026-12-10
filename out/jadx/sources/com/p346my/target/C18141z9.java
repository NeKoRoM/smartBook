package com.p346my.target;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.z9 */
/* JADX INFO: loaded from: classes14.dex */
public class C18141z9 {
    /* JADX INFO: renamed from: a */
    public static C18141z9 m118412a() {
        return new C18141z9();
    }

    /* JADX INFO: renamed from: a */
    public void m118413a(JSONObject jSONObject, C18125y9 c18125y9) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            m118414b(jSONObjectOptJSONObject, c18125y9);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m118414b(JSONObject jSONObject, C18125y9 c18125y9) {
        c18125y9.m118368a(jSONObject.optBoolean("hasAdditionalAds", c18125y9.m118370d()));
    }
}
