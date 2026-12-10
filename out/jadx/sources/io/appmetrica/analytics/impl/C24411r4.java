package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider;
import io.appmetrica.analytics.modulesapi.internal.common.ModulePreferences;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r4 */
/* JADX INFO: loaded from: classes14.dex */
public final class C24411r4 implements ClientStorageProvider {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24531vk f165632a;

    public C24411r4(@NotNull InterfaceC24531vk interfaceC24531vk) {
        this.f165632a = interfaceC24531vk;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ClientStorageProvider
    @NotNull
    public final ModulePreferences modulePreferences(@NotNull String str) {
        return new C23514Hc(str, this.f165632a);
    }
}
