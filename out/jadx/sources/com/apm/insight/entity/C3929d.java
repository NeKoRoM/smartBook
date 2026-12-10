package com.apm.insight.entity;

import android.os.Environment;
import com.apm.insight.C3944i;
import com.apm.insight.p034l.C3973h;
import com.apm.insight.p034l.C3976k;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.entity.d */
/* JADX INFO: loaded from: classes.dex */
public class C3929d {

    /* JADX INFO: renamed from: a */
    private static String f52042a;

    /* JADX INFO: renamed from: b */
    private static JSONObject f52043b;

    /* JADX INFO: renamed from: a */
    private static void m44630a() {
        JSONObject jSONObject;
        if (f52042a == null) {
            f52042a = Environment.getExternalStorageDirectory().getAbsolutePath() + "/Android/data/" + C3944i.m44756g().getPackageName() + "/AutomationTestInfo.json";
        }
        if (f52043b == null) {
            try {
                f52043b = new JSONObject(C3973h.m44957c(f52042a));
            } catch (IOException unused) {
                jSONObject = new JSONObject();
                f52043b = jSONObject;
            } catch (JSONException unused2) {
                jSONObject = new JSONObject();
                f52043b = jSONObject;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m44631a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            m44633c(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m44632b(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            m44634d(jSONObject);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m44633c(JSONObject jSONObject) {
        Object objOpt;
        m44630a();
        JSONObject jSONObject2 = f52043b;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!"slardar_filter".equals(next) && (objOpt = f52043b.opt(next)) != null) {
                try {
                    jSONObject.put(next, objOpt);
                } catch (JSONException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m44634d(JSONObject jSONObject) {
        m44630a();
        JSONObject jSONObject2 = f52043b;
        if (jSONObject2 == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("slardar_filter");
        if (C3976k.m44976a(jSONObjectOptJSONObject)) {
            return;
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("filters");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
            try {
                jSONObject.put("filters", jSONObjectOptJSONObject2);
            } catch (JSONException unused) {
            }
        }
        C3926a.m44586b(jSONObjectOptJSONObject2, jSONObjectOptJSONObject);
    }
}
