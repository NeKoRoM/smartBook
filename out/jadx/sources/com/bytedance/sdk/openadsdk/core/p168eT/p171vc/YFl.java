package com.bytedance.sdk.openadsdk.core.p168eT.p171vc;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {
    private String AlY;

    /* JADX INFO: renamed from: Sg */
    private String f66557Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private String f66558tN;

    /* JADX INFO: renamed from: wN */
    private String f66559wN;

    public YFl AlY(String str) {
        this.AlY = str;
        return this;
    }

    public String AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public YFl m59140Sg(String str) {
        this.f66557Sg = str;
        return this;
    }

    /* JADX INFO: renamed from: Sg */
    public String m59141Sg() {
        return this.f66557Sg;
    }

    public YFl YFl(String str) {
        this.YFl = str;
        return this;
    }

    public String YFl() {
        return this.YFl;
    }

    public JSONObject YFl(YFl yFl) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", this.YFl);
            jSONObject.put("md5", this.f66557Sg);
            jSONObject.put("url", this.f66558tN);
            if (yFl != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", yFl.YFl());
                jSONObject2.put("md5", yFl.m59141Sg());
                jSONObject2.put("url", yFl.m59143tN());
                jSONObject.put("overlay", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: tN */
    public YFl m59142tN(String str) {
        this.f66558tN = str;
        return this;
    }

    /* JADX INFO: renamed from: tN */
    public String m59143tN() {
        return this.f66558tN;
    }

    /* JADX INFO: renamed from: wN */
    public YFl m59144wN(String str) {
        this.f66559wN = str;
        return this;
    }

    /* JADX INFO: renamed from: wN */
    public String m59145wN() {
        return this.f66559wN;
    }
}
