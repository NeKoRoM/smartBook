package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r31 f156117a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final pz0 f156118b;

    public /* synthetic */ o01(lo1 lo1Var) {
        this(lo1Var, new r31(), new pz0(lo1Var));
    }

    public o01(@NotNull lo1 sdkEnvironmentModule, @NotNull r31 nativeGenericAdCreatorProvider, @NotNull pz0 nativeAdBinderConfigurationCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeGenericAdCreatorProvider, "nativeGenericAdCreatorProvider");
        Intrinsics.m151744j(nativeAdBinderConfigurationCreator, "nativeAdBinderConfigurationCreator");
        this.f156117a = nativeGenericAdCreatorProvider;
        this.f156118b = nativeAdBinderConfigurationCreator;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final k11 m139326a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull qz0 nativeAdBinderFactory, @NotNull n01 nativeAdFactoriesProvider, @NotNull a01 nativeAdControllers, @Nullable fz0 fz0Var) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdBinderFactory, "nativeAdBinderFactory");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        if (fz0Var == null) {
            return null;
        }
        q31 q31VarM140231a = this.f156117a.m140231a(fz0Var.m136496g());
        o61 o61VarMo137579a = nativeAdFactoriesProvider.m139009d().mo137579a(fz0Var);
        h80 h80Var = new h80();
        return q31VarM140231a.mo135459a(context, fz0Var, new g11(context, fz0Var, imageProvider, o61VarMo137579a), imageProvider, this.f156118b.m139931a(context, nativeAdBlock, nativeAdBinderFactory.m140207a(nativeAdBlock, fz0Var), o61VarMo137579a, nativeAdFactoriesProvider, h80Var, fz0Var, EnumC22231p8.f156622b), nativeAdControllers);
    }
}
