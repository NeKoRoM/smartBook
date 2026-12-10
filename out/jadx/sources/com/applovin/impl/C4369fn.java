package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.fn */
/* JADX INFO: loaded from: classes14.dex */
public class C4369fn extends AbstractC4406gn {

    /* JADX INFO: renamed from: h */
    private final C4434he f54480h;

    public C4369fn(C4434he c4434he, C5018j c5018j) {
        super("TaskReportMaxReward", c5018j);
        this.f54480h = c4434he;
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47665a(int i3) {
        super.mo47665a(i3);
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Failed to report reward for mediated ad: " + this.f54480h + " - error code: " + i3);
        }
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47666a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "ad_unit_id", this.f54480h.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f54480h.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f54480h.m50523e());
        String strM48525o0 = this.f54480h.m48525o0();
        if (!StringUtils.isValidString(strM48525o0)) {
            strM48525o0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strM48525o0);
        String strM47967B = this.f54480h.m47967B();
        if (!StringUtils.isValidString(strM47967B)) {
            strM47967B = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strM47967B);
    }

    @Override // com.applovin.impl.AbstractC4406gn
    /* JADX INFO: renamed from: b */
    protected void mo47667b(JSONObject jSONObject) {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Reported reward successfully for mediated ad: " + this.f54480h);
        }
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: f */
    protected String mo47668f() {
        return "2.0/mcr";
    }

    @Override // com.applovin.impl.AbstractC4406gn
    /* JADX INFO: renamed from: h */
    protected C4326eh mo47669h() {
        return this.f54480h.m48521k0();
    }

    @Override // com.applovin.impl.AbstractC4406gn
    /* JADX INFO: renamed from: i */
    protected void mo47670i() {
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "No reward result was found for mediated ad: " + this.f54480h);
        }
    }
}
