package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div2.DivData;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h00 implements da0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final DivData f153037a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21645g3 f153038b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21823iy<ExtendedNativeAdView> f153039c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC21639g1 f153040d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final InterfaceC22414rz f153041e;

    /* JADX INFO: renamed from: f */
    private final int f153042f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C21378bz f153043g;

    public /* synthetic */ h00(DivData divData, C21645g3 c21645g3, C22258po c22258po, InterfaceC21639g1 interfaceC21639g1, InterfaceC22414rz interfaceC22414rz, int i3, C21442cz c21442cz) {
        this(divData, c21645g3, c22258po, interfaceC21639g1, interfaceC22414rz, i3, c21442cz, new C21378bz(c21442cz, c21645g3.m136573q().mo138625b()));
    }

    public h00(@NotNull DivData divData, @NotNull C21645g3 adConfiguration, @NotNull C22258po adTypeSpecificBinder, @NotNull InterfaceC21639g1 adActivityListener, @NotNull InterfaceC22414rz divKitActionHandlerDelegate, int i3, @NotNull C21442cz divConfigurationProvider, @NotNull C21378bz divConfigurationCreator) {
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adTypeSpecificBinder, "adTypeSpecificBinder");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(divKitActionHandlerDelegate, "divKitActionHandlerDelegate");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(divConfigurationCreator, "divConfigurationCreator");
        this.f153037a = divData;
        this.f153038b = adConfiguration;
        this.f153039c = adTypeSpecificBinder;
        this.f153040d = adActivityListener;
        this.f153041e = divKitActionHandlerDelegate;
        this.f153042f = i3;
        this.f153043g = divConfigurationCreator;
    }

    @Override // com.yandex.mobile.ads.impl.da0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final pm0<ExtendedNativeAdView> mo135296a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C21305b1 eventController) {
        InterfaceC21823iy h01Var;
        C22077mm c22077mm;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(eventController, "eventController");
        C22077mm clickConnector = new C22077mm();
        DivConfiguration divConfigurationM134653a = this.f153043g.m134653a(context, this.f153037a, nativeAdPrivate);
        C22345qz c22345qz = new C22345qz(context, this.f153038b, adResponse, clickConnector, contentCloseListener, this.f153041e);
        tv0 reporter = this.f153038b.m136573q().mo138625b();
        a00 a00Var = new a00(this.f153037a, c22345qz, divConfigurationM134653a, reporter);
        dk1 dk1Var = new dk1(this.f153040d, this.f153042f);
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(clickConnector, "clickConnector");
        Intrinsics.m151744j(reporter, "reporter");
        if (nativeAdPrivate instanceof ht1) {
            ht1 ht1Var = (ht1) nativeAdPrivate;
            h01Var = new gt1(ht1Var, contentCloseListener, nativeAdEventListener, clickConnector, reporter, new kz0(), new l11(), new C21732hf(l11.m138361b(ht1Var)));
            c22077mm = clickConnector;
        } else {
            c22077mm = clickConnector;
            h01Var = new h01(nativeAdPrivate, contentCloseListener, nativeAdEventListener, c22077mm, reporter, new kz0(), new l11(), new C21732hf(l11.m138359a(nativeAdPrivate)));
        }
        return new pm0<>(C21220R.layout.monetization_ads_internal_divkit, new C22258po(dk1Var, a00Var, new z90(nativeAdPrivate, contentCloseListener, nativeAdEventListener, c22077mm, reporter, h01Var), this.f153039c), new g00(adResponse));
    }
}
