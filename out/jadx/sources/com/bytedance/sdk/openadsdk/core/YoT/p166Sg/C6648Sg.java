package com.bytedance.sdk.openadsdk.core.YoT.p166Sg;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.Sg */
/* JADX INFO: loaded from: classes2.dex */
public class C6648Sg extends C6649tN implements Comparable<C6648Sg> {
    private final float YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.YoT.Sg.Sg$YFl */
    /* JADX INFO: loaded from: classes8.dex */
    public static class YFl {

        /* JADX INFO: renamed from: Sg */
        private final float f66353Sg;
        private final String YFl;

        /* JADX INFO: renamed from: tN */
        private C6649tN.tN f66354tN = C6649tN.tN.TRACKING_URL;
        private boolean AlY = false;

        public YFl(String str, float f3) {
            this.YFl = str;
            this.f66353Sg = f3;
        }

        public C6648Sg YFl() {
            return new C6648Sg(this.f66353Sg, this.YFl, this.f66354tN, Boolean.valueOf(this.AlY));
        }
    }

    private C6648Sg(float f3, String str, C6649tN.tN tNVar, Boolean bool) {
        super(str, tNVar, bool);
        this.YFl = f3;
    }

    /* JADX INFO: renamed from: Sg */
    public JSONObject m58998Sg() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", m59006tN());
        jSONObject.put("trackingFraction", this.YFl);
        return jSONObject;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: YFl, reason: merged with bridge method [inline-methods] */
    public int compareTo(C6648Sg c6648Sg) {
        if (c6648Sg == null) {
            return 1;
        }
        float f3 = this.YFl;
        float f4 = c6648Sg.YFl;
        if (f3 > f4) {
            return 1;
        }
        return f3 < f4 ? -1 : 0;
    }

    public boolean YFl(float f3) {
        return this.YFl <= f3 && !m59007wN();
    }

    @Override // com.bytedance.sdk.openadsdk.core.YoT.p166Sg.C6649tN
    /* JADX INFO: renamed from: j_ */
    public void mo58999j_() {
        super.mo58999j_();
    }
}
