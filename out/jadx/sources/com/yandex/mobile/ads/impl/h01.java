package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h01 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k11 f153044a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f153045b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21624fr f153046c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22077mm f153047d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hj1 f153048e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final iz0 f153049f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21732hf f153050g;

    public h01(@NotNull k11 nativeAd, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C22077mm clickConnector, @NotNull hj1 reporter, @NotNull iz0 nativeAdAssetViewProvider, @NotNull l11 divKitDesignAssetNamesProvider, @NotNull C21732hf assetsNativeAdViewProviderCreator) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        Intrinsics.m151744j(divKitDesignAssetNamesProvider, "divKitDesignAssetNamesProvider");
        Intrinsics.m151744j(assetsNativeAdViewProviderCreator, "assetsNativeAdViewProviderCreator");
        this.f153044a = nativeAd;
        this.f153045b = contentCloseListener;
        this.f153046c = nativeAdEventListener;
        this.f153047d = clickConnector;
        this.f153048e = reporter;
        this.f153049f = nativeAdAssetViewProvider;
        this.f153050g = assetsNativeAdViewProviderCreator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView nativeAdView = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        try {
            this.f153044a.mo135216b(this.f153050g.m136986a(nativeAdView, this.f153049f), this.f153047d);
            this.f153044a.mo135211a(this.f153046c);
        } catch (y01 e3) {
            this.f153045b.mo135197f();
            this.f153048e.reportError("Failed to bind DivKit Native Ad", e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f153044a.mo135211a((InterfaceC21624fr) null);
    }
}
