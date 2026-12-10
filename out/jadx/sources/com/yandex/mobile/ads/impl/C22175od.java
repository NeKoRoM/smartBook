package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od */
/* JADX INFO: loaded from: classes10.dex */
public final class C22175od {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final jj1 f156248a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22122nc f156249b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22884zc f156250c;

    public C22175od(@NotNull jj1 reporterPolicyConfigurator, @NotNull InterfaceC22122nc appAdAnalyticsActivator, @NotNull InterfaceC22884zc appMetricaAdapter) {
        Intrinsics.m151744j(reporterPolicyConfigurator, "reporterPolicyConfigurator");
        Intrinsics.m151744j(appAdAnalyticsActivator, "appAdAnalyticsActivator");
        Intrinsics.m151744j(appMetricaAdapter, "appMetricaAdapter");
        this.f156248a = reporterPolicyConfigurator;
        this.f156249b = appAdAnalyticsActivator;
        this.f156250c = appMetricaAdapter;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final hj1 m139407a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        return this.f156250c.mo141051a(context, C21915k9.m138104a(context) ? "322a737a-a0ca-44e0-bc85-649b1c7c1db6" : "478cb909-6ad1-4e12-84cc-b3629a789f93", this.f156248a, this.f156249b);
    }
}
