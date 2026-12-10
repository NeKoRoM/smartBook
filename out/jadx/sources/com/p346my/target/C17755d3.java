package com.p346my.target;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.d3 */
/* JADX INFO: loaded from: classes5.dex */
public class C17755d3 {
    /* JADX INFO: renamed from: a */
    public static C17755d3 m116652a() {
        return new C17755d3();
    }

    /* JADX INFO: renamed from: a */
    public void m116653a(JSONObject jSONObject, C17736c3 c17736c3) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            for (C17808g5 c17808g5 : c17736c3.m116567c()) {
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(c17808g5.m116847h());
                if (jSONObjectOptJSONObject2 != null) {
                    m116654a(jSONObjectOptJSONObject2, c17808g5);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m116654a(JSONObject jSONObject, C17808g5 c17808g5) {
        c17808g5.m116836a(jSONObject.optInt("connectionTimeout", c17808g5.m116844e()));
        int iOptInt = jSONObject.optInt("maxBannersShow", c17808g5.m116845f());
        if (iOptInt == 0) {
            iOptInt = -1;
        }
        c17808g5.m116841b(iOptInt);
    }
}
