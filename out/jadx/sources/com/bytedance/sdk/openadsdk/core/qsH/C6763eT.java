package com.bytedance.sdk.openadsdk.core.qsH;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.qsH.eT */
/* JADX INFO: loaded from: classes8.dex */
public class C6763eT {
    private static int YFl(String str) {
        str.hashCode();
        switch (str) {
            case "banner_ad":
                return 1;
            case "rewarded_video":
                return 7;
            case "open_ad":
                return 3;
            case "fullscreen_interstitial_ad":
                return 8;
            case "interaction":
                return 2;
            default:
                return 5;
        }
    }

    public static void YFl(String str, int i3, String str2, String str3, String str4, com.bytedance.sdk.openadsdk.core.model.Wwa wwa) {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.bytedance.sdk.openadsdk.core.qsH.YFl(i3);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_source", str);
            com.bytedance.sdk.openadsdk.core.model.Wwa.YFl yFlMo59327lu = wwa.mo59327lu();
            if (yFlMo59327lu != null) {
                jSONObject.put("tpl_id", yFlMo59327lu.m59397vc());
                if ("Web".equals(str)) {
                    if (yFlMo59327lu.pDU()) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
            } else if (wwa.mo59280UI() != null) {
                jSONObject.put("tpl_id", wwa.mo59280UI().YFl());
                if ("Web".equals(str)) {
                    jSONObject.put("engine_version", "v3");
                }
            }
        } catch (Exception unused) {
        }
        C6897tN.YFl().YFl(com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl(YFl(str3)).m59845tN(str4).m59849wN(wwa != null ? wwa.ivp() : "").m59841Sg(i3).m59842Sg(jSONObject.toString()).m59847vc(str2));
    }
}
