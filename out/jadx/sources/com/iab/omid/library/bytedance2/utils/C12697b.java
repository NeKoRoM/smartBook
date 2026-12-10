package com.iab.omid.library.bytedance2.utils;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.b */
/* JADX INFO: loaded from: classes3.dex */
public final class C12697b {
    /* JADX INFO: renamed from: a */
    public static String m89575a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m89576b() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: c */
    public static String m89577c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m89578d() {
        JSONObject jSONObject = new JSONObject();
        C12698c.m89587a(jSONObject, "deviceType", m89575a());
        C12698c.m89587a(jSONObject, "osVersion", m89577c());
        C12698c.m89587a(jSONObject, C12918ad.f95495y, m89576b());
        return jSONObject;
    }
}
