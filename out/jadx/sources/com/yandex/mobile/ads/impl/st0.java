package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationData;
import com.monetization.ads.mediation.appopenad.C17668a;
import com.monetization.ads.mediation.appopenad.C17669b;
import com.monetization.ads.mediation.appopenad.C17670c;
import com.monetization.ads.mediation.interstitial.C17681c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class st0 implements d90 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<String> f158489a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final MediationData f158490b;

    public st0(@NotNull C21976l7<String> adResponse, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        this.f158489a = adResponse;
        this.f158490b = mediationData;
    }

    @Override // com.yandex.mobile.ads.impl.d90
    @NotNull
    /* JADX INFO: renamed from: a */
    public final c90<fl0> mo135289a(@NotNull i90<fl0> loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        return new C17681c(loadController, this.f158489a, this.f158490b);
    }

    @Override // com.yandex.mobile.ads.impl.d90
    @NotNull
    /* JADX INFO: renamed from: b */
    public final c90<nl1> mo135290b(@NotNull i90<nl1> loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        return new fu0(loadController, this.f158489a, this.f158490b);
    }

    @Override // com.yandex.mobile.ads.impl.d90
    @NotNull
    /* JADX INFO: renamed from: c */
    public final c90<C22826yd> mo135291c(@NotNull i90<C22826yd> loadController) {
        Intrinsics.m151744j(loadController, "loadController");
        C21976l7<String> adResponse = this.f158489a;
        MediationData mediationData = this.f158490b;
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        C21645g3 c21645g3M134469e = loadController.m134469e();
        rt0 rt0Var = new rt0(c21645g3M134469e);
        mt0 mt0Var = new mt0(c21645g3M134469e, adResponse);
        nt0 nt0Var = new nt0(new ft0(mediationData.m116047c(), rt0Var, mt0Var));
        C22874z4 c22874z4M134472h = loadController.m134472h();
        ka1 ka1Var = new ka1(loadController, mediationData, c22874z4M134472h, new C22362r9());
        C17670c c17670c = new C17670c();
        zs0 zs0Var = new zs0(c21645g3M134469e, c22874z4M134472h, c17670c, mt0Var, nt0Var, ka1Var, new jt0());
        return new C17669b(zs0Var, c17670c, new C17668a(loadController, zs0Var), mt0Var);
    }
}
