package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class pz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f157026a;

    public pz0(@NotNull lo1 mSdkEnvironmentModule) {
        Intrinsics.m151744j(mSdkEnvironmentModule, "mSdkEnvironmentModule");
        this.f157026a = mSdkEnvironmentModule;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21612fj m139931a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull q61 nativeVisualBlock, @NotNull o61 viewRenderer, @NotNull n01 nativeAdFactoriesProvider, @NotNull h80 noticeForceTrackingController, @NotNull fz0 nativeAd, @NotNull EnumC22231p8 adStructureType) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(nativeVisualBlock, "nativeVisualBlock");
        Intrinsics.m151744j(viewRenderer, "viewRenderer");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(noticeForceTrackingController, "noticeForceTrackingController");
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(adStructureType, "adStructureType");
        int i3 = q21.f157069c;
        q21 q21VarM139941a = q21.C22287a.m139941a();
        nz0 nz0Var = new nz0(nativeVisualBlock.m139975b(), q21VarM139941a);
        return new C21612fj(nativeAdBlock, new z11(context, nz0Var, nativeAdBlock.m140587b()), nativeVisualBlock, viewRenderer, nativeAdFactoriesProvider, new C21452d5(noticeForceTrackingController), new g21(context, nz0Var, q21VarM139941a), this.f157026a, nativeAd, adStructureType);
    }
}
