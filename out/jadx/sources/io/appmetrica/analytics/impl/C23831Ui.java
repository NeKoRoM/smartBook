package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.ModuleEvent;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ui */
/* JADX INFO: loaded from: classes14.dex */
public final class C23831Ui implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ModuleEvent f163921a;

    public C23831Ui(ModuleEvent moduleEvent) {
        this.f163921a = moduleEvent;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportEvent(this.f163921a);
    }
}
