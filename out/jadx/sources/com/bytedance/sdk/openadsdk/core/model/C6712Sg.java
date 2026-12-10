package com.bytedance.sdk.openadsdk.core.model;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.pDU.C6897tN;
import com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg;
import com.bytedance.sdk.openadsdk.pDU.YFl.InterfaceC6895tN;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.Sg */
/* JADX INFO: loaded from: classes9.dex */
public class C6712Sg {
    public ArrayList<Integer> AlY;

    /* JADX INFO: renamed from: Sg */
    public int f66620Sg;
    public String YFl;

    /* JADX INFO: renamed from: tN */
    public int f66621tN = 1;

    /* JADX INFO: renamed from: wN */
    public AdSlot f66622wN;

    public static void YFl(C6712Sg c6712Sg) {
        int iM59224Sg;
        if (c6712Sg == null || c6712Sg.AlY() == null || (iM59224Sg = c6712Sg.m59224Sg()) >= 0 || iM59224Sg == -8) {
            return;
        }
        C6897tN.YFl();
        C6897tN.YFl("rd_client_custom_error", false, new InterfaceC6891Sg() { // from class: com.bytedance.sdk.openadsdk.core.model.Sg.1
            @Override // com.bytedance.sdk.openadsdk.pDU.InterfaceC6891Sg
            public InterfaceC6895tN getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", C6712Sg.this.m59226tN());
                jSONObject.put("err_code", C6712Sg.this.m59224Sg());
                jSONObject.put("server_res_str", C6712Sg.this.YFl());
                if (C6712Sg.this.m59227wN() != null && C6712Sg.this.m59227wN().size() > 0) {
                    jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) C6712Sg.this.m59227wN()).toString());
                }
                return com.bytedance.sdk.openadsdk.pDU.YFl.AlY.m59839Sg().YFl("rd_client_custom_error").YFl(C6712Sg.this.AlY().getDurationSlotType()).m59842Sg(jSONObject.toString());
            }
        });
    }

    public AdSlot AlY() {
        return this.f66622wN;
    }

    /* JADX INFO: renamed from: Sg */
    public int m59224Sg() {
        return this.f66620Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59225Sg(int i3) {
        this.f66621tN = i3;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.f66620Sg = i3;
    }

    public void YFl(AdSlot adSlot) {
        this.f66622wN = adSlot;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public void YFl(ArrayList<Integer> arrayList) {
        this.AlY = arrayList;
    }

    /* JADX INFO: renamed from: tN */
    public int m59226tN() {
        return this.f66621tN;
    }

    /* JADX INFO: renamed from: wN */
    public ArrayList<Integer> m59227wN() {
        return this.AlY;
    }
}
