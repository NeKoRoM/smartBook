package com.json;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.dd */
/* JADX INFO: loaded from: classes2.dex */
public class C13394dd {

    /* JADX INFO: renamed from: a */
    private static C13394dd f99858a = new C13394dd();

    /* JADX INFO: renamed from: a */
    public static C13394dd m94213a() {
        return f99858a;
    }

    /* JADX INFO: renamed from: a */
    public static HashMap<String, Object> m94214a(ConcurrentHashMap<String, Object> concurrentHashMap) throws JSONException {
        Object objM94217a;
        HashMap<String, Object> map = new HashMap<>();
        for (Map.Entry<String, Object> entry : concurrentHashMap.entrySet()) {
            if (entry.getValue() instanceof JSONObject) {
                objM94217a = m94217a((JSONObject) entry.getValue());
            } else if (entry.getValue() instanceof JSONArray) {
                objM94217a = m94216a((JSONArray) entry.getValue());
            } else if (entry.getValue() instanceof Map) {
                objM94217a = m94215a((Map<String, Object>) entry.getValue());
            } else {
                map.put(entry.getKey(), entry.getValue());
            }
            map.put(entry.getKey(), objM94217a);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m94215a(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            map2.put(str, map.get(str));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m94216a(JSONArray jSONArray) {
        JSONArray jSONArray2 = new JSONArray();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            jSONArray2.put(jSONArray.opt(i3));
        }
        return jSONArray2;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m94217a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObject2.put(next, jSONObject.opt(next));
        }
        return jSONObject2;
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m94218b(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject.opt(next);
                if (objOpt instanceof List) {
                    jSONObject.put(next, TextUtils.join(StringUtils.COMMA, (List) objOpt));
                }
            }
        }
        return jSONObject;
    }
}
