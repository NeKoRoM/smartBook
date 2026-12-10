package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.identifiers.SdkIdentifiers;
import io.appmetrica.analytics.modulesapi.internal.client.ModuleServiceConfig;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.l4 */
/* JADX INFO: loaded from: classes.dex */
public final class C24255l4 implements ModuleServiceConfig {

    /* JADX INFO: renamed from: a */
    public final SdkIdentifiers f165246a;

    /* JADX INFO: renamed from: b */
    public final Object f165247b;

    public C24255l4(@NotNull SdkIdentifiers sdkIdentifiers, Object obj) {
        this.f165246a = sdkIdentifiers;
        this.f165247b = obj;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleServiceConfig
    public final Object getFeaturesConfig() {
        return this.f165247b;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.client.ModuleServiceConfig
    @NotNull
    public final SdkIdentifiers getIdentifiers() {
        return this.f165246a;
    }
}
