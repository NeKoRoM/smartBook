package com.iab.omid.library.applovin.utils;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.b */
/* JADX INFO: loaded from: classes14.dex */
public final class C12650b {
    /* JADX INFO: renamed from: a */
    public static String m89337a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m89338b() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: c */
    public static String m89339c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m89340d() {
        JSONObject jSONObject = new JSONObject();
        C12651c.m89349a(jSONObject, "deviceType", m89337a());
        C12651c.m89349a(jSONObject, "osVersion", m89339c());
        C12651c.m89349a(jSONObject, C12918ad.f95495y, m89338b());
        return jSONObject;
    }
}
