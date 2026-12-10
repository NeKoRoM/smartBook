package com.iab.omid.library.ironsrc.utils;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.utils.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C12785b {
    /* JADX INFO: renamed from: a */
    public static String m90019a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m90020b() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: c */
    public static String m90021c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m90022d() {
        JSONObject jSONObject = new JSONObject();
        C12786c.m90031a(jSONObject, "deviceType", m90019a());
        C12786c.m90031a(jSONObject, "osVersion", m90021c());
        C12786c.m90031a(jSONObject, C12918ad.f95495y, m90020b());
        return jSONObject;
    }
}
