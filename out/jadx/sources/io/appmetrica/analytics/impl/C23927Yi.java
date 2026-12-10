package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yi */
/* JADX INFO: loaded from: classes13.dex */
public final class C23927Yi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164222a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164223b;

    public C23927Yi(String str, String str2) {
        this.f164222a = str;
        this.f164223b = str2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.putAppEnvironmentValue(this.f164222a, this.f164223b);
    }
}
