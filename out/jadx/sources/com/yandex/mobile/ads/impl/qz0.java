package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class qz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dz1 f157518a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final s31 f157519b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final et1 f157520c;

    public /* synthetic */ qz0(lo1 lo1Var) {
        this(lo1Var, new dz1(), new s31(lo1Var), new et1(lo1Var));
    }

    @JvmOverloads
    public qz0(@NotNull lo1 sdkEnvironmentModule, @NotNull dz1 trackingDataCreator, @NotNull s31 nativeGenericAdsCreator, @NotNull et1 sliderAdBinderConfigurationCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(trackingDataCreator, "trackingDataCreator");
        Intrinsics.m151744j(nativeGenericAdsCreator, "nativeGenericAdsCreator");
        Intrinsics.m151744j(sliderAdBinderConfigurationCreator, "sliderAdBinderConfigurationCreator");
        this.f157518a = trackingDataCreator;
        this.f157519b = nativeGenericAdsCreator;
        this.f157520c = sliderAdBinderConfigurationCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final e31 m140206a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull n01 nativeAdFactoriesProvider, @NotNull a01 nativeAdControllers) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        h80 h80Var = new h80();
        d31 d31Var = new d31(this.f157519b.m140608a(context, nativeAdBlock, imageProvider, nativeAdFactoriesProvider, h80Var, nativeAdControllers));
        return new e31(context, d31Var, imageProvider, this.f157520c.m135985a(context, nativeAdBlock, d31Var, nativeAdFactoriesProvider, h80Var), nativeAdControllers);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final q61 m140207a(@NotNull rz0 nativeAdBlock, @NotNull fz0 nativeAd) {
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(nativeAd, "nativeAd");
        dz1 dz1Var = this.f157518a;
        List<kr1> listM136497h = nativeAd.m136497h();
        List<kr1> listM140603i = nativeAdBlock.m140588c().m140603i();
        dz1Var.getClass();
        ArrayList arrayListM135619a = dz1.m135619a(listM136497h, listM140603i);
        dz1 dz1Var2 = this.f157518a;
        List<String> listM136495f = nativeAd.m136495f();
        List<String> listM140601g = nativeAdBlock.m140588c().m140601g();
        dz1Var2.getClass();
        return new q61(nativeAd.m136491b(), arrayListM135619a, dz1.m135619a(listM136495f, listM140601g), nativeAd.m136489a(), nativeAd.m136492c());
    }
}
