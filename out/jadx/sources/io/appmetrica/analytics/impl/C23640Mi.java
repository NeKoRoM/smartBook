package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.Revenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Mi */
/* JADX INFO: loaded from: classes11.dex */
public final class C23640Mi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Revenue f163583a;

    public C23640Mi(Revenue revenue) {
        this.f163583a = revenue;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportRevenue(this.f163583a);
    }
}
