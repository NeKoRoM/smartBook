package com.iab.omid.library.corpmailru.p206d;

import android.text.TextUtils;
import android.util.Log;
import com.iab.omid.library.corpmailru.C12718a;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.d.c */
/* JADX INFO: loaded from: classes14.dex */
public final class C12739c {
    /* JADX INFO: renamed from: a */
    public static void m89790a(String str) {
        if (!C12718a.f94788a.booleanValue() || TextUtils.isEmpty(str)) {
            return;
        }
        Log.i("OMIDLIB", str);
    }

    /* JADX INFO: renamed from: a */
    public static void m89791a(String str, Exception exc) {
        if ((!C12718a.f94788a.booleanValue() || TextUtils.isEmpty(str)) && exc == null) {
            return;
        }
        Log.e("OMIDLIB", str, exc);
    }
}
