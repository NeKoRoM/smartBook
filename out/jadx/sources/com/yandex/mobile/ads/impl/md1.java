package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class md1 implements da0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21823iy<ExtendedNativeAdView> f155454a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f155455b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21947ko f155456c;

    public md1(@NotNull C22638vn adTypeSpecificBinder, @NotNull hj1 reporter, @NotNull C21947ko commonComponentsBinderProvider) {
        Intrinsics.m151744j(adTypeSpecificBinder, "adTypeSpecificBinder");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(commonComponentsBinderProvider, "commonComponentsBinderProvider");
        this.f155454a = adTypeSpecificBinder;
        this.f155455b = reporter;
        this.f155456c = commonComponentsBinderProvider;
    }

    @Override // com.yandex.mobile.ads.impl.da0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final pm0<ExtendedNativeAdView> mo135296a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C21305b1 eventController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(eventController, "eventController");
        C21563er adAssets = nativeAdPrivate.getAdAssets();
        C21947ko c21947ko = this.f155456c;
        InterfaceC21823iy<ExtendedNativeAdView> interfaceC21823iy = this.f155454a;
        hj1 hj1Var = this.f155455b;
        c21947ko.getClass();
        return new pm0<>(C21220R.layout.monetization_ads_internal_native_interstitial_portrait, new C22258po(C21947ko.m138294a(nativeAdPrivate, contentCloseListener, nativeAdEventListener, interfaceC21823iy, hj1Var), new sr0(adAssets, new wz0(), new hq0(adAssets)), new hb2(), new C22135nl(nativeAdPrivate, new jz0()), new C22010ll(context, new jz0(), new C21940kl(context))), new p91(1));
    }
}
