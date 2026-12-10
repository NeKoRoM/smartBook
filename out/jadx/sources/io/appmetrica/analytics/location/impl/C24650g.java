package io.appmetrica.analytics.location.impl;

import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProvider;
import io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.location.impl.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C24650g implements LastKnownLocationExtractorProviderFactory {

    /* JADX INFO: renamed from: a */
    public final LastKnownLocationExtractorProvider f166104a;

    /* JADX INFO: renamed from: b */
    public final C24646c f166105b = new C24646c("location-module-gpl");

    /* JADX INFO: renamed from: c */
    public final C24665v f166106c = new C24665v("network", new C24649f(), "location-module-network");

    /* JADX INFO: renamed from: d */
    public final C24665v f166107d = new C24665v("gps", new C24648e(), "location-module-gps");

    public C24650g(@NotNull LastKnownLocationExtractorProvider lastKnownLocationExtractorProvider) {
        this.f166104a = lastKnownLocationExtractorProvider;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getGplLastKnownLocationExtractorProvider() {
        return this.f166105b;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getGpsLastKnownLocationExtractorProvider() {
        return this.f166107d;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getNetworkLastKnownLocationExtractorProvider() {
        return this.f166106c;
    }

    @Override // io.appmetrica.analytics.locationapi.internal.LastKnownLocationExtractorProviderFactory
    @NotNull
    public final LastKnownLocationExtractorProvider getPassiveLastKnownLocationExtractorProvider() {
        return this.f166104a;
    }
}
