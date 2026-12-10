package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class UZM {
    private String AlY;

    /* JADX INFO: renamed from: Sg */
    private String f66623Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private String f66624tN;

    /* JADX INFO: renamed from: wN */
    private JSONObject f66625wN;

    public static UZM YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        UZM uzm = new UZM();
        uzm.YFl = jSONObject.optString("id");
        uzm.AlY = jSONObject.optString("data");
        uzm.f66624tN = jSONObject.optString("url");
        uzm.f66623Sg = jSONObject.optString("md5");
        uzm.f66625wN = jSONObject.optJSONObject("custom_components");
        return uzm;
    }

    public String AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public String m59228Sg() {
        return this.f66623Sg;
    }

    public String YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public String m59229tN() {
        return this.f66624tN;
    }

    /* JADX INFO: renamed from: vc */
    public JSONObject m59230vc() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.YFl);
            jSONObject.put("md5", this.f66623Sg);
            jSONObject.put("url", this.f66624tN);
            jSONObject.put("data", this.AlY);
            jSONObject.put("custom_components", this.f66625wN);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: wN */
    public JSONObject m59231wN() {
        return this.f66625wN;
    }
}
