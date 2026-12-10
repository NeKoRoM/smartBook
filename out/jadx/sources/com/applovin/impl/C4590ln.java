package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.ln */
/* JADX INFO: loaded from: classes13.dex */
public class C4590ln extends AbstractC4728mn {

    /* JADX INFO: renamed from: h */
    private final C4434he f56125h;

    public C4590ln(C4434he c4434he, C5018j c5018j) {
        super("TaskValidateMaxReward", c5018j);
        this.f56125h = c4434he;
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47665a(int i3) {
        super.mo47665a(i3);
        this.f56125h.m48515a(C4326eh.m47630a((i3 < 400 || i3 >= 500) ? "network_timeout" : "rejected"));
    }

    @Override // com.applovin.impl.AbstractC4728mn
    /* JADX INFO: renamed from: a */
    protected void mo49323a(C4326eh c4326eh) {
        this.f56125h.m48515a(c4326eh);
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47666a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.f56125h.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f56125h.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f56125h.m50523e());
        JsonUtils.putString(jSONObject, "ad_format", this.f56125h.getFormat().getLabel());
        String strM48525o0 = this.f56125h.m48525o0();
        if (!StringUtils.isValidString(strM48525o0)) {
            strM48525o0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strM48525o0);
        String strM47967B = this.f56125h.m47967B();
        if (!StringUtils.isValidString(strM47967B)) {
            strM47967B = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strM47967B);
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: f */
    protected String mo47668f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.AbstractC4728mn
    /* JADX INFO: renamed from: h */
    protected boolean mo49324h() {
        return this.f56125h.m48528r0();
    }
}
