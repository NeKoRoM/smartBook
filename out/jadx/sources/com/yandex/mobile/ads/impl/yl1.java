package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class yl1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f161456a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC21639g1 f161457b;

    /* JADX INFO: renamed from: c */
    private final int f161458c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21442cz f161459d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final k00 f161460e;

    public /* synthetic */ yl1(C21645g3 c21645g3, InterfaceC21639g1 interfaceC21639g1, int i3, C21442cz c21442cz) {
        this(c21645g3, interfaceC21639g1, i3, c21442cz, new k00());
    }

    @JvmOverloads
    public yl1(@NotNull C21645g3 adConfiguration, @NotNull InterfaceC21639g1 adActivityListener, int i3, @NotNull C21442cz divConfigurationProvider, @NotNull k00 divKitIntegrationValidator) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(divKitIntegrationValidator, "divKitIntegrationValidator");
        this.f161456a = adConfiguration;
        this.f161457b = adActivityListener;
        this.f161458c = i3;
        this.f161459d = divConfigurationProvider;
        this.f161460e = divKitIntegrationValidator;
    }

    /* JADX INFO: renamed from: a */
    private static C22258po m143263a(C21976l7 c21976l7, k11 k11Var, C21305b1 c21305b1, InterfaceC21386c3 interfaceC21386c3, wl1 wl1Var, ay1 ay1Var, d00 d00Var, C21586f6 c21586f6) {
        iy1 iy1Var = new iy1();
        zz0 zz0Var = new zz0();
        c41 c41VarMo135214b = k11Var.mo135214b();
        return new C22258po(new xl1(c21976l7, c21305b1, wl1Var, zz0Var, c41VarMo135214b, ay1Var, d00Var, new C22078mn()), new C22200op(c21976l7, c21305b1, interfaceC21386c3, c41VarMo135214b, ay1Var, d00Var), new em1(c21305b1, iy1Var, c41VarMo135214b, ay1Var), new bt1(c21586f6, c21305b1, zz0Var, ss1.m140866a(c21586f6)));
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final h00 m143264a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull k11 nativeAdPrivate, @NotNull C21305b1 adActivityEventController, @NotNull InterfaceC21386c3 adCompleteListener, @NotNull wl1 closeVerificationController, @NotNull ay1 timeProviderContainer, @NotNull InterfaceC22414rz divKitActionHandlerDelegate, @Nullable d00 d00Var, @Nullable C21586f6 c21586f6) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(adCompleteListener, "adCompleteListener");
        Intrinsics.m151744j(closeVerificationController, "closeVerificationController");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(divKitActionHandlerDelegate, "divKitActionHandlerDelegate");
        try {
            this.f161460e.getClass();
            if (!k00.m137888a(context) || d00Var == null) {
                return null;
            }
            return new h00(d00Var.m135174b(), this.f161456a, m143263a(adResponse, nativeAdPrivate, adActivityEventController, adCompleteListener, closeVerificationController, timeProviderContainer, d00Var, c21586f6), this.f161457b, divKitActionHandlerDelegate, this.f161458c, this.f161459d);
        } catch (Throwable unused) {
            return null;
        }
    }
}
