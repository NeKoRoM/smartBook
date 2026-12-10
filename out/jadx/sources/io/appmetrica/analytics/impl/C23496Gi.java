package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Gi */
/* JADX INFO: loaded from: classes4.dex */
public final class C23496Gi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163283a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163284b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Throwable f163285c;

    public C23496Gi(String str, String str2, Throwable th) {
        this.f163283a = str;
        this.f163284b = str2;
        this.f163285c = th;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportError(this.f163283a, this.f163284b, this.f163285c);
    }
}
