package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.eT */
/* JADX INFO: loaded from: classes7.dex */
public class C6253eT implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    private final long f65174Sg;
    private final String YFl;

    public C6253eT(String str, long j3) {
        this.YFl = str;
        this.f65174Sg = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.InterfaceC6255tN
    public void YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.YFl);
            jSONObject.put("preload_size", this.f65174Sg);
        } catch (Throwable th) {
            YoT.YFl("LoadVideoStartModel", th.getMessage());
        }
    }
}
