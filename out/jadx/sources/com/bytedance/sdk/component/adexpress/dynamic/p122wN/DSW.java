package com.bytedance.sdk.component.adexpress.dynamic.p122wN;

import com.bytedance.sdk.component.adexpress.AlY.AlY;
import com.bytedance.sdk.component.adexpress.dynamic.AlY.qsH;
import com.bytedance.sdk.component.adexpress.dynamic.p121vc.InterfaceC6066Sg;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DSW implements qsH {
    private InterfaceC6066Sg YFl;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public void m57329Sg(C5982GA c5982ga) {
        try {
            JSONObject jSONObjectM56950tN = c5982ga.m56950tN();
            JSONObject jSONObject = new JSONObject(jSONObjectM56950tN.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectM56950tN.optJSONObject("creative");
            qsH qshYFl = new C6073vc(jSONObject, jSONObjectOptJSONObject, jSONObjectM56950tN.optJSONObject("AdSize"), new JSONObject(jSONObjectM56950tN.optString("diff_template_Plugin"))).YFl(c5982ga.m56944Sg(), c5982ga.m56948nc(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), c5982ga);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("dynamic_creative"));
                qshYFl.YFl(jSONObject2.optString("color"));
                qshYFl.YFl(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.YFl.YFl(qshYFl);
        } catch (Exception unused2) {
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p122wN.qsH
    public void YFl(final C5982GA c5982ga) {
        if (c5982ga.YoT() == 1) {
            m57329Sg(c5982ga);
        } else {
            AlY.YFl(new com.bytedance.sdk.component.qsH.qsH("dynamicparse") { // from class: com.bytedance.sdk.component.adexpress.dynamic.wN.DSW.1
                @Override // java.lang.Runnable
                public void run() {
                    DSW.this.m57329Sg(c5982ga);
                }
            }, 5);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.p122wN.qsH
    public void YFl(InterfaceC6066Sg interfaceC6066Sg) {
        this.YFl = interfaceC6066Sg;
    }
}
