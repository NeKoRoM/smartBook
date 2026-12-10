package com.bytedance.sdk.component.qsH.p126Sg;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class YFl {
    public int AlY;

    /* JADX INFO: renamed from: Sg */
    public int f64572Sg;
    public int YFl;

    /* JADX INFO: renamed from: tN */
    public int f64573tN;

    public YFl(int i3, int i4, int i5, int i6) {
        this.YFl = i3;
        this.f64572Sg = i4;
        this.f64573tN = i5;
        this.AlY = i6;
    }

    public JSONObject YFl() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_thread_num", this.YFl);
            jSONObject.put("sdk_max_thread_num", this.f64572Sg);
            jSONObject.put("app_thread_num", this.f64573tN);
            jSONObject.put("app_max_thread_num", this.AlY);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
