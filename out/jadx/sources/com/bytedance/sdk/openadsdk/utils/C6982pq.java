package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.json.C14107tj;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.pq */
/* JADX INFO: loaded from: classes12.dex */
public class C6982pq {
    private static String YFl;

    /* JADX INFO: renamed from: Sg */
    public static String m60186Sg() {
        if (TextUtils.isEmpty(YFl)) {
            YFl = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return YFl;
    }

    public static String YFl(String str) {
        try {
            if (!YFl()) {
                return str;
            }
            String strM58918qO = com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58918qO();
            if (TextUtils.isEmpty(strM58918qO)) {
                return str;
            }
            Log.d("TestHelperUtils", "AnyDoorId=".concat(String.valueOf(strM58918qO)));
            return Uri.parse(str).buildUpon().appendQueryParameter(m60186Sg(), strM58918qO).appendQueryParameter(C14107tj.SESSION_HISTORY_KEY_AD_ID, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    public static boolean YFl() {
        return com.bytedance.sdk.component.utils.YoT.AlY() && com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58916lG() && com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().Wwa();
    }

    /* JADX INFO: renamed from: tN */
    public static boolean m60187tN() {
        return false;
    }
}
