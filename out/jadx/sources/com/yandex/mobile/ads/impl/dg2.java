package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.Log;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C14170v8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class dg2 {

    /* JADX INFO: renamed from: a */
    private static WindowManager f151512a;

    /* JADX INFO: renamed from: b */
    private static String[] f151513b = {"x", "y", "width", "height"};

    /* JADX INFO: renamed from: c */
    static float f151514c = Resources.getSystem().getDisplayMetrics().density;

    /* JADX INFO: renamed from: a */
    public static JSONObject m135460a(int i3, int i4, int i5, int i6) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("x", i3 / f151514c);
            jSONObject.put("y", i4 / f151514c);
            jSONObject.put("width", i5 / f151514c);
            jSONObject.put("height", i6 / f151514c);
        } catch (JSONException e3) {
            Log.e("OMIDLIB", "Error with creating viewStateObject", e3);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static void m135461a(Context context) {
        if (context != null) {
            f151514c = context.getResources().getDisplayMetrics().density;
            f151512a = (WindowManager) context.getSystemService("window");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m135462a(JSONObject jSONObject) {
        float f3;
        float f4;
        if (f151512a != null) {
            Point point = new Point(0, 0);
            f151512a.getDefaultDisplay().getRealSize(point);
            float f5 = point.x;
            float f6 = f151514c;
            f3 = f5 / f6;
            f4 = point.y / f6;
        } else {
            f3 = 0.0f;
            f4 = 0.0f;
        }
        try {
            jSONObject.put("width", f3);
            jSONObject.put("height", f4);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m135463a(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e3) {
            Log.e("OMIDLIB", "JSONException during JSONObject.put for name [" + str + C14170v8.i.f104248e, e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m135464a(JSONObject jSONObject, JSONObject jSONObject2) {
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

    /* JADX WARN: Code duplicated, block: B:55:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1 A[LOOP:1: B:53:0x00ac->B:58:0x00c1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static boolean m135465b(@NonNull JSONObject jSONObject, @Nullable JSONObject jSONObject2) {
        JSONArray jSONArrayOptJSONArray;
        JSONArray jSONArrayOptJSONArray2;
        int i3;
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject == null || jSONObject2 == null) {
            return false;
        }
        String[] strArr = f151513b;
        for (int i4 = 0; i4 < 4; i4++) {
            String str = strArr[i4];
            if (jSONObject.optDouble(str) != jSONObject2.optDouble(str)) {
                return false;
            }
        }
        if (jSONObject.optString("adSessionId", "").equals(jSONObject2.optString("adSessionId", "")) && Boolean.valueOf(jSONObject.optBoolean("hasWindowFocus")) == Boolean.valueOf(jSONObject2.optBoolean("hasWindowFocus"))) {
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("isFriendlyObstructionFor");
            JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("isFriendlyObstructionFor");
            if (jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                if (jSONArrayOptJSONArray != null) {
                }
                if (jSONArrayOptJSONArray != null) {
                    for (i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                        if (m135465b(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                        }
                    }
                    return true;
                }
                while (i3 < jSONArrayOptJSONArray.length()) {
                    if (m135465b(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                    }
                }
                return true;
            }
            if ((jSONArrayOptJSONArray3 == null && jSONArrayOptJSONArray4 == null) || (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray3.length() == jSONArrayOptJSONArray4.length())) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray3.length(); i5++) {
                    if (jSONArrayOptJSONArray3.optString(i5, "").equals(jSONArrayOptJSONArray4.optString(i5, ""))) {
                    }
                }
                jSONArrayOptJSONArray = jSONObject.optJSONArray("childViews");
                jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("childViews");
                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 == null) {
                    return true;
                }
                if ((jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 == null) || (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray.length() == jSONArrayOptJSONArray2.length())) {
                    while (i3 < jSONArrayOptJSONArray.length()) {
                        if (m135465b(jSONArrayOptJSONArray.optJSONObject(i3), jSONArrayOptJSONArray2.optJSONObject(i3))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }
}
