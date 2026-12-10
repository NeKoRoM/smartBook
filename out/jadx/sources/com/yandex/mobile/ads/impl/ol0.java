package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class ol0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f156365a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21639g1 f156366b;

    /* JADX INFO: renamed from: c */
    private final int f156367c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21442cz f156368d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final k00 f156369e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final InterfaceC21559en f156370f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final xz0 f156371g;

    public /* synthetic */ ol0(C21645g3 c21645g3, InterfaceC21639g1 interfaceC21639g1, int i3, C21442cz c21442cz) {
        this(c21645g3, interfaceC21639g1, i3, c21442cz, new k00(), new da2(), new zz0());
    }

    @JvmOverloads
    public ol0(@NotNull C21645g3 adConfiguration, @NotNull InterfaceC21639g1 adActivityListener, int i3, @NotNull C21442cz divConfigurationProvider, @NotNull k00 divKitIntegrationValidator, @NotNull InterfaceC21559en closeAppearanceController, @NotNull xz0 nativeAdControlViewProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(divKitIntegrationValidator, "divKitIntegrationValidator");
        Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
        Intrinsics.m151744j(nativeAdControlViewProvider, "nativeAdControlViewProvider");
        this.f156365a = adConfiguration;
        this.f156366b = adActivityListener;
        this.f156367c = i3;
        this.f156368d = divConfigurationProvider;
        this.f156369e = divKitIntegrationValidator;
        this.f156370f = closeAppearanceController;
        this.f156371g = nativeAdControlViewProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final h00 m139492a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull k11 nativeAdPrivate, @NotNull C21305b1 adActivityEventController, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull InterfaceC22269pt debugEventsReporter, @NotNull InterfaceC22414rz divKitActionHandlerDelegate, @NotNull ay1 timeProviderContainer, @Nullable d00 d00Var, @Nullable C21586f6 c21586f6) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Intrinsics.m151744j(divKitActionHandlerDelegate, "divKitActionHandlerDelegate");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        try {
            this.f156369e.getClass();
            if (!k00.m137888a(context) || d00Var == null) {
                return null;
            }
            return new h00(d00Var.m135174b(), this.f156365a, new C22258po(new C22638vn(adResponse, adActivityEventController, this.f156370f, contentCloseListener, this.f156371g, debugEventsReporter, timeProviderContainer), new C22200op(adResponse, adActivityEventController, adCompleteListener, nativeAdPrivate.mo135214b(), timeProviderContainer, d00Var), new bt1(c21586f6, adActivityEventController, this.f156371g, ss1.m140866a(c21586f6))), this.f156366b, divKitActionHandlerDelegate, this.f156367c, this.f156368d);
        } catch (Throwable unused) {
            return null;
        }
    }
}
