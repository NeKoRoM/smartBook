package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class DSW implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    private long f65154Sg;
    private long YFl;

    /* JADX INFO: renamed from: Sg */
    public void m57921Sg(long j3) {
        this.f65154Sg = j3;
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
            jSONObject.put("total_duration", this.f65154Sg);
        } catch (Throwable th) {
            YoT.YFl("FeedPauseModel", th.getMessage());
        }
    }
}
