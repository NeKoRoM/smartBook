package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class wn1 implements jo1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final hj1 f160591a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jj1 f160592b;

    public wn1(@Nullable tv0 tv0Var, @NotNull jj1 reporterPolicyConfigurator) {
        Intrinsics.m151744j(reporterPolicyConfigurator, "reporterPolicyConfigurator");
        this.f160591a = tv0Var;
        this.f160592b = reporterPolicyConfigurator;
    }

    @Override // com.yandex.mobile.ads.impl.jo1
    /* JADX INFO: renamed from: a */
    public final void mo137814a(@NotNull Context context, @NotNull un1 sdkConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        hj1 hj1Var = this.f160591a;
        if (hj1Var != null) {
            hj1Var.mo137042a(this.f160592b.m137790a(context));
        }
    }
}
