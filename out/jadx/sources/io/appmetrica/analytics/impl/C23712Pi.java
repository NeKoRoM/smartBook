package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Pi */
/* JADX INFO: loaded from: classes3.dex */
public final class C23712Pi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdRevenue f163722a;

    public C23712Pi(AdRevenue adRevenue) {
        this.f163722a = adRevenue;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportAdRevenue(this.f163722a);
    }
}
