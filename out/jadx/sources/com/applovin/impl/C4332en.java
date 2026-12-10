package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.en */
/* JADX INFO: loaded from: classes7.dex */
public class C4332en extends AbstractC4406gn {

    /* JADX INFO: renamed from: h */
    private final AbstractC4963b f54281h;

    public C4332en(AbstractC4963b abstractC4963b, C5018j c5018j) {
        super("TaskReportAppLovinReward", c5018j);
        this.f54281h = abstractC4963b;
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47665a(int i3) {
        super.mo47665a(i3);
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "Failed to report reward for ad: " + this.f54281h + " - error code: " + i3);
        }
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47666a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.f54281h.getAdZone().m48378e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.f54281h.m51727W());
        String clCode = this.f54281h.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.AbstractC4406gn
    /* JADX INFO: renamed from: b */
    protected void mo47667b(JSONObject jSONObject) {
        if (C5030n.m52216a()) {
            this.f60698c.m52227a(this.f60697b, "Reported reward successfully for ad: " + this.f54281h);
        }
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: f */
    protected String mo47668f() {
        return "2.0/cr";
    }

    @Override // com.applovin.impl.AbstractC4406gn
    /* JADX INFO: renamed from: h */
    protected C4326eh mo47669h() {
        return this.f54281h.m51758f();
    }

    @Override // com.applovin.impl.AbstractC4406gn
    /* JADX INFO: renamed from: i */
    protected void mo47670i() {
        if (C5030n.m52216a()) {
            this.f60698c.m52230b(this.f60697b, "No reward result was found for ad: " + this.f54281h);
        }
    }
}
