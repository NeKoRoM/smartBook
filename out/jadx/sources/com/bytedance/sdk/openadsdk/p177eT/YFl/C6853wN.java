package com.bytedance.sdk.openadsdk.p177eT.YFl;

import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.core.C6706hQ;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.eT.YFl.wN */
/* JADX INFO: loaded from: classes9.dex */
public class C6853wN extends AbstractC5974wN<JSONObject, JSONObject> {
    private final WeakReference<C6706hQ> YFl;

    public C6853wN(C6706hQ c6706hQ) {
        this.YFl = new WeakReference<>(c6706hQ);
    }

    public static void YFl(C5968lG c5968lG, C6706hQ c6706hQ) {
        c5968lG.YFl("interactiveFinish", new C6853wN(c6706hQ));
    }

    @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
    public JSONObject YFl(JSONObject jSONObject, C5973vc c5973vc) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        WeakReference<C6706hQ> weakReference = this.YFl;
        if (weakReference != null && weakReference.get() != null) {
            C6706hQ c6706hQ = this.YFl.get();
            Wwa wwaM59179tN = c6706hQ.m59179tN();
            try {
                boolean z2 = true;
                int i3 = 0;
                if (jSONObject.optInt("finish", 1) != 1) {
                    z2 = false;
                }
                int iOptInt = jSONObject.optInt("reduce_duration", -1);
                int iMo59341pm = wwaM59179tN != null ? wwaM59179tN.mo59341pm() : 0;
                if (iOptInt >= 0 && iMo59341pm >= 0) {
                    iOptInt = Math.min(iOptInt, iMo59341pm);
                } else if (iOptInt < 0) {
                    iOptInt = iMo59341pm >= 0 ? iMo59341pm : 0;
                }
                if (z2) {
                    c6706hQ.m59180tN(iOptInt);
                } else {
                    i3 = -1;
                }
                jSONObject2.put("code", i3);
                jSONObject2.put("reduce_duration", iOptInt);
            } catch (JSONException e3) {
                YoT.YFl("InteractiveFinishMethod", e3.getMessage());
            }
        }
        return jSONObject2;
    }
}
