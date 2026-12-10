package com.iab.omid.library.ironsrc.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.ironsrc.adsession.OutputDeviceStatus;
import com.iab.omid.library.ironsrc.internal.C12773e;
import com.iab.omid.library.ironsrc.walking.C12795a;
import com.json.C14170v8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.utils.c */
/* JADX INFO: loaded from: classes9.dex */
public class C12786c {

    /* JADX INFO: renamed from: a */
    private static WindowManager f94979a;

    /* JADX INFO: renamed from: b */
    private static String[] f94980b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c */
    static float f94981c = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.utils.c$a */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f94982a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f94982a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.ironsrc.utils.c$b */
    /* JADX INFO: loaded from: classes13.dex */
    private static class b {

        /* JADX INFO: renamed from: a */
        final float f94983a;

        /* JADX INFO: renamed from: b */
        final float f94984b;

        b(float f3, float f4) {
            this.f94983a = f3;
            this.f94984b = f4;
        }
    }

    /* JADX INFO: renamed from: a */
    static float m90023a(int i3) {
        return i3 / f94981c;
    }

    /* JADX INFO: renamed from: a */
    private static b m90024a(JSONObject jSONObject) {
        float fM90023a;
        float fM90023a2;
        if (f94979a != null) {
            Point point = new Point(0, 0);
            f94979a.getDefaultDisplay().getRealSize(point);
            fM90023a = m90023a(point.x);
            fM90023a2 = m90023a(point.y);
        } else {
            fM90023a = 0.0f;
            fM90023a2 = 0.0f;
        }
        return new b(fM90023a, fM90023a2);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m90025a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m90023a(i3));
            jSONObject.put("y", m90023a(i4));
            jSONObject.put("width", m90023a(i5));
            jSONObject.put("height", m90023a(i6));
        } catch (JSONException e3) {
            C12787d.m90045a("Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m90026a(Context context) {
        if (context != null) {
            f94981c = context.getResources().getDisplayMetrics().density;
            f94979a = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90027a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m90033a(outputDeviceStatus));
        } catch (JSONException e3) {
            C12787d.m90045a("Error with setting output device status", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90028a(JSONObject jSONObject, C12795a.a aVar) {
        C12773e c12773eM90103a = aVar.m90103a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m90105b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c12773eM90103a.m89955d());
            jSONObject.put("friendlyObstructionPurpose", c12773eM90103a.m89953b());
            jSONObject.put("friendlyObstructionReason", c12773eM90103a.m89952a());
        } catch (JSONException e3) {
            C12787d.m90045a("Error with setting friendly obstruction", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90029a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e3) {
            C12787d.m90045a("Error with setting has window focus", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90030a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e3) {
            C12787d.m90045a("Error with setting ad session id", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90031a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e3) {
            C12787d.m90045a("JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m90032a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m90033a(OutputDeviceStatus outputDeviceStatus) {
        return a.f94982a[outputDeviceStatus.ordinal()] == 1;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m90034a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m90035b(JSONObject jSONObject) {
        b bVarM90024a = m90024a(jSONObject);
        try {
            jSONObject.put("width", bVarM90024a.f94983a);
            jSONObject.put("height", bVarM90024a.f94984b);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m90036b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e3) {
            C12787d.m90045a("Error with setting not visible reason", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m90037b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m90034a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!m90043h(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m90038c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m90034a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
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
    private static boolean m90039d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m90040e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* JADX INFO: renamed from: f */
    private static boolean m90041f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f94980b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m90042g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m90043h(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m90041f(jSONObject, jSONObject2) && m90042g(jSONObject, jSONObject2) && m90040e(jSONObject, jSONObject2) && m90039d(jSONObject, jSONObject2) && m90038c(jSONObject, jSONObject2) && m90037b(jSONObject, jSONObject2);
    }
}
