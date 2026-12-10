package com.bytedance.sdk.openadsdk.p177eT.YFl;

import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class DSW extends AbstractC5974wN<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: Sg */
    private final String f67157Sg;
    private final C6706hQ YFl;

    public DSW(C6706hQ c6706hQ, String str) {
        this.YFl = c6706hQ;
        this.f67157Sg = str;
    }

    public static void YFl(C5968lG c5968lG, C6706hQ c6706hQ) {
        c5968lG.YFl("endcardDynamicCreatives", new DSW(c6706hQ, "endcardDynamicCreatives"));
        c5968lG.YFl("multiOpenCovert", new DSW(c6706hQ, "multiOpenCovert"));
    }

    @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
    public JSONObject YFl(JSONObject jSONObject, C5973vc c5973vc) throws Exception {
        if ("endcardDynamicCreatives".equals(this.f67157Sg)) {
            return this.YFl.m59183vc(jSONObject);
        }
        if (!"multiOpenCovert".equals(this.f67157Sg)) {
            return null;
        }
        this.YFl.DSW(jSONObject);
        return null;
    }
}
