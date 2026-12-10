package com.json;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.wp */
/* JADX INFO: loaded from: classes14.dex */
public class C14224wp {

    /* JADX INFO: renamed from: a */
    private JSONObject f104453a;

    public C14224wp() {
        this.f104453a = new JSONObject();
    }

    public C14224wp(String str) {
        m98787f(str);
    }

    /* JADX INFO: renamed from: a */
    private Object m98783a(Object obj) throws JSONException {
        if (obj == JSONObject.NULL) {
            return null;
        }
        if (obj instanceof JSONObject) {
            return m98786b((JSONObject) obj);
        }
        return obj instanceof JSONArray ? m98790a((JSONArray) obj) : obj;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m98784a(JSONObject jSONObject) {
        return jSONObject.names() == null;
    }

    /* JADX INFO: renamed from: b */
    public static Object m98785b(Object obj) throws JSONException {
        if (!(obj instanceof Map)) {
            if (!(obj instanceof Iterable)) {
                return obj;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            return jSONArray;
        }
        JSONObject jSONObject = new JSONObject();
        Map map = (Map) obj;
        for (Object obj2 : map.keySet()) {
            if (obj2 != null) {
                jSONObject.put(obj2.toString(), m98785b(map.get(obj2)));
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    private Map<String, Object> m98786b(JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, m98783a(jSONObject.get(next)));
        }
        return map;
    }

    /* JADX INFO: renamed from: f */
    private void m98787f(String str) {
        try {
            this.f104453a = new JSONObject(str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            this.f104453a = new JSONObject();
        }
    }

    /* JADX INFO: renamed from: a */
    public int m98788a(String str, int i3) {
        return this.f104453a.optInt(str, i3);
    }

    /* JADX INFO: renamed from: a */
    public String m98789a(String str, String str2) {
        return this.f104453a.optString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public List m98790a(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 0; i3 < jSONArray.length(); i3++) {
            arrayList.add(m98783a(jSONArray.get(i3)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m98791a() {
        return this.f104453a;
    }

    /* JADX INFO: renamed from: a */
    public void m98792a(String str, JSONObject jSONObject) {
        try {
            this.f104453a.put(str, jSONObject);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m98793a(String str) {
        return m98791a().has(str);
    }

    /* JADX INFO: renamed from: b */
    public Object m98794b(String str) {
        try {
            return m98791a().get(str);
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m98795b(String str, String str2) {
        try {
            this.f104453a.put(str, str2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m98796c(String str) {
        return this.f104453a.optBoolean(str);
    }

    /* JADX INFO: renamed from: d */
    public String m98797d(String str) {
        return this.f104453a.optString(str, null);
    }

    /* JADX INFO: renamed from: e */
    public boolean m98798e(String str) {
        return m98791a().isNull(str);
    }

    public String toString() {
        JSONObject jSONObject = this.f104453a;
        return jSONObject == null ? "" : jSONObject.toString();
    }
}
