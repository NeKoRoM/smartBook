package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceConfiguration;
import io.appmetrica.analytics.coreutils.internal.services.UtilityServiceProvider;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.fn */
/* JADX INFO: loaded from: classes13.dex */
public final class C24114fn implements InterfaceC24272ll {

    /* JADX INFO: renamed from: a */
    public final UtilityServiceProvider f164813a;

    public C24114fn(@NotNull UtilityServiceProvider utilityServiceProvider) {
        this.f164813a = utilityServiceProvider;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC24272ll
    /* JADX INFO: renamed from: a */
    public final void mo143955a(@NotNull C24139gl c24139gl) {
        this.f164813a.updateConfiguration(new UtilityServiceConfiguration(c24139gl.f164918v, c24139gl.f164917u));
    }
}
