package com.iab.omid.library.unity3d.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.unity3d.adsession.OutputDeviceStatus;
import com.iab.omid.library.unity3d.internal.C12870e;
import com.iab.omid.library.unity3d.walking.C12892a;
import com.json.C14170v8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.c */
/* JADX INFO: loaded from: classes11.dex */
public class C12883c {

    /* JADX INFO: renamed from: a */
    private static WindowManager f95242a;

    /* JADX INFO: renamed from: b */
    private static String[] f95243b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c */
    static float f95244c = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f95245a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f95245a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.c$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        final float f95246a;

        /* JADX INFO: renamed from: b */
        final float f95247b;

        b(float f3, float f4) {
            this.f95246a = f3;
            this.f95247b = f4;
        }
    }

    /* JADX INFO: renamed from: a */
    static float m90510a(int i3) {
        return i3 / f95244c;
    }

    /* JADX INFO: renamed from: a */
    private static b m90511a(JSONObject jSONObject) {
        float fM90510a;
        float fM90510a2;
        if (f95242a != null) {
            Point point = new Point(0, 0);
            f95242a.getDefaultDisplay().getRealSize(point);
            fM90510a = m90510a(point.x);
            fM90510a2 = m90510a(point.y);
        } else {
            fM90510a = 0.0f;
            fM90510a2 = 0.0f;
        }
        return new b(fM90510a, fM90510a2);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m90512a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m90510a(i3));
            jSONObject.put("y", m90510a(i4));
            jSONObject.put("width", m90510a(i5));
            jSONObject.put("height", m90510a(i6));
        } catch (JSONException e3) {
            C12884d.m90532a("Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m90513a(Context context) {
        if (context != null) {
            f95244c = context.getResources().getDisplayMetrics().density;
            f95242a = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90514a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m90520a(outputDeviceStatus));
        } catch (JSONException e3) {
            C12884d.m90532a("Error with setting output device status", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90515a(JSONObject jSONObject, C12892a.a aVar) {
        C12870e c12870eM90590a = aVar.m90590a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m90592b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c12870eM90590a.m90443d());
            jSONObject.put("friendlyObstructionPurpose", c12870eM90590a.m90441b());
            jSONObject.put("friendlyObstructionReason", c12870eM90590a.m90440a());
        } catch (JSONException e3) {
            C12884d.m90532a("Error with setting friendly obstruction", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90516a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e3) {
            C12884d.m90532a("Error with setting has window focus", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90517a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e3) {
            C12884d.m90532a("Error with setting ad session id", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90518a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e3) {
            C12884d.m90532a("JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90519a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m90520a(OutputDeviceStatus outputDeviceStatus) {
        return a.f95245a[outputDeviceStatus.ordinal()] == 1;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m90521a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m90522b(JSONObject jSONObject) {
        b bVarM90511a = m90511a(jSONObject);
        try {
            jSONObject.put("width", bVarM90511a.f95246a);
            jSONObject.put("height", bVarM90511a.f95247b);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m90523b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e3) {
            C12884d.m90532a("Error with setting not visible reason", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m90524b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m90521a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!m90530h(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m90525c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m90521a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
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
    private static boolean m90526d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m90527e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* JADX INFO: renamed from: f */
    private static boolean m90528f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f95243b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m90529g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m90530h(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m90528f(jSONObject, jSONObject2) && m90529g(jSONObject, jSONObject2) && m90527e(jSONObject, jSONObject2) && m90526d(jSONObject, jSONObject2) && m90525c(jSONObject, jSONObject2) && m90524b(jSONObject, jSONObject2);
    }
}
