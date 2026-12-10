package com.iab.omid.library.corpmailru.p206d;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.WindowManager;
import com.iab.omid.library.corpmailru.p204b.C12728c;
import com.iab.omid.library.corpmailru.walking.C12751a;
import com.json.C14170v8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.d.b */
/* JADX INFO: loaded from: classes8.dex */
public class C12738b {

    /* JADX INFO: renamed from: b */
    private static WindowManager f94845b;

    /* JADX INFO: renamed from: c */
    private static String[] f94846c = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: a */
    static float f94844a = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: com.iab.omid.library.corpmailru.d.b$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static class a {

        /* JADX INFO: renamed from: a */
        final float f94847a;

        /* JADX INFO: renamed from: b */
        final float f94848b;

        public a(float f3, float f4) {
            this.f94847a = f3;
            this.f94848b = f4;
        }
    }

    /* JADX INFO: renamed from: a */
    public static float m89774a(int i3) {
        return i3 / f94844a;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m89775a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m89774a(i3));
            jSONObject.put("y", m89774a(i4));
            jSONObject.put("width", m89774a(i5));
            jSONObject.put("height", m89774a(i6));
        } catch (JSONException e3) {
            C12739c.m89791a("Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m89776a(Context context) {
        if (context != null) {
            f94844a = context.getResources().getDisplayMetrics().density;
            f94845b = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89777a(JSONObject jSONObject) {
        a aVarM89783b = m89783b(jSONObject);
        try {
            jSONObject.put("width", aVarM89783b.f94847a);
            jSONObject.put("height", aVarM89783b.f94848b);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89778a(JSONObject jSONObject, C12751a.a aVar) {
        C12728c c12728cM89868a = aVar.m89868a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m89870b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c12728cM89868a.m89727b());
            jSONObject.put("friendlyObstructionPurpose", c12728cM89868a.m89728c());
            jSONObject.put("friendlyObstructionReason", c12728cM89868a.m89729d());
        } catch (JSONException e3) {
            C12739c.m89791a("Error with setting friendly obstruction", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89779a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e3) {
            C12739c.m89791a("Error with setting ad session id", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89780a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e3) {
            C12739c.m89791a("JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89781a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m89782a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private static a m89783b(JSONObject jSONObject) {
        float fM89774a;
        float fM89774a2;
        if (f94845b != null) {
            Point point = new Point(0, 0);
            f94845b.getDefaultDisplay().getRealSize(point);
            fM89774a = m89774a(point.x);
            fM89774a2 = m89774a(point.y);
        } else {
            fM89774a = 0.0f;
            fM89774a2 = 0.0f;
        }
        return new a(fM89774a, fM89774a2);
    }

    /* JADX INFO: renamed from: b */
    public static void m89784b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e3) {
            C12739c.m89791a("Error with setting not visible reason", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m89785b(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m89786c(jSONObject, jSONObject2) && m89787d(jSONObject, jSONObject2) && m89788e(jSONObject, jSONObject2) && m89789f(jSONObject, jSONObject2);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m89786c(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f94846c) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m89787d(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m89788e(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m89782a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!jSONArrayOptJSONArray.optString(i3, "").equals(jSONArrayOptJSONArray2.optString(i3, ""))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m89789f(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m89782a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!m89785b(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                return false;
            }
        }
        return true;
    }
}
