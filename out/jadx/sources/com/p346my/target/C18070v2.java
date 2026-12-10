package com.p346my.target;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.v2 */
/* JADX INFO: loaded from: classes12.dex */
public class C18070v2 {
    /* JADX INFO: renamed from: a */
    public static C18070v2 m118061a() {
        return new C18070v2();
    }

    /* JADX INFO: renamed from: a */
    public final void m118062a(JSONObject jSONObject, C17857j3 c17857j3) {
        c17857j3.m117036a(jSONObject.optInt("connectionTimeout", c17857j3.m117044e()));
        int iOptInt = jSONObject.optInt("maxBannersShow", c17857j3.m117045f());
        if (iOptInt == 0) {
            iOptInt = -1;
        }
        c17857j3.m117041b(iOptInt);
    }

    /* JADX INFO: renamed from: a */
    public void m118063a(JSONObject jSONObject, C18054u2 c18054u2) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            for (C17857j3 c17857j3 : c18054u2.m117999c()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(c17857j3.m117047h());
                if (jSONObjectOptJSONObject2 != null) {
                    m118062a(jSONObjectOptJSONObject2, c17857j3);
                }
            }
        }
    }
}
