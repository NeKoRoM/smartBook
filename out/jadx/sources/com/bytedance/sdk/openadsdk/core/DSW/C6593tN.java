package com.bytedance.sdk.openadsdk.core.DSW;

import com.bytedance.sdk.component.DSW.C5913Sg;
import com.bytedance.sdk.component.DSW.p111Sg.AbstractC5917tN;
import com.bytedance.sdk.component.DSW.p111Sg.AlY;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.p178lG.C6859tN;
import com.bytedance.sdk.openadsdk.utils.Sco;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.DSW.tN */
/* JADX INFO: loaded from: classes4.dex */
public class C6593tN {
    /* JADX INFO: renamed from: Sg */
    private static JSONObject m58667Sg(String str, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "over_freq");
            jSONObject.put("rit", str);
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("timestamp", j3);
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public static void YFl(String str, long j3) {
        JSONObject jSONObjectM58667Sg = m58667Sg(str, j3);
        AlY alYM56733Sg = C6859tN.YFl().m59796Sg().m56733Sg();
        alYM56733Sg.m56729Sg(Sco.AlY("/api/ad/union/sdk/stats/"));
        alYM56733Sg.AlY(jSONObjectM58667Sg.toString());
        alYM56733Sg.YFl(6);
        alYM56733Sg.YFl("uploadFrequentEvent");
        alYM56733Sg.YFl(new com.bytedance.sdk.component.DSW.YFl.YFl() { // from class: com.bytedance.sdk.openadsdk.core.DSW.tN.1
            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, C5913Sg c5913Sg) {
            }

            @Override // com.bytedance.sdk.component.DSW.YFl.YFl
            public void YFl(AbstractC5917tN abstractC5917tN, IOException iOException) {
                iOException.getMessage();
            }
        });
    }
}
