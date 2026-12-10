package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class NjR {
    public static final NjR YFl = new NjR("");

    /* JADX INFO: renamed from: Sg */
    private final HashMap<String, YFl> f66964Sg = new HashMap<>();

    public static class YFl {
        public int AlY;

        /* JADX INFO: renamed from: Sg */
        public String f66965Sg;
        public final String YFl;

        /* JADX INFO: renamed from: tN */
        public int f66966tN;

        /* JADX INFO: renamed from: wN */
        public String f66967wN;

        public YFl(JSONObject jSONObject) {
            this.YFl = jSONObject.optString("name");
            this.f66965Sg = jSONObject.optString("app_id");
            this.f66966tN = jSONObject.optInt("init_thread", 2);
            this.AlY = jSONObject.optInt("request_after_init", 2);
            this.f66967wN = jSONObject.optString("class_name");
        }
    }

    public NjR(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    YFl yFl = new YFl(jSONObjectOptJSONObject);
                    this.f66964Sg.put(yFl.YFl, yFl);
                }
            }
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("MediationInitConfigs", e3.getMessage());
        }
    }
}
