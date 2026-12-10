package com.bytedance.sdk.openadsdk.core.settings;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YFl extends AbstractC6776EH {
    public YFl() {
        super("tt_set_apm.prop", new AbstractC6776EH.YFl() { // from class: com.bytedance.sdk.openadsdk.core.settings.YFl.1
            @Override // com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH.YFl
            /* JADX INFO: renamed from: Sg */
            public void mo59620Sg() {
            }

            @Override // com.bytedance.sdk.openadsdk.core.settings.AbstractC6776EH.YFl
            public void YFl() {
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN
    public void YFl(JSONObject jSONObject) {
        InterfaceC6799wN.YFl YFl = YFl();
        if (jSONObject.has("apm_url")) {
            YFl.YFl("apm_url", jSONObject.optString("apm_url"));
        }
        if (jSONObject.has("perf_con")) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("perf_con");
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("perf_con_apm")) {
                    YFl.YFl("perf_con_apm", jSONObjectOptJSONObject.optInt("perf_con_apm"));
                }
            } catch (Exception unused) {
            }
        }
        YFl.YFl();
        AlY();
    }
}
