package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.plugins.PluginErrorDetails;
import com.yandex.metrica.plugins.YandexMetricaPlugins;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.p3 */
/* JADX INFO: loaded from: classes9.dex */
public final class C20904p3 implements YandexMetricaPlugins {

    /* JADX INFO: renamed from: a */
    private final C21052ug f148365a;

    public C20904p3(@NotNull C21052ug c21052ug) {
        this.f148365a = c21052ug;
    }

    @Override // com.yandex.metrica.plugins.YandexMetricaPlugins
    public void reportError(@NotNull PluginErrorDetails pluginErrorDetails, @Nullable String str) {
        this.f148365a.m133118a(pluginErrorDetails, str);
    }

    @Override // com.yandex.metrica.plugins.YandexMetricaPlugins
    public void reportError(@NotNull String str, @Nullable String str2, @Nullable PluginErrorDetails pluginErrorDetails) {
        this.f148365a.m133119a(str, str2, pluginErrorDetails);
    }

    @Override // com.yandex.metrica.plugins.YandexMetricaPlugins
    public void reportUnhandledException(@NotNull PluginErrorDetails pluginErrorDetails) {
        this.f148365a.m133117a(pluginErrorDetails);
    }
}
