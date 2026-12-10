package com.mbridge.msdk.dycreator.p241f;

import com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* JADX INFO: renamed from: com.mbridge.msdk.dycreator.f.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C16283a implements InterfaceC16284a {

    /* JADX INFO: renamed from: a */
    private DyOption f122585a;

    /* JADX INFO: renamed from: b */
    private CampaignEx f122586b;

    public C16283a(DyOption dyOption) {
        this.f122585a = dyOption;
        this.f122586b = dyOption.getCampaignEx();
    }

    @Override // com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a
    public final CampaignEx getBindData() {
        return this.f122586b;
    }

    @Override // com.mbridge.msdk.dycreator.p241f.p242a.InterfaceC16284a
    public final DyOption getEffectData() {
        return this.f122585a;
    }
}
