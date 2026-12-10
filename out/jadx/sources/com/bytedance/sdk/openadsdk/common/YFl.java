package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C6122EH;
import com.bytedance.sdk.component.utils.C6134tN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.utils.Sco;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class YFl {
    private static String YFl;

    public static String AlY() {
        return Sco.DSW();
    }

    public static String DSW() {
        try {
            if (!TextUtils.isEmpty(YFl)) {
                return YFl;
            }
            String strYFl = com.bytedance.sdk.openadsdk.core.NjR.YFl("sdk_app_sha1", 259200000L);
            YFl = strYFl;
            if (YFl(strYFl)) {
                return YFl;
            }
            String strYFl2 = C6134tN.YFl(C6707lG.YFl());
            YFl = strYFl2;
            if (!YFl(strYFl2)) {
                return "";
            }
            String upperCase = YFl.toUpperCase();
            YFl = upperCase;
            com.bytedance.sdk.openadsdk.core.NjR.YFl("sdk_app_sha1", upperCase);
            return YFl;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: Sg */
    public static String m58251Sg() {
        return "1371";
    }

    public static String YFl() {
        return "open_news";
    }

    public static String YFl(Context context) {
        return com.bytedance.sdk.openadsdk.core.YoT.YFl(context);
    }

    private static boolean YFl(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER)) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: tN */
    public static String m58252tN() {
        return BuildConfig.VERSION_NAME;
    }

    /* JADX INFO: renamed from: vc */
    public static String m58253vc() {
        return C6122EH.DSW(C6707lG.YFl());
    }

    /* JADX INFO: renamed from: wN */
    public static String m58254wN() {
        return com.bytedance.sdk.openadsdk.core.NjR.m58904Sg().m58923vc();
    }
}
