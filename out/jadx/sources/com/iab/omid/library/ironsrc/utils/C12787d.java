package com.iab.omid.library.ironsrc.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.ironsrc.C12760a;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.utils.d */
/* JADX INFO: loaded from: classes4.dex */
public final class C12787d {
    /* JADX INFO: renamed from: a */
    public static void m90044a(String str) {
        if (!C12760a.f94901a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m90045a(String str, Exception exc) {
        if ((!C12760a.f94901a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
