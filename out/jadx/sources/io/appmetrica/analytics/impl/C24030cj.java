package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.cj */
/* JADX INFO: loaded from: classes14.dex */
public final class C24030cj implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164541a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164542b;

    public C24030cj(String str, String str2) {
        this.f164541a = str;
        this.f164542b = str2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportEvent(this.f164541a, this.f164542b);
    }
}
