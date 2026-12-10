package com.bytedance.sdk.openadsdk.p177eT.YFl;

import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.openadsdk.core.qsH.YFl.C6757Sg;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class AlY extends AbstractC5974wN<JSONObject, JSONObject> {
    private JSONObject YFl;

    public AlY(JSONObject jSONObject) {
        this.YFl = jSONObject;
    }

    public static void YFl(C5968lG c5968lG, JSONObject jSONObject) {
        c5968lG.YFl("getData", new AlY(jSONObject));
    }

    @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
    public JSONObject YFl(JSONObject jSONObject, C5973vc c5973vc) throws Exception {
        return C6757Sg.YFl(this.YFl, jSONObject);
    }
}
