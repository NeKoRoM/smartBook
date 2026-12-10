package com.bytedance.sdk.component.adexpress.dynamic.AlY;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AlY {
    public String AlY;

    /* JADX INFO: renamed from: Sg */
    public String f64170Sg;
    public List<YFl> YFl;

    /* JADX INFO: renamed from: tN */
    public String f64171tN;

    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        public JSONObject f64172Sg;
        public int YFl;
    }

    public static AlY YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        AlY alY = new AlY();
        String strOptString = jSONObject.optString("custom_components");
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(strOptString);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null) {
                    YFl yFl = new YFl();
                    yFl.YFl = jSONObjectOptJSONObject.optInt("id");
                    yFl.f64172Sg = new JSONObject(jSONObjectOptJSONObject.optString("componentLayout"));
                    arrayList.add(yFl);
                }
            }
        } catch (JSONException unused) {
        }
        alY.YFl = arrayList;
        alY.f64170Sg = jSONObject.optString("diff_data");
        alY.f64171tN = jSONObject.optString("style_diff");
        alY.AlY = jSONObject.optString("tag_diff");
        return alY;
    }
}
