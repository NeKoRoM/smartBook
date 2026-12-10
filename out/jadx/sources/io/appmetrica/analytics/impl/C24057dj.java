package io.appmetrica.analytics.impl;

import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dj */
/* JADX INFO: loaded from: classes13.dex */
public final class C24057dj implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164602a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f164603b;

    public C24057dj(String str, Map map) {
        this.f164602a = str;
        this.f164603b = map;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.reportEvent(this.f164602a, this.f164603b);
    }
}
