package com.mbridge.msdk.reward.p312d;

import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.C17152h;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.reward.d.a */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC17053a extends AbstractC17055c {
    /* JADX INFO: renamed from: a */
    public abstract void mo114377a(int i3, String str, C16456c c16456c);

    /* JADX INFO: renamed from: a */
    public abstract void mo114378a(CampaignUnit campaignUnit);

    @Override // com.mbridge.msdk.reward.p312d.AbstractC17055c
    /* JADX INFO: renamed from: a */
    public final void mo114488a(List<Frame> list) {
    }

    @Override // com.mbridge.msdk.reward.p312d.AbstractC17055c
    /* JADX INFO: renamed from: a */
    public final void mo114489a(List<C17152h> list, CampaignUnit campaignUnit) {
        mo114378a(campaignUnit);
    }

    @Override // com.mbridge.msdk.reward.p312d.AbstractC17055c
    /* JADX INFO: renamed from: b */
    public final void mo114490b(int i3, String str, C16456c c16456c) {
        mo114377a(i3, str, c16456c);
    }
}
