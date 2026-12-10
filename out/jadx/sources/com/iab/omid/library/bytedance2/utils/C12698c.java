package com.iab.omid.library.bytedance2.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.bytedance2.adsession.OutputDeviceStatus;
import com.iab.omid.library.bytedance2.internal.C12685e;
import com.iab.omid.library.bytedance2.walking.C12707a;
import com.json.C14170v8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.c */
/* JADX INFO: loaded from: classes9.dex */
public class C12698c {

    /* JADX INFO: renamed from: a */
    private static WindowManager f94741a;

    /* JADX INFO: renamed from: b */
    private static String[] f94742b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c */
    static float f94743c = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f94744a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f94744a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.c$b */
    /* JADX INFO: loaded from: classes2.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        final float f94745a;

        /* JADX INFO: renamed from: b */
        final float f94746b;

        b(float f3, float f4) {
            this.f94745a = f3;
            this.f94746b = f4;
        }
    }

    /* JADX INFO: renamed from: a */
    static float m89579a(int i3) {
        return i3 / f94743c;
    }

    /* JADX INFO: renamed from: a */
    private static b m89580a(JSONObject jSONObject) {
        float fM89579a;
        float fM89579a2;
        if (f94741a != null) {
            Point point = new Point(0, 0);
            f94741a.getDefaultDisplay().getRealSize(point);
            fM89579a = m89579a(point.x);
            fM89579a2 = m89579a(point.y);
        } else {
            fM89579a = 0.0f;
            fM89579a2 = 0.0f;
        }
        return new b(fM89579a, fM89579a2);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m89581a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m89579a(i3));
            jSONObject.put("y", m89579a(i4));
            jSONObject.put("width", m89579a(i5));
            jSONObject.put("height", m89579a(i6));
        } catch (JSONException e3) {
            C12699d.m89601a("Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m89582a(Context context) {
        if (context != null) {
            f94743c = context.getResources().getDisplayMetrics().density;
            f94741a = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89583a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m89589a(outputDeviceStatus));
        } catch (JSONException e3) {
            C12699d.m89601a("Error with setting output device status", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89584a(JSONObject jSONObject, C12707a.a aVar) {
        C12685e c12685eM89659a = aVar.m89659a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m89661b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c12685eM89659a.m89511d());
            jSONObject.put("friendlyObstructionPurpose", c12685eM89659a.m89509b());
            jSONObject.put("friendlyObstructionReason", c12685eM89659a.m89508a());
        } catch (JSONException e3) {
            C12699d.m89601a("Error with setting friendly obstruction", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89585a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e3) {
            C12699d.m89601a("Error with setting has window focus", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89586a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e3) {
            C12699d.m89601a("Error with setting ad session id", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89587a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e3) {
            C12699d.m89601a("JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89588a(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
                jSONObject.put("childViews", jSONArrayOptJSONArray);
            }
            jSONArrayOptJSONArray.put(jSONObject2);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m89589a(OutputDeviceStatus outputDeviceStatus) {
        return a.f94744a[outputDeviceStatus.ordinal()] == 1;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m89590a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m89591b(JSONObject jSONObject) {
        b bVarM89580a = m89580a(jSONObject);
        try {
            jSONObject.put("width", bVarM89580a.f94745a);
            jSONObject.put("height", bVarM89580a.f94746b);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m89592b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e3) {
            C12699d.m89601a("Error with setting not visible reason", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m89593b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m89590a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!m89599h(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m89594c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m89590a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!jSONArrayOptJSONArray.optString(i3, "").equals(jSONArrayOptJSONArray2.optString(i3, ""))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m89595d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m89596e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* JADX INFO: renamed from: f */
    private static boolean m89597f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f94742b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m89598g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m89599h(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m89597f(jSONObject, jSONObject2) && m89598g(jSONObject, jSONObject2) && m89596e(jSONObject, jSONObject2) && m89595d(jSONObject, jSONObject2) && m89594c(jSONObject, jSONObject2) && m89593b(jSONObject, jSONObject2);
    }
}
