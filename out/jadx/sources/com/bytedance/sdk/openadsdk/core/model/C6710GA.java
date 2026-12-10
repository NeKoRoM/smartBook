package com.bytedance.sdk.openadsdk.core.model;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.GA */
/* JADX INFO: loaded from: classes12.dex */
public class C6710GA {
    private final int AlY;

    /* JADX INFO: renamed from: Sg */
    private final int f66609Sg;
    private final int YFl;

    /* JADX INFO: renamed from: tN */
    private final int f66610tN;

    public C6710GA(JSONObject jSONObject) {
        this.YFl = jSONObject.optInt("auto_click", 0);
        this.f66609Sg = jSONObject.optInt("close_jump_probability", 0);
        this.f66610tN = jSONObject.optInt("skip_jump_probability", 0);
        this.AlY = jSONObject.optInt("hidden_bar", 0);
    }

    public static boolean YFl(Wwa wwa) {
        if (wwa == null || !wwa.mo59368yn() || wwa.EAq() == null) {
            return false;
        }
        return wwa.EAq().AlY();
    }

    public boolean AlY() {
        return this.AlY == 1;
    }

    /* JADX INFO: renamed from: Sg */
    public int m59206Sg() {
        int i3 = this.f66609Sg;
        if (i3 < 0 || i3 > 100) {
            return 0;
        }
        return i3;
    }

    public int YFl() {
        return this.YFl;
    }

    /* JADX INFO: renamed from: tN */
    public int m59207tN() {
        int i3 = this.f66610tN;
        if (i3 < 0 || i3 > 100) {
            return 0;
        }
        return i3;
    }

    /* JADX INFO: renamed from: wN */
    public JSONObject m59208wN() {
        try {
            JSONObject jSONObject = new JSONObject();
            int i3 = this.YFl;
            if (i3 == 1) {
                jSONObject.put("auto_click", i3);
            }
            int i4 = this.f66609Sg;
            if (i4 > 0 && i4 <= 100) {
                jSONObject.put("close_jump_probability", i4);
            }
            int i5 = this.f66610tN;
            if (i5 > 0 && i5 <= 100) {
                jSONObject.put("skip_jump_probability", i5);
            }
            if (this.AlY == 1) {
                jSONObject.put("hidden_bar", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
