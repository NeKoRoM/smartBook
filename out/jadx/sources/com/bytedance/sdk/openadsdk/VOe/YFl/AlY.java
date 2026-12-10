package com.bytedance.sdk.openadsdk.VOe.YFl;

import com.bytedance.sdk.openadsdk.AlY.C6247tN;
import com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.utils.C6979mn;
import com.bytedance.sdk.openadsdk.utils.Sco;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AlY {
    public static void YFl(final Wwa wwa, final YFl yFl, final C6287wN.YFl yFl2) {
        wwa.mo59347qf();
        C6979mn.m60181tN(new com.bytedance.sdk.component.qsH.qsH("mrc_report") { // from class: com.bytedance.sdk.openadsdk.VOe.YFl.AlY.1
            @Override // java.lang.Runnable
            public void run() {
                if (wwa.JwO()) {
                    if (wwa.mo59270Pj()) {
                        C6649tN.YFl(wwa.mo59271RX(), new C6649tN.Sg("show_urls", wwa));
                    } else {
                        C6247tN.YFl(wwa);
                    }
                }
                String strYFl = Sco.YFl(wwa);
                JSONObject jSONObject = new JSONObject();
                YFl yFl3 = yFl;
                if (yFl3 != null) {
                    try {
                        jSONObject.put("root_view", YFl.YFl(yFl3));
                        C6287wN.YFl yFl4 = yFl2;
                        if (yFl4 != null) {
                            int i3 = yFl4.YFl;
                            if (i3 != -1) {
                                jSONObject.put("dynamic_show_type", i3);
                            }
                            int i4 = yFl2.f65265Sg;
                            if (i4 != -1) {
                                jSONObject.put("ad_show_order", i4 + 1);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                C6247tN.m57909Sg(wwa, strYFl, "mrc_show", jSONObject);
            }
        });
    }
}
