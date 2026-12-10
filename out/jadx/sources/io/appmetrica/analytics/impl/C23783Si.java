package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Si */
/* JADX INFO: loaded from: classes3.dex */
public final class C23783Si implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PluginErrorDetails f163842a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f163843b;

    public C23783Si(PluginErrorDetails pluginErrorDetails, String str) {
        this.f163842a = pluginErrorDetails;
        this.f163843b = str;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.getPluginExtension().reportError(this.f163842a, this.f163843b);
    }
}
