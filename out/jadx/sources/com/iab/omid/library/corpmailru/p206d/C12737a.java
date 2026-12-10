package com.iab.omid.library.corpmailru.p206d;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.d.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C12737a {
    /* JADX INFO: renamed from: a */
    public static String m89770a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    /* JADX INFO: renamed from: b */
    public static String m89771b() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    /* JADX INFO: renamed from: c */
    public static String m89772c() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: d */
    public static JSONObject m89773d() {
        JSONObject jSONObject = new JSONObject();
        C12738b.m89780a(jSONObject, "deviceType", m89770a());
        C12738b.m89780a(jSONObject, "osVersion", m89771b());
        C12738b.m89780a(jSONObject, C12918ad.f95495y, m89772c());
        return jSONObject;
    }
}
