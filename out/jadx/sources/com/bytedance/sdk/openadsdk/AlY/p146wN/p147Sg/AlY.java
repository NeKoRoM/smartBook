package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AlY implements InterfaceC6255tN {
    public int AlY = 0;

    /* JADX INFO: renamed from: Sg */
    public long f65152Sg;
    public long YFl;

    /* JADX INFO: renamed from: tN */
    public int f65153tN;

    /* JADX INFO: renamed from: Sg */
    public void m57919Sg(int i3) {
        this.AlY = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57920Sg(long j3) {
        this.f65152Sg = j3;
    }

    public void YFl(int i3) {
        this.f65153tN = i3;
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
            jSONObject.put("buffers_time", this.f65152Sg);
            jSONObject.put("break_reason", this.f65153tN);
            jSONObject.put("video_backup", this.AlY);
        } catch (Throwable th) {
            YoT.YFl("FeedBreakModel", th.getMessage());
        }
    }
}
