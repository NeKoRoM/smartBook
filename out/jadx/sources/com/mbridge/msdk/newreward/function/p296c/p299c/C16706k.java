package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.k */
/* JADX INFO: loaded from: classes4.dex */
public final class C16706k extends AbstractC16698c {

    /* JADX INFO: renamed from: c */
    private final C16717v f124576c;

    public C16706k(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        this.f124576c = new C16717v(m113958b(), m113960c(), this);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.AbstractC16698c
    /* JADX INFO: renamed from: a_ */
    protected final boolean mo113968a_() {
        if (m113960c() == null) {
            return false;
        }
        CampaignEx campaignExM113847h = m113960c().m113847h();
        if (campaignExM113847h == null || campaignExM113847h.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignExM113847h.getRewardTemplateMode().m112255e())) {
            return true;
        }
        ArrayList<Integer> rsIgnoreCheckRule = campaignExM113847h.getRsIgnoreCheckRule();
        if (rsIgnoreCheckRule != null && !rsIgnoreCheckRule.isEmpty()) {
            try {
                return rsIgnoreCheckRule.contains(1);
            } catch (Exception unused) {
            }
        }
        return false;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: b_ */
    public final int mo113971b_() {
        return 2;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        CampaignEx campaignExM113847h;
        return (m113960c() == null || (campaignExM113847h = m113960c().m113847h()) == null || campaignExM113847h.getRewardTemplateMode() == null || TextUtils.isEmpty(campaignExM113847h.getRewardTemplateMode().m112255e())) ? "" : campaignExM113847h.getRewardTemplateMode().m112255e();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return this.f124576c;
    }
}
