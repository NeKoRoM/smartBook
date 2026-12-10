package com.mbridge.msdk.newreward.function.p296c.p299c;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.c.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C16701f extends AbstractC16697b {

    /* JADX INFO: renamed from: b */
    private final C16715t f124573b;

    public C16701f(C16686b c16686b, C16685a c16685a) {
        super(c16686b, c16685a);
        this.f124573b = new C16715t(m113958b(), m113960c(), this);
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: b_ */
    public final int mo113971b_() {
        return 4;
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: j */
    public final String mo113972j() {
        CampaignEx campaignExM113847h;
        return (m113960c() == null || (campaignExM113847h = m113960c().m113847h()) == null || TextUtils.isEmpty(campaignExM113847h.getendcard_url())) ? "" : campaignExM113847h.getendcard_url();
    }

    @Override // com.mbridge.msdk.newreward.function.p296c.p299c.InterfaceC16710o
    /* JADX INFO: renamed from: l */
    public final AbstractC16712q mo113973l() {
        return this.f124573b;
    }
}
