package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public class wXo {
    private int AlY;

    /* JADX INFO: renamed from: Sg */
    private String f66817Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private int f66818tN;

    public static wXo YFl(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        wXo wxo = new wXo();
        try {
            wxo.YFl(jSONObject.optString("market_dpl", ""));
            wxo.m59519Sg(jSONObject.optString("market_dpl_auto", ""));
            wxo.YFl(jSONObject.optInt("exec_type", 0));
            wxo.m59518Sg(jSONObject.optInt("oem_vendor_type", 0));
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("OemModel", th.getMessage());
        }
        return wxo;
    }

    /* JADX INFO: renamed from: Sg */
    public String m59517Sg() {
        return this.f66818tN == 2 ? this.f66817Sg : this.YFl;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59518Sg(int i3) {
        this.AlY = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59519Sg(String str) {
        this.f66817Sg = str;
    }

    public void YFl(int i3) {
        this.f66818tN = i3;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public boolean YFl() {
        return this.AlY == 1;
    }

    /* JADX INFO: renamed from: tN */
    public JSONObject m59520tN() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.YFl)) {
                jSONObject.put("market_dpl", this.YFl);
            }
            if (!TextUtils.isEmpty(this.f66817Sg)) {
                jSONObject.put("market_dpl_auto", this.f66817Sg);
            }
            jSONObject.put("exec_type", this.f66818tN);
            jSONObject.put("oem_vendor_type", this.AlY);
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.YoT.YFl("OemModel", th.getMessage());
            return null;
        }
    }
}
