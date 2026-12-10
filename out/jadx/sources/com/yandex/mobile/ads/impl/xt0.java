package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.CustomizableMediaView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class xt0 implements rs0 {
    @Override // com.yandex.mobile.ads.impl.rs0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ps0 mo136267a(@NotNull CustomizableMediaView mediaView, @NotNull C21645g3 adConfiguration, @NotNull hf0 imageProvider, @NotNull jr0 controlsProvider, @NotNull dg0 impressionEventsObservable, @NotNull c41 nativeMediaContent, @NotNull n31 nativeForcePauseObserver, @NotNull a01 nativeAdControllers, @NotNull ws0 mediaViewRenderController, @Nullable er1 er1Var, @Nullable ms0 ms0Var) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(controlsProvider, "controlsProvider");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        mediaView.removeAllViews();
        return new wt0(mediaView, mediaViewRenderController);
    }
}
