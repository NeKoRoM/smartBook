package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ecommerce.ECommerceEvent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ni */
/* JADX INFO: loaded from: classes11.dex */
public final class C23664Ni implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ECommerceEvent f163625a;

    public C23664Ni(ECommerceEvent eCommerceEvent) {
        this.f163625a = eCommerceEvent;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportECommerce(this.f163625a);
    }
}
