package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.wN */
/* JADX INFO: loaded from: classes12.dex */
public class C6257wN implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    private long f65186Sg;
    private long YFl;

    /* JADX INFO: renamed from: Sg */
    public void m57950Sg(long j3) {
        this.f65186Sg = j3;
    }

    public void YFl(long j3) {
        this.YFl = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.InterfaceC6255tN
    public void YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.YFl);
            jSONObject.put("total_duration", this.f65186Sg);
        } catch (Throwable th) {
            YoT.YFl("FeedContinueModel", th.getMessage());
        }
    }
}
