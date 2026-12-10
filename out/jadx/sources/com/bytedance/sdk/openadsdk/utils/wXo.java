package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.bytedance.sdk.component.utils.C6124Ne;
import com.json.C13977r8;

/* JADX INFO: loaded from: classes9.dex */
public class wXo {
    public static String YFl(Context context) {
        int iYFl = C6124Ne.YFl(context, 0L);
        if (iYFl == 2) {
            return "2g";
        }
        if (iYFl == 3) {
            return C13977r8.f102825a;
        }
        if (iYFl == 4) {
            return C13977r8.f102826b;
        }
        if (iYFl != 5) {
            return iYFl != 6 ? "mobile" : "5g";
        }
        return "4g";
    }
}
