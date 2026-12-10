package com.yandex.mobile.ads.impl;

import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.q1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C22285q1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k11 f157046a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f157047b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21624fr f157048c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final iz0 f157049d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21732hf f157050e;

    public /* synthetic */ C22285q1(k11 k11Var, InterfaceC22140np interfaceC22140np, InterfaceC21624fr interfaceC21624fr) {
        this(k11Var, interfaceC22140np, interfaceC21624fr, new kz0(), new C21732hf());
    }

    public C22285q1(@NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr adEventListener, @NotNull iz0 nativeAdAssetViewProvider, @NotNull C21732hf assetsNativeAdViewProviderCreator) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(adEventListener, "adEventListener");
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        Intrinsics.m151744j(assetsNativeAdViewProviderCreator, "assetsNativeAdViewProviderCreator");
        this.f157046a = nativeAdPrivate;
        this.f157047b = contentCloseListener;
        this.f157048c = adEventListener;
        this.f157049d = nativeAdAssetViewProvider;
        this.f157050e = assetsNativeAdViewProviderCreator;
    }

    /* JADX INFO: renamed from: a */
    public final void m139935a() {
        k11 k11Var = this.f157046a;
        if (k11Var instanceof ht1) {
            ((ht1) k11Var).mo135679b((InterfaceC21624fr) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m139936a(@NotNull ExtendedNativeAdView nativeAdView) {
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        try {
            if (this.f157046a instanceof ht1) {
                ((ht1) this.f157046a).mo135677a(this.f157050e.m136986a(nativeAdView, this.f157049d));
                ((ht1) this.f157046a).mo135679b(this.f157048c);
            }
            return true;
        } catch (y01 unused) {
            this.f157047b.mo135197f();
            return false;
        }
    }
}
