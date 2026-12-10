package com.bytedance.adsdk.ugeno.p106tN;

import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.AlY;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.tN.Sg */
/* JADX INFO: loaded from: classes12.dex */
public class C5888Sg {
    public static String YFl(String str, JSONObject jSONObject) {
        YFl yFlM56470tN;
        YFl.InterfaceC28268YFl interfaceC28268YFlYFl;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                return (!str.startsWith("${") || !str.endsWith("}") || (yFlM56470tN = AlY.YFl().m56470tN()) == null || (interfaceC28268YFlYFl = yFlM56470tN.YFl(str.substring(2, str.length() + (-1)))) == null) ? str : (String) interfaceC28268YFlYFl.YFl(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return str;
    }
}
