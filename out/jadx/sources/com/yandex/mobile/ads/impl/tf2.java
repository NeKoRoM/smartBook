package com.yandex.mobile.ads.impl;

import android.os.Build;
import com.json.C12918ad;
import com.json.C14170v8;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public final class tf2 {
    /* JADX INFO: renamed from: a */
    public static JSONObject m141074a() {
        JSONObject jSONObject = new JSONObject();
        dg2.m135463a(jSONObject, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        dg2.m135463a(jSONObject, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        dg2.m135463a(jSONObject, C12918ad.f95495y, C14170v8.f103965d);
        return jSONObject;
    }
}
