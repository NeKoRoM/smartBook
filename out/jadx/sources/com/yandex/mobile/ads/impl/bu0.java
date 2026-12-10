package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.MediationData;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapter;
import com.monetization.ads.mediation.nativeads.MediatedNativeAdapterListener;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class bu0 implements f31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final zs0<MediatedNativeAdapter, MediatedNativeAdapterListener> f150643a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final m21 f150644b;

    public bu0(@NotNull a11 nativeAdLoadManager, @NotNull C21976l7<s11> adResponse, @NotNull MediationData mediationData, @NotNull C21645g3 adConfiguration, @NotNull rt0 extrasCreator, @NotNull mt0 mediatedAdapterReporter, @NotNull ft0<MediatedNativeAdapter> mediatedAdProvider, @NotNull yt0 mediatedAdCreator, @NotNull C22874z4 adLoadingPhasesManager, @NotNull ka1 passbackAdLoader, @NotNull zt0 mediatedNativeAdLoader, @NotNull zs0<MediatedNativeAdapter, MediatedNativeAdapterListener> mediatedAdController, @NotNull m21 mediatedNativeAdapterListener) {
        Intrinsics.m151744j(nativeAdLoadManager, "nativeAdLoadManager");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(extrasCreator, "extrasCreator");
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediatedAdProvider, "mediatedAdProvider");
        Intrinsics.m151744j(mediatedAdCreator, "mediatedAdCreator");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(passbackAdLoader, "passbackAdLoader");
        Intrinsics.m151744j(mediatedNativeAdLoader, "mediatedNativeAdLoader");
        Intrinsics.m151744j(mediatedAdController, "mediatedAdController");
        Intrinsics.m151744j(mediatedNativeAdapterListener, "mediatedNativeAdapterListener");
        this.f150643a = mediatedAdController;
        this.f150644b = mediatedNativeAdapterListener;
    }

    @Override // com.yandex.mobile.ads.impl.f31
    /* JADX INFO: renamed from: a */
    public final void mo134623a(@NotNull Context context, @NotNull C21976l7<s11> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f150643a.m143610a(context, this.f150644b);
    }
}
