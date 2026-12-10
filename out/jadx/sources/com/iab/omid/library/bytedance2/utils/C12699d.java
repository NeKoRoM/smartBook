package com.iab.omid.library.bytedance2.utils;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.bytedance2.C12672a;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.utils.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C12699d {
    /* JADX INFO: renamed from: a */
    public static void m89600a(String str) {
        if (!C12672a.f94662a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m89601a(String str, Exception exc) {
        if ((!C12672a.f94662a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
