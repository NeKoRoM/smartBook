package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class vn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wn1 f160022a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ao1 f160023b;

    public vn1(@NotNull jj1 reporterPolicyConfigurator, @NotNull wn1 sdkConfigurationChangeListener, @NotNull ao1 sdkConfigurationProvider) {
        Intrinsics.m151744j(reporterPolicyConfigurator, "reporterPolicyConfigurator");
        Intrinsics.m151744j(sdkConfigurationChangeListener, "sdkConfigurationChangeListener");
        Intrinsics.m151744j(sdkConfigurationProvider, "sdkConfigurationProvider");
        this.f160022a = sdkConfigurationChangeListener;
        this.f160023b = sdkConfigurationProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m142102a() {
        this.f160023b.m134063a(this.f160022a);
    }
}
