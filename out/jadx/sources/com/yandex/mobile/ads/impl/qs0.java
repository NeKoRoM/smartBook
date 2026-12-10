package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class qs0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22827ye f157421a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f157422b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final dg0 f157423c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final rs0 f157424d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final a01 f157425e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ws0 f157426f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final jr0 f157427g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private final er1 f157428h;

    public qs0(@NotNull C22827ye assetValueProvider, @NotNull C21645g3 adConfiguration, @NotNull dg0 impressionEventsObservable, @Nullable rs0 rs0Var, @NotNull a01 nativeAdControllers, @NotNull ws0 mediaViewRenderController, @NotNull nb2 controlsProvider, @Nullable er1 er1Var) {
        Intrinsics.m151744j(assetValueProvider, "assetValueProvider");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(controlsProvider, "controlsProvider");
        this.f157421a = assetValueProvider;
        this.f157422b = adConfiguration;
        this.f157423c = impressionEventsObservable;
        this.f157424d = rs0Var;
        this.f157425e = nativeAdControllers;
        this.f157426f = mediaViewRenderController;
        this.f157427g = controlsProvider;
        this.f157428h = er1Var;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final ps0 m140140a(@NotNull CustomizableMediaView mediaView, @NotNull hf0 imageProvider, @NotNull c41 nativeMediaContent, @NotNull n31 nativeForcePauseObserver) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        ms0 ms0VarM143183a = this.f157421a.m143183a();
        rs0 rs0Var = this.f157424d;
        if (rs0Var != null) {
            return rs0Var.mo136267a(mediaView, this.f157422b, imageProvider, this.f157427g, this.f157423c, nativeMediaContent, nativeForcePauseObserver, this.f157425e, this.f157426f, this.f157428h, ms0VarM143183a);
        }
        return null;
    }
}
