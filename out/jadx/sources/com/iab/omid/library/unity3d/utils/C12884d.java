package com.iab.omid.library.unity3d.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.unity3d.C12857a;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.utils.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C12884d {
    /* JADX INFO: renamed from: a */
    public static void m90531a(String str) {
        if (!C12857a.f95161a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m90532a(String str, Exception exc) {
        if ((!C12857a.f95161a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
