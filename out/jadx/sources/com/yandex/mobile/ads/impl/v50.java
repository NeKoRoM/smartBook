package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class v50 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final te1 f159752a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f159753b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22471sz f159754c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final sm0<ExtendedNativeAdView> f159755d;

    public v50(@NotNull te1 divKitDesign, @NotNull C21645g3 adConfiguration, @NotNull C22471sz divKitAdBinderFactory, @NotNull sm0<ExtendedNativeAdView> layoutDesignFactory) {
        Intrinsics.m151744j(divKitDesign, "divKitDesign");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(divKitAdBinderFactory, "divKitAdBinderFactory");
        Intrinsics.m151744j(layoutDesignFactory, "layoutDesignFactory");
        this.f159752a = divKitDesign;
        this.f159753b = adConfiguration;
        this.f159754c = divKitAdBinderFactory;
        this.f159755d = layoutDesignFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m141909a() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final pm0 m141911a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull ht1 nativeAdPrivate, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull s62 videoEventController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        C22077mm c22077mm = new C22077mm();
        InterfaceC22140np interfaceC22140np = new InterfaceC22140np() { // from class: com.yandex.mobile.ads.impl.dv2
            @Override // com.yandex.mobile.ads.impl.InterfaceC22140np
            /* JADX INFO: renamed from: f */
            public final void mo135197f() {
                v50.m141909a();
            }
        };
        C21796ih c21796ih = new C21796ih();
        tv0 tv0VarMo138625b = this.f159753b.m136573q().mo138625b();
        this.f159754c.getClass();
        C22258po designComponentBinder = new C22258po(new l60(this.f159752a, new C22345qz(context, this.f159753b, adResponse, c22077mm, interfaceC22140np, c21796ih), tv0VarMo138625b), C22471sz.m140897a(nativeAdPrivate, interfaceC22140np, nativeAdEventListener, c22077mm, tv0VarMo138625b), new w21(nativeAdPrivate.mo135214b(), videoEventController));
        g00 designConstraint = new g00(adResponse);
        sm0<ExtendedNativeAdView> sm0Var = this.f159755d;
        int i3 = C21220R.layout.monetization_ads_internal_divkit;
        sm0Var.getClass();
        Intrinsics.m151744j(ExtendedNativeAdView.class, "layoutViewClass");
        Intrinsics.m151744j(designComponentBinder, "designComponentBinder");
        Intrinsics.m151744j(designConstraint, "designConstraint");
        return new pm0(i3, designComponentBinder, designConstraint);
    }
}
