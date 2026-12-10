package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class YoT implements InterfaceC6255tN {
    private long AlY;

    /* JADX INFO: renamed from: Sg */
    private long f65172Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private long f65173tN;

    /* JADX INFO: renamed from: Sg */
    public void m57942Sg(long j3) {
        this.f65173tN = j3;
    }

    public void YFl(long j3) {
        this.f65172Sg = j3;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    @Override // com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.InterfaceC6255tN
    public void YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.YFl);
            jSONObject.put("preload_size", this.f65172Sg);
            jSONObject.put("load_time", this.f65173tN);
            jSONObject.put("local_cache", this.AlY);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("LoadVideoSuccessModel", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m57943tN(long j3) {
        this.AlY = j3;
    }
}
