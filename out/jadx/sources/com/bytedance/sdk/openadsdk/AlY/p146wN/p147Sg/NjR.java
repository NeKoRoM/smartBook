package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class NjR implements InterfaceC6255tN {

    /* JADX INFO: renamed from: Sg */
    private final long f65166Sg;
    private final String YFl;

    public NjR(String str, long j3) {
        this.YFl = str;
        this.f65166Sg = j3;
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.InterfaceC6255tN
    public void YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.YFl);
            jSONObject.put("preload_size", this.f65166Sg);
        } catch (Throwable th) {
            YoT.YFl("LoadVideoCancelModel", th.getMessage());
        }
    }
}
