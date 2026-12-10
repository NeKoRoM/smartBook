package com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg;

import com.bytedance.sdk.openadsdk.AlY.p146wN.p147Sg.InterfaceC6255tN;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class YFl<T extends InterfaceC6255tN> {
    private T AlY;

    /* JADX INFO: renamed from: Sg */
    private String f65169Sg;
    private Wwa YFl;

    /* JADX INFO: renamed from: tN */
    private JSONObject f65170tN;

    /* JADX INFO: renamed from: wN */
    private boolean f65171wN = false;

    public YFl(Wwa wwa, String str, JSONObject jSONObject, T t2) {
        this.YFl = wwa;
        this.f65169Sg = str;
        this.f65170tN = jSONObject;
        this.AlY = t2;
    }

    public T AlY() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: Sg */
    public String m57939Sg() {
        return this.f65169Sg;
    }

    public Wwa YFl() {
        return this.YFl;
    }

    public void YFl(boolean z2) {
        this.f65171wN = z2;
    }

    /* JADX INFO: renamed from: tN */
    public JSONObject m57940tN() {
        if (this.f65170tN == null) {
            this.f65170tN = new JSONObject();
        }
        return this.f65170tN;
    }

    /* JADX INFO: renamed from: wN */
    public boolean m57941wN() {
        return this.f65171wN;
    }
}
