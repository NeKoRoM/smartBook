package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class aa0 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k11 f149845a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f149846b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21624fr f149847c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f149848d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21732hf f149849e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final jz0 f149850f;

    public aa0(@NotNull k11 nativeAd, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull hj1 reporter, @NotNull C21732hf assetsNativeAdViewProviderCreator, @NotNull jz0 nativeAdAssetViewProviderById) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(assetsNativeAdViewProviderCreator, "assetsNativeAdViewProviderCreator");
        Intrinsics.m151744j(nativeAdAssetViewProviderById, "nativeAdAssetViewProviderById");
        this.f149845a = nativeAd;
        this.f149846b = contentCloseListener;
        this.f149847c = nativeAdEventListener;
        this.f149848d = reporter;
        this.f149849e = assetsNativeAdViewProviderCreator;
        this.f149850f = nativeAdAssetViewProviderById;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView nativeAdView = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        try {
            this.f149845a.mo135215b(this.f149849e.m136986a(nativeAdView, this.f149850f));
            this.f149845a.mo135211a(this.f149847c);
        } catch (y01 e3) {
            this.f149846b.mo135197f();
            this.f149848d.reportError("Failed to bind DivKit Fullscreen Native Ad", e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f149845a.mo135211a((InterfaceC21624fr) null);
    }
}
