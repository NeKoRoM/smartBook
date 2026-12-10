package com.bytedance.sdk.openadsdk.VOe.YFl;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class YFl {

    /* JADX INFO: renamed from: Sg */
    private final int f65263Sg;
    private final int YFl;

    /* JADX INFO: renamed from: tN */
    private final float f65264tN;

    public YFl(int i3, int i4, float f3) {
        this.YFl = i3;
        this.f65263Sg = i4;
        this.f65264tN = f3;
    }

    public static JSONObject YFl(YFl yFl) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("width", yFl.YFl);
        jSONObject.put("height", yFl.f65263Sg);
        jSONObject.put("alpha", yFl.f65264tN);
        return jSONObject;
    }
}
