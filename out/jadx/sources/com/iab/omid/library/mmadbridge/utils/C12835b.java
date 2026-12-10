package com.iab.omid.library.mmadbridge.utils;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.b */
/* JADX INFO: loaded from: classes13.dex */
public final class C12835b {
    /* JADX INFO: renamed from: a */
    public static String m90265a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m90266b() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: c */
    public static String m90267c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m90268d() {
        JSONObject jSONObject = new JSONObject();
        C12836c.m90277a(jSONObject, "deviceType", m90265a());
        C12836c.m90277a(jSONObject, "osVersion", m90267c());
        C12836c.m90277a(jSONObject, C12918ad.f95495y, m90266b());
        return jSONObject;
    }
}
