package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.de */
/* JADX INFO: loaded from: classes11.dex */
public final class RunnableC24052de implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PluginErrorDetails f164597a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164598b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C24105fe f164599c;

    public RunnableC24052de(C24105fe c24105fe, PluginErrorDetails pluginErrorDetails, String str) {
        this.f164599c = c24105fe;
        this.f164597a = pluginErrorDetails;
        this.f164598b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC23680Oa) this.f164599c.f164802d.get()).getPluginExtension().reportError(this.f164597a, this.f164598b);
    }
}
