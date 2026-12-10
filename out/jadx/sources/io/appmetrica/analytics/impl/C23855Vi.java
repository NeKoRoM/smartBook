package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Vi */
/* JADX INFO: loaded from: classes14.dex */
public final class C23855Vi implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f163963a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ byte[] f163964b;

    public C23855Vi(String str, byte[] bArr) {
        this.f163963a = str;
        this.f163964b = bArr;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.setSessionExtra(this.f163963a, this.f163964b);
    }
}
