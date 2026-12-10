package com.bytedance.sdk.openadsdk.core.model;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.tN */
/* JADX INFO: loaded from: classes9.dex */
public class C6734tN {
    private int DSW;
    private String YFl = "";

    /* JADX INFO: renamed from: Sg */
    private String f66809Sg = "";

    /* JADX INFO: renamed from: tN */
    private String f66810tN = "";
    private String AlY = "";

    /* JADX INFO: renamed from: wN */
    private double f66812wN = -1.0d;

    /* JADX INFO: renamed from: vc */
    private int f66811vc = -1;

    public double AlY() {
        return this.f66812wN;
    }

    public void AlY(String str) {
        this.AlY = str;
    }

    public String DSW() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public String m59502Sg() {
        return this.f66809Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59503Sg(int i3) {
        this.DSW = i3;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59504Sg(String str) {
        this.f66809Sg = str;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(double d3) {
        if (d3 < 1.0d || d3 > 5.0d) {
            this.f66812wN = -1.0d;
        } else {
            this.f66812wN = d3;
        }
    }

    public void YFl(int i3) {
        if (i3 <= 0) {
            this.f66811vc = -1;
        } else {
            this.f66811vc = i3;
        }
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    public JSONObject qsH() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("app_name", m59502Sg());
            jSONObject.put(CampaignEx.JSON_KEY_APP_SIZE, m59507vc());
            jSONObject.put("comment_num", m59508wN());
            jSONObject.put(DownloadModel.DOWNLOAD_URL, YFl());
            jSONObject.put("package_name", m59505tN());
            jSONObject.put("score", AlY());
            jSONObject.put("app_category", DSW());
        } catch (Exception e3) {
            com.bytedance.sdk.component.utils.YoT.m57490Sg(e3.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: tN */
    public String m59505tN() {
        return this.f66810tN;
    }

    /* JADX INFO: renamed from: tN */
    public void m59506tN(String str) {
        this.f66810tN = str;
    }

    /* JADX INFO: renamed from: vc */
    public int m59507vc() {
        return this.DSW;
    }

    /* JADX INFO: renamed from: wN */
    public int m59508wN() {
        return this.f66811vc;
    }
}
