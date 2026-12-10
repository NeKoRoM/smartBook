package com.iab.omid.library.applovin.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.applovin.C12622a;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.utils.d */
/* JADX INFO: loaded from: classes10.dex */
public final class C12652d {
    /* JADX INFO: renamed from: a */
    public static void m89362a(String str) {
        if (!C12622a.f94533a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m89363a(String str, Exception exc) {
        if ((!C12622a.f94533a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }

    /* JADX INFO: renamed from: b */
    public static void m89364b(String str) {
        if (!C12622a.f94533a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.w("OMIDLIB", str);
    }
}
