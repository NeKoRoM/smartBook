package com.bytedance.sdk.openadsdk.core.model;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.model.eT */
/* JADX INFO: loaded from: classes4.dex */
public class C6715eT {

    /* JADX INFO: renamed from: Sg */
    private String f66727Sg;
    private String YFl;

    /* JADX INFO: renamed from: tN */
    private int f66728tN;

    @Nullable
    public JSONObject AlY() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("u", this.YFl);
            jSONObject.put("ft", this.f66728tN);
            jSONObject.put("fu", this.f66727Sg);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Sg */
    public String m59420Sg() {
        return this.f66727Sg;
    }

    /* JADX INFO: renamed from: Sg */
    public void m59421Sg(String str) {
        this.f66727Sg = str;
    }

    public String YFl() {
        return this.YFl;
    }

    public void YFl(int i3) {
        this.f66728tN = i3;
    }

    public void YFl(String str) {
        this.YFl = str;
    }

    /* JADX INFO: renamed from: tN */
    public int m59422tN() {
        return this.f66728tN;
    }
}
