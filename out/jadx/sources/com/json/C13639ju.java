package com.json;

import com.json.mediationsdk.logger.IronLog;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ju */
/* JADX INFO: loaded from: classes13.dex */
public class C13639ju {

    /* JADX INFO: renamed from: a */
    public static final String f100872a = "errMsg";

    /* JADX INFO: renamed from: a */
    public static JSONObject m95575a(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errMsg", str);
            jSONObject.put("adViewId", str2);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }
}
