package com.bytedance.sdk.openadsdk.core.settings;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.settings.nc */
/* JADX INFO: loaded from: classes10.dex */
public class C6781nc extends AbstractC6776EH {
    public C6781nc() {
        super("tt_set_mediation.prop", null);
    }

    @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC6799wN
    public void YFl(JSONObject jSONObject) {
        if (jSONObject.has("mediation_init_conf")) {
            InterfaceC6799wN.YFl YFl = YFl();
            YFl.YFl("mediation_init_conf", jSONObject.optString("mediation_init_conf"));
            YFl.YFl();
            AlY();
        }
    }
}
