package com.yandex.metrica.impl.p356ob;

import com.yandex.metrica.plugins.PluginErrorDetails;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.a7 */
/* JADX INFO: loaded from: classes8.dex */
public final class C20500a7 {

    /* JADX INFO: renamed from: a */
    private final C20094K0 f146995a;

    public C20500a7(@NotNull C20094K0 c20094k0) {
        this.f146995a = c20094k0;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C20908p7 m131777a(@NotNull PluginErrorDetails pluginErrorDetails) {
        return C20935q7.m132794a(pluginErrorDetails.getExceptionClass(), pluginErrorDetails.getMessage(), pluginErrorDetails.getStacktrace(), pluginErrorDetails.getPlatform(), pluginErrorDetails.getVirtualMachineVersion(), pluginErrorDetails.getPluginEnvironment(), this.f146995a.m130630a(), this.f146995a.m130631b());
    }
}
