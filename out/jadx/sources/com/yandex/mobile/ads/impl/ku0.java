package com.yandex.mobile.ads.impl;

import com.monetization.ads.mediation.nativeads.MediatedNativeAd;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ku0 implements p61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final MediatedNativeAd f154788a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final du0 f154789b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final p61 f154790c;

    @JvmOverloads
    public ku0(@NotNull MediatedNativeAd mediatedNativeAd, @NotNull du0 mediatedNativeRenderingTracker, @NotNull p61 sdkAdFactory) {
        Intrinsics.m151744j(mediatedNativeAd, "mediatedNativeAd");
        Intrinsics.m151744j(mediatedNativeRenderingTracker, "mediatedNativeRenderingTracker");
        Intrinsics.m151744j(sdkAdFactory, "sdkAdFactory");
        this.f154788a = mediatedNativeAd;
        this.f154789b = mediatedNativeRenderingTracker;
        this.f154790c = sdkAdFactory;
    }

    @Override // com.yandex.mobile.ads.impl.p61
    @NotNull
    /* JADX INFO: renamed from: a */
    public final o61 mo137579a(@NotNull fz0 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        return new eu0(this.f154790c.mo137579a(nativeAd), this.f154788a, this.f154789b);
    }
}
