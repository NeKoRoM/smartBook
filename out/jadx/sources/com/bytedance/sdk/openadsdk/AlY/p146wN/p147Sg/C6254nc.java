package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.component.utils.YoT;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.AlY.wN.Sg.nc */
/* JADX INFO: loaded from: classes8.dex */
public class C6254nc implements InterfaceC6255tN {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private long f65175Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private long f65176tN;

    /* JADX INFO: renamed from: vc */
    private String f65177vc;

    /* JADX INFO: renamed from: wN */
    private String f65178wN;

    /* JADX INFO: renamed from: Sg */
    public void m57944Sg(long j3) {
        this.f65176tN = j3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m57945Sg(String str) {
        this.f65178wN = str;
    }

    public void YFl(int i3) {
        this.AlY = i3;
    }

    public void YFl(long j3) {
        this.f65175Sg = j3;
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
            jSONObject.put("preload_size", this.f65175Sg);
            jSONObject.put("load_time", this.f65176tN);
            jSONObject.put("error_code", this.AlY);
            jSONObject.put("error_message", this.f65178wN);
            jSONObject.put("error_message_server", this.f65177vc);
        } catch (Throwable th) {
            YoT.YFl("LoadVideoErrorModel", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: tN */
    public void m57946tN(String str) {
        this.f65177vc = str;
    }
}
