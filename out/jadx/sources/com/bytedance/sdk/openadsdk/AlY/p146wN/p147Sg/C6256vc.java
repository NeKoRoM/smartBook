package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.vc */
/* JADX INFO: loaded from: classes7.dex */
public class C6256vc implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    private long f65184Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private int f65185tN = 0;

    /* JADX INFO: renamed from: Sg */
    public void m57949Sg(long j3) {
        this.f65184Sg = j3;
    }

    public void YFl(int i3) {
        this.f65185tN = i3;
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
            jSONObject.put("total_duration", this.YFl);
            jSONObject.put("buffers_time", this.f65184Sg);
            jSONObject.put("video_backup", this.f65185tN);
        } catch (Throwable th) {
            YoT.YFl("FeedOverModel", th.getMessage());
        }
    }
}
