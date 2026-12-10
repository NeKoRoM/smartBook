package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.PluginErrorDetails;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ee */
/* JADX INFO: loaded from: classes11.dex */
public final class RunnableC24078ee implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f164707a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f164708b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ PluginErrorDetails f164709c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24105fe f164710d;

    public RunnableC24078ee(C24105fe c24105fe, String str, String str2, PluginErrorDetails pluginErrorDetails) {
        this.f164710d = c24105fe;
        this.f164707a = str;
        this.f164708b = str2;
        this.f164709c = pluginErrorDetails;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((InterfaceC23680Oa) this.f164710d.f164802d.get()).getPluginExtension().reportError(this.f164707a, this.f164708b, this.f164709c);
    }
}
