package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class p31 implements sz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final o01 f156582a;

    public /* synthetic */ p31(lo1 lo1Var) {
        this(lo1Var, new o01(lo1Var));
    }

    public p31(@NotNull lo1 sdkEnvironmentModule, @NotNull o01 nativeAdFactory) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeAdFactory, "nativeAdFactory");
        this.f156582a = nativeAdFactory;
    }

    @Override // com.yandex.mobile.ads.impl.sz0
    /* JADX INFO: renamed from: a */
    public final void mo133783a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull qz0 nativeAdBinderFactory, @NotNull n01 nativeAdFactoriesProvider, @NotNull a01 nativeAdControllers, @NotNull c01 nativeAdCreationListener) {
        k11 k11VarM139326a;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdBinderFactory, "nativeAdBinderFactory");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
        List<fz0> listM140599e = nativeAdBlock.m140588c().m140599e();
        if (listM140599e == null || listM140599e.isEmpty()) {
            k11VarM139326a = null;
        } else if (listM140599e.size() > 1) {
            k11VarM139326a = nativeAdBinderFactory.m140206a(context, nativeAdBlock, imageProvider, nativeAdFactoriesProvider, nativeAdControllers);
        } else {
            k11VarM139326a = this.f156582a.m139326a(context, nativeAdBlock, imageProvider, nativeAdBinderFactory, nativeAdFactoriesProvider, nativeAdControllers, listM140599e.get(0));
        }
        if (k11VarM139326a != null) {
            nativeAdCreationListener.mo133687a(k11VarM139326a);
        } else {
            nativeAdCreationListener.mo133688a(C22485t6.m141014v());
        }
    }
}
