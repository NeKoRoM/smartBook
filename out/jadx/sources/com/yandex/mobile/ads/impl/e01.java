package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class e01 implements q31 {
    @Override // com.yandex.mobile.ads.impl.q31
    @NotNull
    /* JADX INFO: renamed from: a */
    public final k11 mo135459a(@NotNull Context context, @NotNull fz0 nativeAd, @NotNull g11 nativeAdManager, @NotNull hf0 imageProvider, @NotNull C21612fj binderConfiguration, @NotNull a01 nativeAdControllers) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(nativeAdManager, "nativeAdManager");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(binderConfiguration, "binderConfiguration");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        return new oz0(context, nativeAd, nativeAdManager, imageProvider, binderConfiguration, nativeAdControllers);
    }
}
