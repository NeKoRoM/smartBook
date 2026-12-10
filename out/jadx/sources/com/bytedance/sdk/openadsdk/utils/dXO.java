package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.json.C13467f5;
import com.json.mediationsdk.C13748d;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class dXO {
    public static void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, Double d3) {
        if (wwa == null || wwa.AfY() == null) {
            return;
        }
        Map<String, Object> mapAfY = wwa.AfY();
        try {
            Object obj = wwa.AfY().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapAfY.get(C13467f5.f100139z);
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d3 != null) {
                    strReplace = strReplace.replace("${AUCTION_BID_TO_WIN}", String.valueOf(d3));
                }
                C6707lG.m59192tN().YFl(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg("report Win error");
        }
    }

    public static void YFl(com.bytedance.sdk.openadsdk.core.model.Wwa wwa, Double d3, String str, String str2) {
        if (wwa == null || wwa.AfY() == null) {
            return;
        }
        Map<String, Object> mapAfY = wwa.AfY();
        try {
            Object obj = wwa.AfY().get(TTAdConstant.SDK_BIDDING_TYPE);
            if (obj != null && Integer.parseInt(obj.toString()) == 2) {
                String strReplace = (String) mapAfY.get(C13467f5.f100138y);
                if (TextUtils.isEmpty(strReplace)) {
                    return;
                }
                if (d3 != null) {
                    strReplace = strReplace.replace(C13748d.f101440m, String.valueOf(d3));
                }
                if (str != null) {
                    strReplace = strReplace.replace(C13748d.f101438k, str);
                }
                if (str2 != null) {
                    strReplace = strReplace.replace("${AUCTION_WINNER}", str2);
                }
                C6707lG.m59192tN().YFl(strReplace);
            }
        } catch (Throwable unused) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg("report Loss error");
        }
    }
}
