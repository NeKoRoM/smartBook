package com.bytedance.sdk.openadsdk.core.p168eT.AlY;

import com.bytedance.adsdk.ugeno.core.InterfaceC5870EH;
import com.bytedance.sdk.component.adexpress.p116Sg.C5982GA;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class YFl extends C5982GA {
    private float AlY;

    /* JADX INFO: renamed from: Sg */
    private InterfaceC5870EH f66481Sg;
    private JSONObject YFl;

    /* JADX INFO: renamed from: tN */
    private float f66482tN;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.eT.AlY.YFl$YFl, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C28305YFl extends C5982GA.YFl {
        private float AlY;

        /* JADX INFO: renamed from: Sg */
        private InterfaceC5870EH f66483Sg;
        private JSONObject YFl;

        /* JADX INFO: renamed from: tN */
        private float f66484tN;

        /* JADX INFO: renamed from: Sg */
        public C28305YFl m59104Sg(float f3) {
            this.AlY = f3;
            return this;
        }

        @Override // com.bytedance.sdk.component.adexpress.p116Sg.C5982GA.YFl
        /* JADX INFO: renamed from: Sg, reason: merged with bridge method [inline-methods] */
        public YFl YFl() {
            return new YFl(this);
        }

        public C28305YFl YFl(float f3) {
            this.f66484tN = f3;
            return this;
        }

        public C28305YFl YFl(InterfaceC5870EH interfaceC5870EH) {
            this.f66483Sg = interfaceC5870EH;
            return this;
        }

        public C28305YFl YFl(JSONObject jSONObject) {
            this.YFl = jSONObject;
            return this;
        }
    }

    public YFl(C28305YFl c28305YFl) {
        super(c28305YFl);
        this.YFl = c28305YFl.YFl;
        this.f66481Sg = c28305YFl.f66483Sg;
        this.f66482tN = c28305YFl.f66484tN;
        this.AlY = c28305YFl.AlY;
    }

    public InterfaceC5870EH Cfr() {
        return this.f66481Sg;
    }

    /* JADX INFO: renamed from: Ga */
    public float m59100Ga() {
        return this.AlY;
    }

    /* JADX INFO: renamed from: YI */
    public float m59101YI() {
        return this.f66482tN;
    }

    public JSONObject dXO() {
        return this.YFl;
    }
}
