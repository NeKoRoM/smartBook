package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.GA */
/* JADX INFO: loaded from: classes14.dex */
public class C6251GA implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    public int f65164Sg;
    public long YFl;

    /* JADX INFO: renamed from: tN */
    public long f65165tN;

    /* JADX INFO: renamed from: Sg */
    public void m57936Sg(long j3) {
        this.f65165tN = j3;
    }

    public void YFl(int i3) {
        this.f65164Sg = i3;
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
            jSONObject.put("buffers_count", this.f65164Sg);
            jSONObject.put("total_duration", this.f65165tN);
        } catch (Throwable th) {
            YoT.YFl("PlayBufferModel", th.getMessage());
        }
    }
}
