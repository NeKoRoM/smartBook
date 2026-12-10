package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class qp1 implements f31 {

    /* JADX INFO: renamed from: f */
    static final /* synthetic */ KProperty<Object>[] f157395f = {C22170o9.m139387a(qp1.class, "nativeAdLoadManager", "getNativeAdLoadManager()Lcom/monetization/ads/nativeads/NativeAdLoadManager;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f157396a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final np1 f157397b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final vh1 f157398c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final in1 f157399d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final n21 f157400e;

    public qp1(@NotNull lo1 sdkEnvironmentModule, @NotNull a11 nativeAdLoadManager, @NotNull C21645g3 adConfiguration, @NotNull np1 sdkNativeAdFactoriesProviderCreator) {
        Intrinsics.m151744j(sdkEnvironmentModule, "sdkEnvironmentModule");
        Intrinsics.m151744j(nativeAdLoadManager, "nativeAdLoadManager");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(sdkNativeAdFactoriesProviderCreator, "sdkNativeAdFactoriesProviderCreator");
        this.f157396a = adConfiguration;
        this.f157397b = sdkNativeAdFactoriesProviderCreator;
        this.f157398c = wh1.m142438a(nativeAdLoadManager);
        this.f157399d = new in1(nativeAdLoadManager.m134469e());
        this.f157400e = new n21(nativeAdLoadManager.m134469e());
    }

    @Override // com.yandex.mobile.ads.impl.f31
    /* JADX INFO: renamed from: a */
    public final void mo134623a(@NotNull Context context, @NotNull C21976l7<s11> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        a11 a11Var = (a11) this.f157398c.getValue(this, f157395f[0]);
        if (a11Var != null) {
            C22874z4 c22874z4M134472h = a11Var.m134472h();
            EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161256c;
            c22874z4M134472h.getClass();
            Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
            c22874z4M134472h.m143499a(adLoadingPhaseType, null);
            o21 o21Var = new o21(adResponse, adResponse.m138399E(), this.f157396a);
            this.f157399d.m137552a(context, adResponse, this.f157400e);
            this.f157399d.m137553a(context, adResponse, o21Var);
            a11Var.m133676a(adResponse, this.f157397b.m139214a(adResponse));
        }
    }
}
