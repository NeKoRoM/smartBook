package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class pl0 implements InterfaceC21959ky {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f156780a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ol0 f156781b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yz0 f156782c;

    @JvmOverloads
    public pl0(@NotNull C21645g3 adConfiguration, @NotNull InterfaceC21639g1 adActivityListener, @NotNull C21442cz divConfigurationProvider, @NotNull ol0 interstitialDivKitDesignCreatorProvider, @NotNull yz0 nativeAdControlViewProviderById) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(interstitialDivKitDesignCreatorProvider, "interstitialDivKitDesignCreatorProvider");
        Intrinsics.m151744j(nativeAdControlViewProviderById, "nativeAdControlViewProviderById");
        this.f156780a = adConfiguration;
        this.f156781b = interstitialDivKitDesignCreatorProvider;
        this.f156782c = nativeAdControlViewProviderById;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21959ky
    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<da0> mo134972a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C21305b1 eventController, @NotNull InterfaceC22269pt debugEventsReporter, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull wl1 closeVerificationController, @NotNull ay1 timeProviderContainer, @NotNull InterfaceC22414rz divKitActionHandlerDelegate, @Nullable d00 d00Var, @Nullable C21586f6 c21586f6) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(eventController, "eventController");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(divKitActionHandlerDelegate, "divKitActionHandlerDelegate");
        C22638vn c22638vnM139189a = new nl0(adResponse, eventController, contentCloseListener, new da2()).m139189a(this.f156782c, debugEventsReporter, timeProviderContainer);
        tv0 tv0VarMo138625b = this.f156780a.m136573q().mo138625b();
        return CollectionsKt.m151142r0(CollectionsKt.m151106T0(CollectionsKt.m151033e(this.f156781b.m139492a(context, adResponse, nativeAdPrivate, eventController, contentCloseListener, adCompleteListener, debugEventsReporter, divKitActionHandlerDelegate, timeProviderContainer, d00Var, c21586f6)), CollectionsKt.m151045q(new md1(c22638vnM139189a, tv0VarMo138625b, new C21947ko()), new mm0(c22638vnM139189a, tv0VarMo138625b, new hk1(), new C21947ko()), new lm0(c22638vnM139189a, tv0VarMo138625b, new hk1(), new C21947ko()))));
    }
}
