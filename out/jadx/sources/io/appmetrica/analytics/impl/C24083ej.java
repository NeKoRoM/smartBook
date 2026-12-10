package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ej */
/* JADX INFO: loaded from: classes7.dex */
public final class C24083ej implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164722a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Throwable f164723b;

    public C24083ej(String str, Throwable th) {
        this.f164722a = str;
        this.f164723b = th;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportError(this.f164722a, this.f164723b);
    }
}
