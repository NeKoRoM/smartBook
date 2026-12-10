package com.bytedance.sdk.openadsdk.p177eT.YFl;

import com.bytedance.sdk.component.NjR.AlY;
import com.bytedance.sdk.component.YFl.AbstractC5974wN;
import com.bytedance.sdk.component.YFl.C5968lG;
import com.bytedance.sdk.component.YFl.C5973vc;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class NjR extends AbstractC5974wN<JSONObject, JSONObject> {
    private WeakReference<AlY> YFl;

    public NjR(AlY alY) {
        this.YFl = new WeakReference<>(alY);
    }

    public static void YFl(C5968lG c5968lG, AlY alY) {
        c5968lG.YFl("preventTouchEvent", new NjR(alY));
    }

    @Override // com.bytedance.sdk.component.YFl.AbstractC5974wN
    public JSONObject YFl(JSONObject jSONObject, C5973vc c5973vc) throws Exception {
        JSONObject jSONObject2 = new JSONObject();
        try {
            boolean zOptBoolean = jSONObject.optBoolean("isPrevent", false);
            AlY alY = this.YFl.get();
            if (alY != null) {
                alY.setIsPreventTouchEvent(zOptBoolean);
                jSONObject2.put("success", true);
            } else {
                jSONObject2.put("success", false);
            }
        } catch (Throwable unused) {
            jSONObject2.put("success", false);
        }
        return jSONObject2;
    }
}
