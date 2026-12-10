package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.plugins.AppMetricaPlugins;
import io.appmetrica.analytics.plugins.PluginErrorDetails;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24615z0 implements AppMetricaPlugins {

    /* JADX INFO: renamed from: a */
    public final C23355B0 f166042a;

    public C24615z0() {
        this(new C23355B0());
    }

    public C24615z0(@NotNull C23355B0 c23355b0) {
        this.f166042a = c23355b0;
    }

    @Override // io.appmetrica.analytics.plugins.AppMetricaPlugins
    public final void reportError(@NotNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        this.f166042a.m143967a(pluginErrorDetails, str);
    }

    @Override // io.appmetrica.analytics.plugins.AppMetricaPlugins
    public final void reportError(@NotNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f166042a.m143968a(str, str2, pluginErrorDetails);
    }

    @Override // io.appmetrica.analytics.plugins.AppMetricaPlugins
    public final void reportUnhandledException(@NotNull PluginErrorDetails pluginErrorDetails) {
        this.f166042a.m143966a(pluginErrorDetails);
    }
}
