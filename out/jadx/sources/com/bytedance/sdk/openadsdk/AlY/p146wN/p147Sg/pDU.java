package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bykv.p040vk.openvk.YFl.YFl.YFl.p051tN.YFl;
import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public class pDU implements InterfaceC6255tN {
    private final int AlY;

    /* JADX INFO: renamed from: Sg */
    private long f65179Sg;
    private long YFl;

    /* JADX INFO: renamed from: tN */
    private final int f65180tN;

    /* JADX INFO: renamed from: wN */
    private final String f65181wN;

    public pDU(YFl yFl) {
        this.f65180tN = yFl.m55747b();
        this.AlY = yFl.m55746a();
        this.f65181wN = yFl.m55749d();
    }

    /* JADX INFO: renamed from: Sg */
    public void m57947Sg(long j3) {
        this.f65179Sg = j3;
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
            jSONObject.put("total_duration", this.f65179Sg);
            jSONObject.put("error_code", this.f65180tN);
            jSONObject.put("extra_error_code", this.AlY);
            jSONObject.put("error_message", this.f65181wN);
        } catch (Throwable th) {
            YoT.YFl("PlayErrorModel", th.getMessage());
        }
    }
}
