package com.p346my.target;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.a5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC17699a5 {
    /* JADX INFO: renamed from: a */
    public static String m116426a(JSONObject jSONObject, String str) {
        if (jSONObject.isNull(str)) {
            return null;
        }
        return jSONObject.optString(str);
    }
}
