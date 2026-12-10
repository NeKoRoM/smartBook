package com.bytedance.sdk.component.YFl;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: com.bytedance.sdk.component.YFl.bZ */
/* JADX INFO: loaded from: classes.dex */
class C5966bZ {
    private static boolean YFl;

    static String YFl() {
        return "";
    }

    static String YFl(String str) {
        if (TextUtils.isEmpty(str)) {
            return "{\"code\":1}";
        }
        String strSubstring = YFl ? str.substring(1, str.length() - 1) : "";
        String strConcat = "{\"code\":1,\"__data\":".concat(String.valueOf(str));
        if (strSubstring.isEmpty()) {
            return strConcat + "}";
        }
        return strConcat + StringUtils.COMMA + strSubstring + "}";
    }

    static String YFl(Throwable th) {
        StringBuilder sb = new StringBuilder("{\"code\":");
        sb.append(th instanceof Wwa ? ((Wwa) th).YFl : 0);
        sb.append("}");
        return sb.toString();
    }

    static void YFl(boolean z2) {
        YFl = z2;
    }
}
