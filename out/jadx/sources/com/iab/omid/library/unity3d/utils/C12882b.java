package com.iab.omid.library.unity3d.utils;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C12882b {
    /* JADX INFO: renamed from: a */
    public static String m90506a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m90507b() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: c */
    public static String m90508c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m90509d() {
        JSONObject jSONObject = new JSONObject();
        C12883c.m90518a(jSONObject, "deviceType", m90506a());
        C12883c.m90518a(jSONObject, "osVersion", m90508c());
        C12883c.m90518a(jSONObject, C12918ad.f95495y, m90507b());
        return jSONObject;
    }
}
