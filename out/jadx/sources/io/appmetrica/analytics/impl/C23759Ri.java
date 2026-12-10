package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ri */
/* JADX INFO: loaded from: classes11.dex */
public final class C23759Ri implements InterfaceC23656Na {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PluginErrorDetails f163799a;

    public C23759Ri(PluginErrorDetails pluginErrorDetails) {
        this.f163799a = pluginErrorDetails;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23656Na
    /* JADX INFO: renamed from: a */
    public final void mo144201a(InterfaceC23680Oa interfaceC23680Oa) {
        interfaceC23680Oa.getPluginExtension().reportUnhandledException(this.f163799a);
    }
}
