package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.p387io.IExecutionPolicy;
import io.appmetrica.analytics.coreapi.internal.p387io.SslSocketFactoryProvider;
import io.appmetrica.analytics.modulesapi.internal.network.SimpleNetworkApi;
import io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nd */
/* JADX INFO: loaded from: classes4.dex */
public final class C24316nd implements ServiceNetworkContext {

    /* JADX INFO: renamed from: a */
    public final C24494u9 f165404a;

    /* JADX INFO: renamed from: b */
    public final String f165405b = new C23931Ym().m144800a();

    /* JADX INFO: renamed from: c */
    public final C24479tk f165406c = new C24479tk();

    public C24316nd(@NotNull Context context) {
        this.f165404a = new C24494u9(context);
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final IExecutionPolicy getExecutionPolicy() {
        return this.f165404a;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final SimpleNetworkApi getNetworkApi() {
        return this.f165406c;
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final SslSocketFactoryProvider getSslSocketFactoryProvider() {
        return C24235ka.f165164C.m145392x();
    }

    @Override // io.appmetrica.analytics.modulesapi.internal.service.ServiceNetworkContext
    @NotNull
    public final String getUserAgent() {
        return this.f165405b;
    }
}
