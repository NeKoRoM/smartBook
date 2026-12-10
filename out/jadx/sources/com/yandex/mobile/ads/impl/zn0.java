package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class zn0 implements yn0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22684wc f161961a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ep1 f161962b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ev0 f161963c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21809ip f161964d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22144nt f161965e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final po0 f161966f;

    public zn0(@NotNull C22684wc appDataSource, @NotNull ep1 sdkIntegrationDataSource, @NotNull ev0 mediationNetworksDataSource, @NotNull C21809ip consentsDataSource, @NotNull C22144nt debugErrorIndicatorDataSource, @NotNull po0 logsDataSource) {
        Intrinsics.m151744j(appDataSource, "appDataSource");
        Intrinsics.m151744j(sdkIntegrationDataSource, "sdkIntegrationDataSource");
        Intrinsics.m151744j(mediationNetworksDataSource, "mediationNetworksDataSource");
        Intrinsics.m151744j(consentsDataSource, "consentsDataSource");
        Intrinsics.m151744j(debugErrorIndicatorDataSource, "debugErrorIndicatorDataSource");
        Intrinsics.m151744j(logsDataSource, "logsDataSource");
        this.f161961a = appDataSource;
        this.f161962b = sdkIntegrationDataSource;
        this.f161963c = mediationNetworksDataSource;
        this.f161964d = consentsDataSource;
        this.f161965e = debugErrorIndicatorDataSource;
        this.f161966f = logsDataSource;
    }

    @Override // com.yandex.mobile.ads.impl.yn0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22908zu mo143276a() {
        return new C22908zu(this.f161961a.m142394a(), this.f161962b.m135886a(), this.f161963c.m135993a(), this.f161964d.m137560a(), this.f161965e.m139222a(), this.f161966f.m139849a());
    }

    @Override // com.yandex.mobile.ads.impl.yn0
    /* JADX INFO: renamed from: a */
    public final void mo143277a(boolean z2) {
        this.f161965e.m139223a(z2);
    }
}
