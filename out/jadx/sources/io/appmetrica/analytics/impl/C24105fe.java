package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import java.util.Collection;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fe */
/* JADX INFO: loaded from: classes11.dex */
public final class C24105fe implements IPluginReporter {

    /* JADX INFO: renamed from: a */
    public final C24186ie f164799a = new C24186ie();

    /* JADX INFO: renamed from: b */
    public final C24213je f164800b = new C24213je();

    /* JADX INFO: renamed from: c */
    public final IHandlerExecutor f164801c = C24385q4.m145682i().m145689e().m145160a();

    /* JADX INFO: renamed from: d */
    public final Provider f164802d;

    public C24105fe(@NonNull Provider<InterfaceC23680Oa> provider) {
        this.f164802d = provider;
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        C24186ie c24186ie = this.f164799a;
        c24186ie.f165056a.mo143960a(pluginErrorDetails);
        if (c24186ie.f165058c.mo143960a((Collection<Object>) (pluginErrorDetails != null ? pluginErrorDetails.getStacktrace() : null)).f165360a) {
            this.f164800b.getClass();
            this.f164801c.execute(new RunnableC24052de(this, pluginErrorDetails, str));
        }
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportError(@NonNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f164799a.f165057b.mo143960a(str);
        this.f164800b.getClass();
        this.f164801c.execute(new RunnableC24078ee(this, str, str2, pluginErrorDetails));
    }

    @Override // io.appmetrica.analytics.plugins.IPluginReporter
    public final void reportUnhandledException(@NonNull PluginErrorDetails pluginErrorDetails) {
        this.f164799a.f165056a.mo143960a(pluginErrorDetails);
        this.f164800b.getClass();
        this.f164801c.execute(new RunnableC24025ce(this, pluginErrorDetails));
    }
}
