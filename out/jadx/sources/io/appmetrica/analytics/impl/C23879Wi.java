package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AdRevenue;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Wi */
/* JADX INFO: loaded from: classes6.dex */
public final class C23879Wi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AdRevenue f164084a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f164085b;

    public C23879Wi(AdRevenue adRevenue, boolean z2) {
        this.f164084a = adRevenue;
        this.f164085b = z2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportAdRevenue(this.f164084a, this.f164085b);
    }
}
