package com.yandex.mobile.ads.impl;

import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class gt1 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ht1 f152945a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22140np f152946b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21624fr f152947c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22077mm f152948d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final hj1 f152949e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final iz0 f152950f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21732hf f152951g;

    public gt1(@NotNull ht1 sliderAd, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C22077mm clickConnector, @NotNull hj1 reporter, @NotNull iz0 nativeAdAssetViewProvider, @NotNull l11 divKitDesignAssetNamesProvider, @NotNull C21732hf assetsNativeAdViewProviderCreator) {
        Intrinsics.m151744j(sliderAd, "sliderAd");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdAssetViewProvider, "nativeAdAssetViewProvider");
        Intrinsics.m151744j(divKitDesignAssetNamesProvider, "divKitDesignAssetNamesProvider");
        Intrinsics.m151744j(assetsNativeAdViewProviderCreator, "assetsNativeAdViewProviderCreator");
        this.f152945a = sliderAd;
        this.f152946b = contentCloseListener;
        this.f152947c = nativeAdEventListener;
        this.f152948d = clickConnector;
        this.f152949e = reporter;
        this.f152950f = nativeAdAssetViewProvider;
        this.f152951g = assetsNativeAdViewProviderCreator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView nativeAdView = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(nativeAdView, "nativeAdView");
        try {
            this.f152945a.mo135678a(this.f152951g.m136986a(nativeAdView, this.f152950f), this.f152948d);
            hw1 hw1Var = new hw1(this.f152947c);
            Iterator it = this.f152945a.mo135680d().iterator();
            while (it.hasNext()) {
                ((k11) it.next()).mo135211a(hw1Var);
            }
            this.f152945a.mo135679b(this.f152947c);
        } catch (y01 e3) {
            this.f152946b.mo135197f();
            this.f152949e.reportError("Failed to bind DivKit Slider Ad", e3);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f152945a.mo135679b((InterfaceC21624fr) null);
        Iterator it = this.f152945a.mo135680d().iterator();
        while (it.hasNext()) {
            ((k11) it.next()).mo135211a((InterfaceC21624fr) null);
        }
    }
}
