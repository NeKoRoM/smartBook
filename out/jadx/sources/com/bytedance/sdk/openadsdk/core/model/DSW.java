package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class DSW {

    /* JADX INFO: renamed from: Sg */
    private List<String> f66604Sg;
    private String YFl;

    public DSW(String str) {
        this.YFl = "";
        this.f66604Sg = new ArrayList();
        HashMap<String, Object> map = TextUtils.isEmpty(str) ? new HashMap<>() : YFl(str);
        try {
            this.YFl = (String) map.get("auto_test_param");
            JSONArray jSONArray = new JSONArray((String) map.get("auto_test_hosts"));
            this.f66604Sg = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                this.f66604Sg.add(jSONArray.optString(i3));
            }
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.YFl("AutoTestModel", e3.getMessage());
        }
    }

    private static final HashMap<String, Object> YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return new HashMap<>();
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                map.put(jSONObjectOptJSONObject.optString("name"), jSONObjectOptJSONObject.optString("value"));
            }
            return map;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: Sg */
    public List<String> m59199Sg() {
        return this.f66604Sg;
    }

    public String YFl() {
        return this.YFl;
    }
}
