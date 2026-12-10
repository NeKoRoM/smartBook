package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class nl0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f155945a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21305b1 f155946b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22140np f155947c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC21559en f155948d;

    public nl0(@NotNull C21976l7<?> adResponse, @NotNull C21305b1 adActivityEventController, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21559en closeAppearanceController) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
        this.f155945a = adResponse;
        this.f155946b = adActivityEventController;
        this.f155947c = contentCloseListener;
        this.f155948d = closeAppearanceController;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22638vn m139189a(@NotNull yz0 nativeAdControlViewProvider, @NotNull InterfaceC22269pt debugEventsReporter, @NotNull ay1 timeProviderContainer) {
        Intrinsics.m151744j(nativeAdControlViewProvider, "nativeAdControlViewProvider");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        return new C22638vn(this.f155945a, this.f155946b, this.f155948d, this.f155947c, nativeAdControlViewProvider, debugEventsReporter, timeProviderContainer);
    }
}
