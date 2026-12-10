package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.fullscreen.template.view.ExtendedViewContainer;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gq0<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wz0 f152891a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hq0 f152892b;

    @JvmOverloads
    public gq0(@NotNull C21563er nativeAdAssets, @NotNull wz0 nativeAdContainerViewProvider, @NotNull hq0 mediaAspectRatioProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(nativeAdContainerViewProvider, "nativeAdContainerViewProvider");
        Intrinsics.m151744j(mediaAspectRatioProvider, "mediaAspectRatioProvider");
        this.f152891a = nativeAdContainerViewProvider;
        this.f152892b = mediaAspectRatioProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f152891a.getClass();
        Intrinsics.m151744j(container, "container");
        ExtendedViewContainer extendedViewContainer = (ExtendedViewContainer) container.findViewById(C21220R.id.media_container);
        Float fM137088a = this.f152892b.m137088a();
        if (extendedViewContainer == null || fM137088a == null) {
            return;
        }
        extendedViewContainer.setMeasureSpecProvider(new eg1(fM137088a.floatValue(), new bq0.C21359a()));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
