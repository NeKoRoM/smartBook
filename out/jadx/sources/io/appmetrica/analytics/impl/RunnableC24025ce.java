package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ce */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC24025ce implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PluginErrorDetails f164521a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24105fe f164522b;

    public RunnableC24025ce(C24105fe c24105fe, PluginErrorDetails pluginErrorDetails) {
        this.f164522b = c24105fe;
        this.f164521a = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC23680Oa) this.f164522b.f164802d.get()).getPluginExtension().reportUnhandledException(this.f164521a);
    }
}
