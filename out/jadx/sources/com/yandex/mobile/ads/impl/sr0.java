package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import com.monetization.ads.fullscreen.template.view.ExtendedViewContainer;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class sr0<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wz0 f158435a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hq0 f158436b;

    public sr0(@NotNull C21563er nativeAdAssets, @NotNull wz0 nativeAdContainerViewProvider, @NotNull hq0 mediaAspectRatioProvider) {
        Intrinsics.m151744j(nativeAdAssets, "nativeAdAssets");
        Intrinsics.m151744j(nativeAdContainerViewProvider, "nativeAdContainerViewProvider");
        Intrinsics.m151744j(mediaAspectRatioProvider, "mediaAspectRatioProvider");
        this.f158435a = nativeAdContainerViewProvider;
        this.f158436b = mediaAspectRatioProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V view) {
        Intrinsics.m151744j(view, "container");
        this.f158435a.getClass();
        Intrinsics.m151744j(view, "container");
        ExtendedViewContainer extendedViewContainer = (ExtendedViewContainer) view.findViewById(C21220R.id.media_container);
        Float fM137088a = this.f158436b.m137088a();
        if (extendedViewContainer == null || fM137088a == null) {
            return;
        }
        eg1 eg1Var = new eg1(Math.min(Math.max(fM137088a.floatValue(), 1.0f), 1.7777778f), new bq0.C21359a());
        Intrinsics.m151744j(view, "view");
        Context applicationContext = view.getContext().getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        extendedViewContainer.setMeasureSpecProvider(new C22510to(eg1Var, new zp0(view, 0.5f, applicationContext)));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
