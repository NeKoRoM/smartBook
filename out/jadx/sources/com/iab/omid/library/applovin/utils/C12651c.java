package com.iab.omid.library.applovin.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.applovin.adsession.OutputDeviceStatus;
import com.iab.omid.library.applovin.internal.C12637e;
import com.iab.omid.library.applovin.walking.C12661a;
import com.json.C14170v8;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.c */
/* JADX INFO: loaded from: classes11.dex */
public class C12651c {

    /* JADX INFO: renamed from: a */
    private static WindowManager f94615a;

    /* JADX INFO: renamed from: b */
    private static String[] f94616b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c */
    static float f94617c = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.c$a */
    /* JADX INFO: loaded from: classes6.dex */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f94618a;

        static {
            int[] iArr = new int[OutputDeviceStatus.values().length];
            f94618a = iArr;
            try {
                iArr[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.c$b */
    private static class b {

        /* JADX INFO: renamed from: a */
        final float f94619a;

        /* JADX INFO: renamed from: b */
        final float f94620b;

        b(float f3, float f4) {
            this.f94619a = f3;
            this.f94620b = f4;
        }
    }

    /* JADX INFO: renamed from: a */
    static float m89341a(int i3) {
        return i3 / f94617c;
    }

    /* JADX INFO: renamed from: a */
    private static b m89342a(JSONObject jSONObject) {
        float fM89341a;
        float fM89341a2;
        if (f94615a != null) {
            Point point = new Point(0, 0);
            f94615a.getDefaultDisplay().getRealSize(point);
            fM89341a = m89341a(point.x);
            fM89341a2 = m89341a(point.y);
        } else {
            fM89341a = 0.0f;
            fM89341a2 = 0.0f;
        }
        return new b(fM89341a, fM89341a2);
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m89343a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", m89341a(i3));
            jSONObject.put("y", m89341a(i4));
            jSONObject.put("width", m89341a(i5));
            jSONObject.put("height", m89341a(i6));
        } catch (JSONException e3) {
            C12652d.m89363a("Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m89344a(Context context) {
        if (context != null) {
            f94617c = context.getResources().getDisplayMetrics().density;
            f94615a = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89345a(JSONObject jSONObject, OutputDeviceStatus outputDeviceStatus) {
        try {
            jSONObject.put("noOutputDevice", m89351a(outputDeviceStatus));
        } catch (JSONException e3) {
            C12652d.m89363a("Error with setting output device status", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89346a(JSONObject jSONObject, C12661a.a aVar) {
        C12637e c12637eM89424a = aVar.m89424a();
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = aVar.m89426b().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        try {
            jSONObject.put("isFriendlyObstructionFor", jSONArray);
            jSONObject.put("friendlyObstructionClass", c12637eM89424a.m89267d());
            jSONObject.put("friendlyObstructionPurpose", c12637eM89424a.m89265b());
            jSONObject.put("friendlyObstructionReason", c12637eM89424a.m89264a());
        } catch (JSONException e3) {
            C12652d.m89363a("Error with setting friendly obstruction", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89347a(JSONObject jSONObject, Boolean bool) {
        try {
            jSONObject.put("hasWindowFocus", bool);
        } catch (JSONException e3) {
            C12652d.m89363a("Error with setting has window focus", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89348a(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("adSessionId", str);
        } catch (JSONException e3) {
            C12652d.m89363a("Error with setting ad session id", e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89349a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (NullPointerException | JSONException e3) {
            C12652d.m89363a("JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m89350a(JSONObject jSONObject, JSONObject jSONObject2) {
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
    private static boolean m89351a(OutputDeviceStatus outputDeviceStatus) {
        return a.f94618a[outputDeviceStatus.ordinal()] == 1;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m89352a(JSONArray jSONArray, JSONArray jSONArray2) {
        if (jSONArray == null && jSONArray2 == null) {
            return true;
        }
        return (jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length()) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static void m89353b(JSONObject jSONObject) {
        b bVarM89342a = m89342a(jSONObject);
        try {
            jSONObject.put("width", bVarM89342a.f94619a);
            jSONObject.put("height", bVarM89342a.f94620b);
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m89354b(JSONObject jSONObject, String str) {
        try {
            jSONObject.put("notVisibleReason", str);
        } catch (JSONException e3) {
            C12652d.m89363a("Error with setting not visible reason", e3);
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m89355b(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m89352a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
            return false;
        }
        for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
            if (!m89361h(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m89356c(JSONObject jSONObject, JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("isFriendlyObstructionFor");
        JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
        if (jSONArrayOptJSONArray == null && jSONArrayOptJSONArray2 == null) {
            return true;
        }
        if (!m89352a(jSONArrayOptJSONArray, jSONArrayOptJSONArray2)) {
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
    private static boolean m89357d(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus")));
    }

    /* JADX INFO: renamed from: e */
    private static boolean m89358e(JSONObject jSONObject, JSONObject jSONObject2) {
        return Boolean.valueOf(jSONObject.optBoolean("noOutputDevice")).equals(Boolean.valueOf(jSONObject2.optBoolean("noOutputDevice")));
    }

    /* JADX INFO: renamed from: f */
    private static boolean m89359f(JSONObject jSONObject, JSONObject jSONObject2) {
        for (String str : f94616b) {
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m89360g(JSONObject jSONObject, JSONObject jSONObject2) {
        return jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", ""));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m89361h(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        return jSONObject != null && jSONObject2 != null && m89359f(jSONObject, jSONObject2) && m89360g(jSONObject, jSONObject2) && m89358e(jSONObject, jSONObject2) && m89357d(jSONObject, jSONObject2) && m89356c(jSONObject, jSONObject2) && m89355b(jSONObject, jSONObject2);
    }
}
