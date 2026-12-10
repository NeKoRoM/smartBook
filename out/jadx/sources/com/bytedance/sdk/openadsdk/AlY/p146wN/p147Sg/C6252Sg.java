package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.Sg */
/* JADX INFO: loaded from: classes13.dex */
public class C6252Sg implements InterfaceC6255tN {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private long f65167Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private int f65168tN;

    /* JADX INFO: renamed from: Sg */
    public void m57937Sg(int i3) {
        this.AlY = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57938Sg(long j3) {
        this.f65167Sg = j3;
    }

    public void YFl(int i3) {
        this.f65168tN = i3;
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
            jSONObject.put("total_duration", this.f65167Sg);
            jSONObject.put("vbtt_skip_type", this.f65168tN);
            jSONObject.put("skip_reason", this.AlY);
        } catch (Throwable th) {
            YoT.YFl("EndcardSkipModel", th.getMessage());
        }
    }
}
