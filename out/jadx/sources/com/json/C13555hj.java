package com.json;

import com.json.mediationsdk.logger.IronLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.hj */
/* JADX INFO: loaded from: classes6.dex */
public class C13555hj {
    /* JADX INFO: renamed from: a */
    private static Object m95195a(Object obj) {
        if (obj instanceof JSONObject) {
            return m95197a((JSONObject) obj);
        }
        return obj instanceof JSONArray ? m95196a((JSONArray) obj) : obj;
    }

    /* JADX INFO: renamed from: a */
    public static List<Object> m95196a(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            try {
                arrayList.add(m95195a(jSONArray.get(i3)));
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(String.format("Could not put value into list: %s", e3.getMessage()));
            }
        }
        return arrayList;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public static Map<String, Object> m95197a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            try {
                map.put(next, m95195a(jSONObject.get(next)));
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(String.format("Could not put value in map: %s, %s", next, e3.getMessage()));
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m95198a(Map<String, Object> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), m95201b(entry.getValue()));
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(String.format("Could not map entry to object: %s, %s", entry.getKey(), entry.getValue()));
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m95199a(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectArr != null) {
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        try {
                            jSONObject.put(next, jSONObject2.get(next));
                        } catch (JSONException e3) {
                            C13582i9.m95343d().m95345a(e3);
                            IronLog.INTERNAL.error(e3.toString());
                        }
                    }
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m95200a(String str) {
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m95201b(Object obj) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        try {
            if (obj instanceof Collection) {
                return new JSONArray((Collection) obj);
            }
            if (obj.getClass().isArray()) {
                return new JSONArray((Collection) Arrays.asList(obj));
            }
            if (obj instanceof Map) {
                return new JSONObject((Map) obj);
            }
            if (!(obj instanceof Boolean) && !(obj instanceof Byte) && !(obj instanceof Character) && !(obj instanceof Double) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Long) && !(obj instanceof Short) && !(obj instanceof String)) {
                return ((obj instanceof Enum) || obj.getClass().getPackage().getName().startsWith("java.")) ? obj.toString() : obj;
            }
            return obj;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m95202b(JSONArray jSONArray) throws JSONException {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            arrayList.add(jSONArray.getString(i3));
        }
        return arrayList;
    }
}
