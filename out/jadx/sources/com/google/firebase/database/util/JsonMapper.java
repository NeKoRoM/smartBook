package com.google.firebase.database.util;

import com.json.mediationsdk.metadata.C13781a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;
import org.json.JSONTokener;

/* JADX INFO: loaded from: classes2.dex */
public class JsonMapper {
    /* JADX INFO: renamed from: a */
    public static Map m84939a(String str) throws IOException {
        try {
            return m84946h(new JSONObject(str));
        } catch (JSONException e3) {
            throw new IOException(e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Object m84940b(String str) throws IOException {
        try {
            return m84944f(new JSONTokener(str).nextValue());
        } catch (JSONException e3) {
            throw new IOException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m84941c(Map map) {
        return m84942d(map);
    }

    /* JADX INFO: renamed from: d */
    public static String m84942d(Object obj) throws IOException {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof String) {
            return JSONObject.quote((String) obj);
        }
        if (obj instanceof Number) {
            try {
                return JSONObject.numberToString((Number) obj);
            } catch (JSONException e3) {
                throw new IOException("Could not serialize number", e3);
            }
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue() ? C13781a.f101796g : "false";
        }
        try {
            JSONStringer jSONStringer = new JSONStringer();
            m84943e(obj, jSONStringer);
            return jSONStringer.toString();
        } catch (JSONException e4) {
            throw new IOException("Failed to serialize JSON", e4);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m84943e(Object obj, JSONStringer jSONStringer) throws JSONException {
        if (obj instanceof Map) {
            jSONStringer.object();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONStringer.key((String) entry.getKey());
                m84943e(entry.getValue(), jSONStringer);
            }
            jSONStringer.endObject();
            return;
        }
        if (!(obj instanceof Collection)) {
            jSONStringer.value(obj);
            return;
        }
        jSONStringer.array();
        Iterator it = ((Collection) obj).iterator();
        while (it.hasNext()) {
            m84943e(it.next(), jSONStringer);
        }
        jSONStringer.endArray();
    }

    /* JADX INFO: renamed from: f */
    private static Object m84944f(Object obj) {
        if (obj instanceof JSONObject) {
            return m84946h((JSONObject) obj);
        }
        if (obj instanceof JSONArray) {
            return m84945g((JSONArray) obj);
        }
        if (obj.equals(JSONObject.NULL)) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    private static List m84945g(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            arrayList.add(m84944f(jSONArray.get(i3)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    private static Map m84946h(JSONObject jSONObject) {
        HashMap map = new HashMap(jSONObject.length());
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m84944f(jSONObject.get(next)));
        }
        return map;
    }
}
