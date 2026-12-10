package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ap */
/* JADX INFO: loaded from: classes4.dex */
public final class C16499ap {
    /* JADX INFO: renamed from: a */
    public static boolean m113095a(String str) {
        return str == null || TextUtils.isEmpty(str.trim()) || "null".equals(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m113096b(String str) {
        return (str == null || TextUtils.isEmpty(str.trim()) || "null".equals(str)) ? false : true;
    }
}
