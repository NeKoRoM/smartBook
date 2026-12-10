package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.fullscreen.template.view.ExtendedViewContainer;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class gr0<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21563er f152903a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wz0 f152904b;

    @JvmOverloads
    public gr0(@NotNull C21563er nativeAdAssets, @NotNull wz0 nativeAdContainerViewProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(nativeAdContainerViewProvider, "nativeAdContainerViewProvider");
        this.f152903a = nativeAdAssets;
        this.f152904b = nativeAdContainerViewProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        this.f152904b.getClass();
        Intrinsics.m151744j(container, "container");
        ExtendedViewContainer extendedViewContainer = (ExtendedViewContainer) container.findViewById(C21220R.id.media_container);
        if (extendedViewContainer != null && this.f152903a.m135895h() == null && this.f152903a.m135896i() == null) {
            extendedViewContainer.setVisibility(8);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
