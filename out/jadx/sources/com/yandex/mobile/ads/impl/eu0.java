package com.yandex.mobile.ads.impl;

import android.view.View;
import com.monetization.ads.mediation.nativeads.MediatedNativeAd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class eu0 implements o61 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final o61 f152131a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MediatedNativeAd f152132b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final du0 f152133c;

    /* JADX INFO: renamed from: d */
    private boolean f152134d;

    public eu0(@NotNull o61 nativeAdViewRenderer, @NotNull MediatedNativeAd mediatedNativeAd, @NotNull du0 mediatedNativeRenderingTracker) {
        Intrinsics.m151744j(nativeAdViewRenderer, "nativeAdViewRenderer");
        Intrinsics.m151744j(mediatedNativeAd, "mediatedNativeAd");
        Intrinsics.m151744j(mediatedNativeRenderingTracker, "mediatedNativeRenderingTracker");
        this.f152131a = nativeAdViewRenderer;
        this.f152132b = mediatedNativeAd;
        this.f152133c = mediatedNativeRenderingTracker;
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135987a() {
        this.f152131a.mo135987a();
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135988a(@NotNull a21 nativeAdViewAdapter) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        this.f152131a.mo135988a(nativeAdViewAdapter);
        k21 k21VarM133699g = nativeAdViewAdapter.m133699g();
        View viewM133697e = nativeAdViewAdapter.m133697e();
        if (viewM133697e != null) {
            this.f152132b.unbindNativeAd(new au0(viewM133697e, k21VarM133699g));
        }
    }

    @Override // com.yandex.mobile.ads.impl.o61
    /* JADX INFO: renamed from: a */
    public final void mo135989a(@NotNull a21 nativeAdViewAdapter, @NotNull C22453sm clickListenerConfigurator) {
        Intrinsics.m151744j(nativeAdViewAdapter, "nativeAdViewAdapter");
        Intrinsics.m151744j(clickListenerConfigurator, "clickListenerConfigurator");
        this.f152131a.mo135989a(nativeAdViewAdapter, clickListenerConfigurator);
        k21 k21VarM133699g = nativeAdViewAdapter.m133699g();
        View viewM133697e = nativeAdViewAdapter.m133697e();
        if (viewM133697e != null) {
            this.f152132b.bindNativeAd(new au0(viewM133697e, k21VarM133699g));
        }
        if (nativeAdViewAdapter.m133697e() == null || this.f152134d) {
            return;
        }
        this.f152134d = true;
        this.f152133c.m135571a();
    }
}
