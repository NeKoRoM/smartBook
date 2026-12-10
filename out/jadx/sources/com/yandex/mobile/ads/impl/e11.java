package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e11 implements d11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final f11 f151786a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final a11 f151787b;

    public /* synthetic */ e11(Context context, lo1 lo1Var, o11 o11Var, f11 f11Var) {
        this(context, lo1Var, o11Var, f11Var, new C22874z4(), new C21645g3(EnumC21747hq.f153294g, lo1Var), new z01(), new b11());
    }

    @JvmOverloads
    public e11(@NotNull Context context, @NotNull lo1 sdkEnvironmentModule, @NotNull o11 requestData, @NotNull f11 nativeAdLoadingItemFinishedListener, @NotNull C22874z4 adLoadingPhasesManager, @NotNull C21645g3 adConfiguration, @NotNull z01 nativeAdLoadListenerFactory, @NotNull b11 nativeAdLoadManagerFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(requestData, "requestData");
        Intrinsics.m151744j(nativeAdLoadingItemFinishedListener, "nativeAdLoadingItemFinishedListener");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(nativeAdLoadListenerFactory, "nativeAdLoadListenerFactory");
        Intrinsics.m151744j(nativeAdLoadManagerFactory, "nativeAdLoadManagerFactory");
        this.f151786a = nativeAdLoadingItemFinishedListener;
        nativeAdLoadListenerFactory.getClass();
        j11 j11VarM143482a = z01.m143482a(context, adConfiguration, adLoadingPhasesManager, this);
        nativeAdLoadManagerFactory.getClass();
        a11 a11VarM134152a = b11.m134152a(context, sdkEnvironmentModule, requestData, adConfiguration, j11VarM143482a, adLoadingPhasesManager);
        this.f151787b = a11VarM134152a;
        j11VarM143482a.m137667a(a11VarM134152a.m134469e());
    }

    @Override // com.yandex.mobile.ads.impl.d11
    /* JADX INFO: renamed from: a */
    public final void mo135200a() {
        this.f151786a.mo134676a(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m135630a(@Nullable InterfaceC21812ir interfaceC21812ir) {
        this.f151787b.m133674a(interfaceC21812ir);
    }

    /* JADX INFO: renamed from: a */
    public final void m135631a(@Nullable InterfaceC22206or interfaceC22206or) {
        this.f151787b.m133677a(interfaceC22206or);
    }

    /* JADX INFO: renamed from: a */
    public final void m135632a(@Nullable InterfaceC22777xr interfaceC22777xr) {
        this.f151787b.m133679a(interfaceC22777xr);
    }

    /* JADX INFO: renamed from: b */
    public final void m135633b() {
        this.f151787b.m133684w();
    }

    /* JADX INFO: renamed from: c */
    public final void m135634c() {
        this.f151787b.m133685x();
    }
}
