package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes11.dex */
public class NjR {
    /* JADX INFO: renamed from: Sg */
    private static String m60098Sg(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.AlY.AlY.m59799Sg(null, str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public static String YFl() {
        return m60098Sg("any_door_id", null);
    }

    public static void YFl(String str) {
        YFl("any_door_id", str);
    }

    private static void YFl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.multipro.AlY.AlY.YFl((String) null, str, str2);
        } catch (Throwable unused) {
        }
    }
}
