package com.yandex.mobile.ads.impl;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final q31 f157548a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final q31 f157549b;

    public /* synthetic */ r31() {
        this(new e01(), new dg1());
    }

    public r31(@NotNull q31 nativeAdCreator, @NotNull q31 promoAdCreator) {
        Intrinsics.m151744j(nativeAdCreator, "nativeAdCreator");
        Intrinsics.m151744j(promoAdCreator, "promoAdCreator");
        this.f157548a = nativeAdCreator;
        this.f157549b = promoAdCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final q31 m140231a(@NotNull tk1 responseNativeType) {
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        int iOrdinal = responseNativeType.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            return this.f157548a;
        }
        if (iOrdinal == 3) {
            return this.f157549b;
        }
        throw new NoWhenBranchMatchedException();
    }
}
