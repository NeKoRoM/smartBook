package com.apm.insight.p034l;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.l.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C3976k {
    /* JADX INFO: renamed from: a */
    public static int m44970a(@Nullable JSONObject jSONObject, int i3, String... strArr) {
        JSONObject jSONObjectM44980c = m44980c(jSONObject, strArr);
        if (jSONObjectM44980c == null) {
            return i3;
        }
        int iOptInt = jSONObjectM44980c.optInt(strArr[strArr.length - 1], i3);
        C3981p.m45043a("JSONUtil", "normal get jsonInt: " + strArr[strArr.length - 1] + " : " + iOptInt);
        return iOptInt;
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m44971a(int i3, int i4, JSONArray jSONArray) {
        int i5 = i4 + i3;
        if (jSONArray.length() <= i5) {
            return jSONArray;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i6 = 0; i6 < i3; i6++) {
            jSONArray2.put(jSONArray.opt(i6));
        }
        while (i3 < i5) {
            jSONArray2.put(jSONArray.opt(jSONArray.length() - (i5 - i3)));
            i3++;
        }
        return jSONArray2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static JSONArray m44972a(@Nullable JSONObject jSONObject, String... strArr) {
        JSONObject jSONObjectM44980c = m44980c(jSONObject, strArr);
        if (jSONObjectM44980c == null) {
            return null;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectM44980c.optJSONArray(strArr[strArr.length - 1]);
        C3981p.m45043a("ApmConfig", "normal get configArray: " + strArr[strArr.length - 1] + " : " + jSONArrayOptJSONArray);
        return jSONArrayOptJSONArray;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static JSONArray m44973a(@Nullable String[] strArr) {
        if (strArr == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (String str : strArr) {
            jSONArray.put(str);
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public static void m44974a(JSONObject jSONObject, JSONObject jSONObject2) {
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (!jSONObject.has(next)) {
                    jSONObject.put(next, jSONObject2.opt(next));
                }
            } catch (Throwable unused) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44975a(JSONArray jSONArray) {
        return jSONArray == null || jSONArray.length() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44976a(JSONObject jSONObject) {
        return jSONObject == null || jSONObject.length() == 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m44977a(JSONObject jSONObject, String str) {
        return m44976a(jSONObject) || m44975a(jSONObject.optJSONArray(str));
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public static String m44978b(@Nullable JSONObject jSONObject, String... strArr) {
        JSONObject jSONObjectM44980c = m44980c(jSONObject, strArr);
        if (jSONObjectM44980c == null) {
            return null;
        }
        String strOptString = jSONObjectM44980c.optString(strArr[strArr.length - 1]);
        C3981p.m45043a("ApmConfig", "normal get configArray: " + strArr[strArr.length - 1] + " : " + strOptString);
        return strOptString;
    }

    /* JADX INFO: renamed from: b */
    public static HashMap<String, Object> m44979b(JSONObject jSONObject) {
        HashMap<String, Object> map = new HashMap<>();
        if (jSONObject == null) {
            return map;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.opt(next));
        }
        return map;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static JSONObject m44980c(@Nullable JSONObject jSONObject, String... strArr) {
        if (jSONObject == null) {
            C3981p.m45044a("JSONUtil", "err get JsonFromParent: null json", new RuntimeException());
            return null;
        }
        for (int i3 = 0; i3 < strArr.length - 1; i3++) {
            jSONObject = jSONObject.optJSONObject(strArr[i3]);
            if (jSONObject == null) {
                C3981p.m45043a("JSONUtil", "err get json: not found node:" + strArr[i3]);
                return null;
            }
        }
        return jSONObject;
    }
}
