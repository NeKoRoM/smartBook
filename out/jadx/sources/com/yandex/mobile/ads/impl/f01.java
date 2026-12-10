package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class f01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f152223a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final a01 f152224b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final qz0 f152225c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final tz0 f152226d;

    public /* synthetic */ f01(C21645g3 c21645g3, lo1 lo1Var, a01 a01Var) {
        this(c21645g3, lo1Var, a01Var, new qz0(lo1Var), new tz0(lo1Var));
    }

    public f01(@NotNull C21645g3 adConfiguration, @NotNull lo1 sdkEnvironmentModule, @NotNull a01 nativeAdControllers, @NotNull qz0 nativeAdBinderFactory, @NotNull tz0 nativeAdBlockCreatorProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(nativeAdBinderFactory, "nativeAdBinderFactory");
        Intrinsics.m151744j(nativeAdBlockCreatorProvider, "nativeAdBlockCreatorProvider");
        this.f152223a = adConfiguration;
        this.f152224b = nativeAdControllers;
        this.f152225c = nativeAdBinderFactory;
        this.f152226d = nativeAdBlockCreatorProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m136042a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull n01 nativeAdFactoriesProvider, @NotNull c01 nativeAdCreationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
        sz0 sz0VarM141257a = this.f152226d.m141257a(this.f152223a.m136572p());
        if (sz0VarM141257a != null) {
            sz0VarM141257a.mo133783a(context, nativeAdBlock, imageProvider, this.f152225c, nativeAdFactoriesProvider, this.f152224b, nativeAdCreationListener);
        } else {
            nativeAdCreationListener.mo133688a(C22485t6.m141014v());
        }
    }
}
