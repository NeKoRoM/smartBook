package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import com.bytedance.sdk.component.adexpress.AlY;
import com.bytedance.sdk.component.adexpress.C5980Sg;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class NjR {
    /* JADX INFO: renamed from: Sg */
    public static String m57330Sg(String str, String str2) {
        if (!AlY.m56889Sg()) {
            return YFl.YFl(str);
        }
        if (str.indexOf(46) < 0) {
            str = str + ".png";
        }
        return str2 + "static/images/" + str;
    }

    public static String YFl(String str) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectZLB = C5980Sg.ZLB(str);
        if (jSONObjectZLB == null || (jSONObjectOptJSONObject = jSONObjectZLB.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString("data");
    }

    public static String YFl(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectZLB = C5980Sg.ZLB(str);
        if (jSONObjectZLB == null || (jSONObjectOptJSONObject = jSONObjectZLB.optJSONObject("values")) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(str2);
    }

    public static JSONObject YFl(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObjectZLB = C5980Sg.ZLB(str);
        if (jSONObjectZLB == null) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        return YFl(jSONObject2, jSONObjectZLB.optJSONObject("themeValues"), jSONObject);
    }

    public static JSONObject YFl(JSONArray jSONArray) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONArray == null || jSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optJSONObject("values");
    }

    public static JSONObject YFl(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        for (JSONObject jSONObject2 : jSONObjectArr) {
            if (jSONObject2 != null) {
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        jSONObject.put(next, jSONObject2.opt(next));
                    } catch (JSONException unused) {
                    }
                }
            }
        }
        return jSONObject;
    }

    public static void YFl(String str, JSONObject jSONObject) {
        JSONObject jSONObjectZLB = C5980Sg.ZLB(str);
        if (jSONObjectZLB == null) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectZLB.optJSONObject("values");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        YFl(jSONObjectOptJSONObject, jSONObject);
    }

    private static void YFl(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (jSONObject == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!jSONObject2.has(next)) {
                try {
                    jSONObject2.put(next, jSONObject.opt(next));
                } catch (JSONException unused) {
                }
            }
        }
    }
}
