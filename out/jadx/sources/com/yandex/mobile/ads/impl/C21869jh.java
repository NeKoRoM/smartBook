package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.div2.DivData;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jh */
/* JADX INFO: loaded from: classes3.dex */
public final class C21869jh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final DivData f154206a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f154207b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22471sz f154208c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21378bz f154209d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final sm0<ExtendedNativeAdView> f154210e;

    public C21869jh(@NotNull DivData divData, @NotNull C21645g3 adConfiguration, @NotNull C21442cz divConfigurationProvider, @NotNull C22471sz divKitAdBinderFactory, @NotNull C21378bz divConfigurationCreator, @NotNull sm0<ExtendedNativeAdView> layoutDesignFactory) {
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(divKitAdBinderFactory, "divKitAdBinderFactory");
        Intrinsics.m151744j(divConfigurationCreator, "divConfigurationCreator");
        Intrinsics.m151744j(layoutDesignFactory, "layoutDesignFactory");
        this.f154206a = divData;
        this.f154207b = adConfiguration;
        this.f154208c = divKitAdBinderFactory;
        this.f154209d = divConfigurationCreator;
        this.f154210e = layoutDesignFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m137778a() {
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final pm0 m137780a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull k11 nativeAdPrivate, @NotNull v21 nativeAdEventListener, @NotNull s62 videoEventController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        C22077mm c22077mm = new C22077mm();
        InterfaceC22140np interfaceC22140np = new InterfaceC22140np() { // from class: com.yandex.mobile.ads.impl.dm2
            @Override // com.yandex.mobile.ads.impl.InterfaceC22140np
            /* JADX INFO: renamed from: f */
            public final void mo135197f() {
                C21869jh.m137778a();
            }
        };
        C21796ih c21796ih = new C21796ih();
        tv0 tv0VarMo138625b = this.f154207b.m136573q().mo138625b();
        this.f154208c.getClass();
        C22258po designComponentBinder = new C22258po(new a00(this.f154206a, new C22345qz(context, this.f154207b, adResponse, c22077mm, interfaceC22140np, c21796ih), this.f154209d.m134653a(context, this.f154206a, nativeAdPrivate), tv0VarMo138625b), C22471sz.m140897a(nativeAdPrivate, interfaceC22140np, nativeAdEventListener, c22077mm, tv0VarMo138625b), new w21(nativeAdPrivate.mo135214b(), videoEventController));
        g00 designConstraint = new g00(adResponse);
        sm0<ExtendedNativeAdView> sm0Var = this.f154210e;
        int i3 = C21220R.layout.monetization_ads_internal_divkit;
        sm0Var.getClass();
        Intrinsics.m151744j(ExtendedNativeAdView.class, "layoutViewClass");
        Intrinsics.m151744j(designComponentBinder, "designComponentBinder");
        Intrinsics.m151744j(designConstraint, "designConstraint");
        return new pm0(i3, designComponentBinder, designConstraint);
    }
}
