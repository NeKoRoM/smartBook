package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class ft1 implements sz0 {
    @Override // com.yandex.mobile.ads.impl.sz0
    /* JADX INFO: renamed from: a */
    public final void mo133783a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull hf0 imageProvider, @NotNull qz0 nativeAdBinderFactory, @NotNull n01 nativeAdFactoriesProvider, @NotNull a01 nativeAdControllers, @NotNull c01 nativeAdCreationListener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeAdBinderFactory, "nativeAdBinderFactory");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(nativeAdCreationListener, "nativeAdCreationListener");
        nativeAdCreationListener.mo133686a(nativeAdBinderFactory.m140206a(context, nativeAdBlock, imageProvider, nativeAdFactoriesProvider, nativeAdControllers));
    }
}
