package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class qsH implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    private long f65182Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private int f65183tN;

    /* JADX INFO: renamed from: Sg */
    public void m57948Sg(long j3) {
        this.f65182Sg = j3;
    }

    public void YFl(int i3) {
        this.f65183tN = i3;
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
            jSONObject.put("video_start_duration", this.YFl);
            jSONObject.put("video_cache_size", this.f65182Sg);
            jSONObject.put("is_auto_play", this.f65183tN);
        } catch (Throwable th) {
            YoT.YFl("FeedPlayModel", th.getMessage());
        }
    }
}
