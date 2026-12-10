package com.applovin.impl;

import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.kn */
/* JADX INFO: loaded from: classes2.dex */
public class C4553kn extends AbstractC4728mn {

    /* JADX INFO: renamed from: h */
    private final AbstractC4963b f55894h;

    /* JADX INFO: renamed from: i */
    private final AppLovinAdRewardListener f55895i;

    public C4553kn(AbstractC4963b abstractC4963b, AppLovinAdRewardListener appLovinAdRewardListener, C5018j c5018j) {
        super("TaskValidateAppLovinReward", c5018j);
        this.f55894h = abstractC4963b;
        this.f55895i = appLovinAdRewardListener;
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47665a(int i3) {
        String str;
        super.mo47665a(i3);
        if (i3 < 400 || i3 >= 500) {
            this.f55895i.validationRequestFailed(this.f55894h, i3);
            str = "network_timeout";
        } else {
            this.f55895i.userRewardRejected(this.f55894h, Collections.emptyMap());
            str = "rejected";
        }
        this.f55894h.m51738a(C4326eh.m47630a(str));
    }

    @Override // com.applovin.impl.AbstractC4728mn
    /* JADX INFO: renamed from: a */
    protected void mo49323a(C4326eh c4326eh) {
        this.f55894h.m51738a(c4326eh);
        String strM47633b = c4326eh.m47633b();
        Map<String, String> mapM47632a = c4326eh.m47632a();
        if (strM47633b.equals("accepted")) {
            this.f55895i.userRewardVerified(this.f55894h, mapM47632a);
            return;
        }
        if (strM47633b.equals("quota_exceeded")) {
            this.f55895i.userOverQuota(this.f55894h, mapM47632a);
        } else if (strM47633b.equals("rejected")) {
            this.f55895i.userRewardRejected(this.f55894h, mapM47632a);
        } else {
            this.f55895i.validationRequestFailed(this.f55894h, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: a */
    protected void mo47666a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, "zone_id", this.f55894h.getAdZone().m48378e());
        String clCode = this.f55894h.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.AbstractC4480in
    /* JADX INFO: renamed from: f */
    public String mo47668f() {
        return "2.0/vr";
    }

    @Override // com.applovin.impl.AbstractC4728mn
    /* JADX INFO: renamed from: h */
    protected boolean mo49324h() {
        return this.f55894h.m51720S0();
    }
}
