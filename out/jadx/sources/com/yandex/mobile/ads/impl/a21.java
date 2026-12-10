package com.yandex.mobile.ads.impl;

import android.view.View;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class a21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hf0 f149692a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22567um f149693b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final k21 f149694c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Map<String, InterfaceC22126ne<?>> f149695d;

    public /* synthetic */ a21(l21 l21Var, C21645g3 c21645g3, hf0 hf0Var, dg0 dg0Var, InterfaceC22567um interfaceC22567um, n01 n01Var, C22827ye c22827ye, c41 c41Var, n31 n31Var, q61 q61Var, a01 a01Var, ws0 ws0Var, er1 er1Var) {
        k21 k21VarM138369a = l21Var.m138369a();
        nb2 nb2Var = new nb2(k21VarM138369a);
        qs0 qs0Var = new qs0(c22827ye, c21645g3, dg0Var, n01Var.m139008c(), a01Var, ws0Var, nb2Var, er1Var);
        this(l21Var, c21645g3, hf0Var, dg0Var, interfaceC22567um, n01Var, c22827ye, c41Var, n31Var, q61Var, a01Var, ws0Var, k21VarM138369a, nb2Var, qs0Var, new C22239pe(k21VarM138369a, hf0Var, qs0Var, c41Var, n31Var, q61Var, c21645g3.m136573q().mo138625b()).m139777a());
    }

    public a21(@NotNull l21 nativeAdWeakViewHolder, @NotNull C21645g3 adConfiguration, @NotNull hf0 imageProvider, @NotNull dg0 impressionEventsObservable, @NotNull InterfaceC22567um onClickListenerFactory, @NotNull n01 nativeAdFactoriesProvider, @NotNull C22827ye assetValueProvider, @NotNull c41 nativeMediaContent, @NotNull n31 nativeForcePauseObserver, @NotNull q61 nativeVisualBlock, @NotNull a01 nativeAdControllers, @NotNull ws0 mediaViewRenderController, @NotNull k21 weakViewProvider, @NotNull nb2 mediaControlsProvider, @NotNull qs0 mediaViewAdapterCreator, @NotNull Map assetAdapters) {
        Intrinsics.m151744j(nativeAdWeakViewHolder, "nativeAdWeakViewHolder");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(impressionEventsObservable, "impressionEventsObservable");
        Intrinsics.m151744j(onClickListenerFactory, "onClickListenerFactory");
        Intrinsics.m151744j(nativeAdFactoriesProvider, "nativeAdFactoriesProvider");
        Intrinsics.m151744j(assetValueProvider, "assetValueProvider");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(nativeForcePauseObserver, "nativeForcePauseObserver");
        Intrinsics.m151744j(nativeVisualBlock, "nativeVisualBlock");
        Intrinsics.m151744j(nativeAdControllers, "nativeAdControllers");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(weakViewProvider, "weakViewProvider");
        Intrinsics.m151744j(mediaControlsProvider, "mediaControlsProvider");
        Intrinsics.m151744j(mediaViewAdapterCreator, "mediaViewAdapterCreator");
        Intrinsics.m151744j(assetAdapters, "assetAdapters");
        this.f149692a = imageProvider;
        this.f149693b = onClickListenerFactory;
        this.f149694c = weakViewProvider;
        this.f149695d = assetAdapters;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InterfaceC22126ne<?> m133692a(@Nullable C22061me<?> c22061me) {
        if (c22061me != null) {
            return this.f149695d.get(c22061me.m138845b());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m133693a() {
        for (InterfaceC22126ne<?> interfaceC22126ne : this.f149695d.values()) {
            if (interfaceC22126ne != null) {
                interfaceC22126ne.mo137570a();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m133694b() {
        for (InterfaceC22126ne<?> interfaceC22126ne : this.f149695d.values()) {
            if (interfaceC22126ne != null) {
                interfaceC22126ne.destroy();
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, InterfaceC22126ne<?>> m133695c() {
        return this.f149695d;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final hf0 m133696d() {
        return this.f149692a;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final View m133697e() {
        return this.f149694c.m137902d();
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final InterfaceC22567um m133698f() {
        return this.f149693b;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final k21 m133699g() {
        return this.f149694c;
    }
}
