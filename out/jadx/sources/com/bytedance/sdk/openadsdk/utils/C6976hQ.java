package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.hQ */
/* JADX INFO: loaded from: classes6.dex */
public class C6976hQ {
    private static final Map<String, C6976hQ> YFl = new HashMap();

    /* JADX INFO: renamed from: Sg */
    private SharedPreferences f67556Sg;

    private C6976hQ(String str, Context context) {
        if (context != null) {
            this.f67556Sg = context.getSharedPreferences(str, 0);
        }
    }

    public static C6976hQ YFl(String str, Context context) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_sp";
        }
        Map<String, C6976hQ> map = YFl;
        C6976hQ c6976hQ = map.get(str);
        if (c6976hQ != null) {
            return c6976hQ;
        }
        C6976hQ c6976hQ2 = new C6976hQ(str, context);
        map.put(str, c6976hQ2);
        return c6976hQ2;
    }

    public String YFl(String str, String str2) {
        try {
            return this.f67556Sg.getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public void YFl(String str) {
        try {
            this.f67556Sg.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }
}
