package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.network.NetworkClientWithCacheControl;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;
import io.appmetrica.analytics.networktasks.internal.CacheControlHttpsConnectionPerformer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.tk */
/* JADX INFO: loaded from: classes8.dex */
public final class C24479tk implements SimpleNetworkApi {

    /* JADX INFO: renamed from: a */
    public final CacheControlHttpsConnectionPerformer f165785a = new CacheControlHttpsConnectionPerformer(((C23375Bk) C24235ka.m145367h().m145392x()).getSslSocketFactory());

    @Override // io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi
    public final void performRequestWithCacheControl(@NotNull String str, @NotNull NetworkClientWithCacheControl networkClientWithCacheControl) {
        this.f165785a.performConnection(str, new C24514v3(networkClientWithCacheControl));
    }
}
