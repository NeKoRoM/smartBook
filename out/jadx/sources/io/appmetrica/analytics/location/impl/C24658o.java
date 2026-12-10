package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.LocationReceiverProvider;
import io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.o */
/* JADX INFO: loaded from: classes8.dex */
public final class C24658o implements LocationReceiverProviderFactory {

    /* JADX INFO: renamed from: a */
    public final C24660q f166130a;

    public C24658o(@NotNull C24660q c24660q) {
        this.f166130a = c24660q;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24660q m146027a() {
        return this.f166130a;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LocationReceiverProviderFactory
    public final LocationReceiverProvider getPassiveLocationReceiverProvider() {
        return this.f166130a;
    }
}
