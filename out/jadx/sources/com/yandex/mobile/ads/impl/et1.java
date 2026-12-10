package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class et1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final lo1 f152124a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21395c9 f152125b;

    public /* synthetic */ et1(lo1 lo1Var) {
        this(lo1Var, new C21395c9());
    }

    @JvmOverloads
    public et1(@NotNull lo1 sdkEnvironmentModule, @NotNull C21395c9 adUnitNativeVisualBlockCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(adUnitNativeVisualBlockCreator, "adUnitNativeVisualBlockCreator");
        this.f152124a = sdkEnvironmentModule;
        this.f152125b = adUnitNativeVisualBlockCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21612fj m135985a(@NotNull Context context, @NotNull rz0 nativeAdBlock, @NotNull d31 nativeCompositeAd, @NotNull n01 nativeAdFactoriesProvider, @NotNull h80 noticeForceTrackingController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(nativeAdBlock, "nativeAdBlock");
        Intrinsics.m151744j(nativeCompositeAd, "nativeCompositeAd");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(noticeForceTrackingController, "noticeForceTrackingController");
        q61 q61VarM134746a = this.f152125b.m134746a(nativeAdBlock);
        int i3 = q21.f157069c;
        q21 q21VarM139941a = q21.C22287a.m139941a();
        dt1 dt1Var = new dt1(q61VarM134746a.m139975b(), q21VarM139941a);
        int i4 = wp1.f160607l;
        return new C21612fj(nativeAdBlock, new it1(context, nativeCompositeAd, dt1Var, wp1.C22708a.m142505a(), nativeAdBlock.m140587b()), q61VarM134746a, new jt1(q61VarM134746a.m139975b()), nativeAdFactoriesProvider, new C21317b9(noticeForceTrackingController), new g21(context, dt1Var, q21VarM139941a), this.f152124a, null, EnumC22231p8.f156623c);
    }
}
