package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class cm1 implements InterfaceC21959ky {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final yl1 f151077a;

    @JvmOverloads
    public cm1(@NotNull C21645g3 adConfiguration, @NotNull InterfaceC21639g1 adActivityListener, @NotNull C21442cz divConfigurationProvider, @NotNull yl1 rewardedDivKitDesignCreatorProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adActivityListener, "adActivityListener");
        Intrinsics.m151744j(divConfigurationProvider, "divConfigurationProvider");
        Intrinsics.m151744j(rewardedDivKitDesignCreatorProvider, "rewardedDivKitDesignCreatorProvider");
        this.f151077a = rewardedDivKitDesignCreatorProvider;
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
        ArrayList arrayList = new ArrayList();
        h00 h00VarM143264a = this.f151077a.m143264a(context, adResponse, nativeAdPrivate, eventController, adCompleteListener, closeVerificationController, timeProviderContainer, divKitActionHandlerDelegate, d00Var, c21586f6);
        if (h00VarM143264a != null) {
            arrayList.add(h00VarM143264a);
        }
        return arrayList;
    }
}
