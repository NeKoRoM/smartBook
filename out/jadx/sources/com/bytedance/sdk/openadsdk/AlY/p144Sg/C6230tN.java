package com.bytedance.sdk.openadsdk.AlY.p144Sg;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.Sg.tN */
/* JADX INFO: loaded from: classes6.dex */
public class C6230tN implements InterfaceC6229Sg {
    InterfaceC6229Sg YFl;

    @Override // com.bytedance.sdk.openadsdk.AlY.p144Sg.InterfaceC6229Sg
    public void YFl(JSONObject jSONObject, long j3) throws JSONException {
        InterfaceC6229Sg interfaceC6229Sg = this.YFl;
        if (interfaceC6229Sg != null) {
            interfaceC6229Sg.YFl(jSONObject, j3);
        }
        if (j3 <= 0) {
            j3 = System.currentTimeMillis();
        }
        jSONObject.put("event_ts", j3);
    }
}
