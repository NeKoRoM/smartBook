package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Ob */
/* JADX INFO: loaded from: classes.dex */
public final class C23681Ob implements LocationReceiverProviderFactory {

    /* JADX INFO: renamed from: a */
    public final C23705Pb f163651a = new C23705Pb();

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory
    @NotNull
    public final LocationReceiverProvider getPassiveLocationReceiverProvider() {
        return this.f163651a;
    }
}
