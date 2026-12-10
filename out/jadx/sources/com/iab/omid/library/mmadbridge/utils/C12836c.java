package com.iab.omid.library.mmadbridge.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.OutputDeviceStatus;
import com.iab.omid.library.mmadbridge.internal.C12821e;
import com.iab.omid.library.mmadbridge.walking.C12846a;
import com.json.C14170v8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.c */
/* JADX INFO: loaded from: classes11.dex */
public class C12836c {

    /* JADX INFO: renamed from: a */
    private static WindowManager f95113a;

    /* JADX INFO: renamed from: b */
    private static String[] f95114b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c */
    static float f95115c = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f95116a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f95116a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.c$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        final float f95117a;

        /* JADX INFO: renamed from: b */
        final float f95118b;

        b(float f3, float f4) {
            this.f95117a = f3;
            this.f95118b = f4;
        }
    }

    /* JADX INFO: renamed from: a */
    static float m90269a(int i3) {
        return i3 / f95115c;
    }

    /* JADX INFO: renamed from: a */
    private static b m90270a(JSONObject jSONObject) {
        float fM90269a;
        float fM90269a2;
        if (f95113a != null) {
            Point point = new Point(0, 0);
            f95113a.getDefaultDisplay().getRealSize(point);
            fM90269a = m90269a(point.x);
            fM90269a2 = m90269a(point.y);
        } else {
            fM90269a = 0.0f;
            fM90269a2 = 0.0f;
        }
        return new b(fM90269a, fM90269a2);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m90271a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m90269a(i3));
            jSONObject.put("y", m90269a(i4));
            jSONObject.put("width", m90269a(i5));
            jSONObject.put("height", m90269a(i6));
        } catch (JSONException e3) {
            C12837d.m90292a("Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m90272a(Context context) {
        if (context != null) {
            f95115c = context.getResources().getDisplayMetrics().density;
            f95113a = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90273a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m90279a(outputDeviceStatus));
        } catch (JSONException e3) {
            C12837d.m90292a("Error with setting output device status", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90274a(JSONObject jSONObject, C12846a.a aVar) {
        C12821e c12821eM90356a = aVar.m90356a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m90358b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c12821eM90356a.m90187d());
            jSONObject.put("friendlyObstructionPurpose", c12821eM90356a.m90185b());
            jSONObject.put("friendlyObstructionReason", c12821eM90356a.m90184a());
        } catch (JSONException e3) {
            C12837d.m90292a("Error with setting friendly obstruction", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90275a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e3) {
            C12837d.m90292a("Error with setting has window focus", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90276a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e3) {
            C12837d.m90292a("Error with setting ad session id", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90277a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e3) {
            C12837d.m90292a("JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90278a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m90279a(OutputDeviceStatus outputDeviceStatus) {
        return a.f95116a[outputDeviceStatus.ordinal()] == 1;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m90280a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m90281b(JSONObject jSONObject) {
        b bVarM90270a = m90270a(jSONObject);
        try {
            jSONObject.put("width", bVarM90270a.f95117a);
            jSONObject.put("height", bVarM90270a.f95118b);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m90282b(JSONObject jSONObject, Boolean bool) {
        if (bool.booleanValue()) {
            try {
                jSONObject.put("isPipActive", bool);
            } catch (JSONException e3) {
                C12837d.m90292a("Error with setting is picture-in-picture active", e3);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m90283b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e3) {
            C12837d.m90292a("Error with setting not visible reason", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m90284b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m90280a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!m90290h(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m90285c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m90280a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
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
    private static boolean m90286d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m90287e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* JADX INFO: renamed from: f */
    private static boolean m90288f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f95114b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m90289g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m90290h(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m90288f(jSONObject, jSONObject2) && m90289g(jSONObject, jSONObject2) && m90287e(jSONObject, jSONObject2) && m90286d(jSONObject, jSONObject2) && m90285c(jSONObject, jSONObject2) && m90284b(jSONObject, jSONObject2);
    }
}
