package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Hi */
/* JADX INFO: loaded from: classes4.dex */
public final class C23520Hi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Throwable f163356a;

    public C23520Hi(Throwable th) {
        this.f163356a = th;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportUnhandledException(this.f163356a);
    }
}
