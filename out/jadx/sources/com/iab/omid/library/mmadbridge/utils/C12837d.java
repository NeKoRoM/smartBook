package com.iab.omid.library.mmadbridge.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.mmadbridge.C12806a;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.utils.d */
/* JADX INFO: loaded from: classes12.dex */
public final class C12837d {
    /* JADX INFO: renamed from: a */
    public static void m90291a(String str) {
        if (!C12806a.f95026a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m90292a(String str, Exception exc) {
        if ((!C12806a.f95026a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }

    /* JADX INFO: renamed from: b */
    public static void m90293b(String str) {
        if (!C12806a.f95026a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.w("OMIDLIB", str);
    }
}
