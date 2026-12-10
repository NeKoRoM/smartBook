package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class cu0 implements g31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<s11> f151144a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MediationData f151145b;

    public cu0(@NotNull C21976l7<s11> adResponse, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        this.f151144a = adResponse;
        this.f151145b = mediationData;
    }

    @Override // com.yandex.mobile.ads.impl.g31
    @NotNull
    /* JADX INFO: renamed from: a */
    public final f31 mo135074a(@NotNull a11 nativeAdLoadManager) {
        Intrinsics.m151744j(nativeAdLoadManager, "nativeAdLoadManager");
        C21976l7<s11> c21976l7 = this.f151144a;
        MediationData mediationData = this.f151145b;
        C21645g3 c21645g3M134469e = nativeAdLoadManager.m134469e();
        rt0 rt0Var = new rt0(c21645g3M134469e);
        mt0 mt0Var = new mt0(c21645g3M134469e, c21976l7);
        ft0 ft0Var = new ft0(mediationData.m116047c(), rt0Var, mt0Var);
        yt0 yt0Var = new yt0(ft0Var);
        C22874z4 c22874z4M134472h = nativeAdLoadManager.m134472h();
        ka1 ka1Var = new ka1(nativeAdLoadManager, mediationData, c22874z4M134472h, new C22362r9());
        zt0 zt0Var = new zt0();
        zs0 zs0Var = new zs0(c21645g3M134469e, c22874z4M134472h, zt0Var, mt0Var, yt0Var, ka1Var, new jt0());
        return new bu0(nativeAdLoadManager, c21976l7, mediationData, c21645g3M134469e, rt0Var, mt0Var, ft0Var, yt0Var, c22874z4M134472h, ka1Var, zt0Var, zs0Var, new m21(c21976l7, nativeAdLoadManager, zs0Var));
    }
}
