package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class AlY {
    public static void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, String str, int i3, JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("type", i3);
        } catch (JSONException unused) {
        }
        C6247tN.m57909Sg(wwa, str, "convert_track", jSONObject);
    }
}
