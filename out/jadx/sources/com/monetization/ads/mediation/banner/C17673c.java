package com.monetization.ads.mediation.banner;

import android.content.Context;
import com.monetization.ads.base.model.MediationData;
import com.yandex.mobile.ads.impl.C21409ch;
import com.yandex.mobile.ads.impl.C21645g3;
import com.yandex.mobile.ads.impl.C21976l7;
import com.yandex.mobile.ads.impl.C22874z4;
import com.yandex.mobile.ads.impl.InterfaceC21674gh;
import com.yandex.mobile.ads.impl.ft0;
import com.yandex.mobile.ads.impl.ka1;
import com.yandex.mobile.ads.impl.mt0;
import com.yandex.mobile.ads.impl.ot0;
import com.yandex.mobile.ads.impl.qt0;
import com.yandex.mobile.ads.impl.zs0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.monetization.ads.mediation.banner.c */
/* JADX INFO: loaded from: classes3.dex */
public final class C17673c implements InterfaceC21674gh {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<String> f127725a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C17671a f127726b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final zs0<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> f127727c;

    public C17673c(@NotNull C21409ch loadController, @NotNull C21976l7<String> adResponse, @NotNull MediationData mediationData) {
        Intrinsics.m151744j(loadController, "loadController");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(mediationData, "mediationData");
        this.f127725a = adResponse;
        C21645g3 c21645g3M134469e = loadController.m134469e();
        qt0 qt0Var = new qt0(c21645g3M134469e);
        mt0 mt0Var = new mt0(c21645g3M134469e, adResponse);
        ot0 ot0Var = new ot0(new ft0(mediationData.m116047c(), qt0Var, mt0Var));
        C22874z4 c22874z4M134472h = loadController.m134472h();
        zs0<MediatedBannerAdapter, MediatedBannerAdapter.MediatedBannerAdapterListener> zs0Var = new zs0<>(c21645g3M134469e, c22874z4M134472h, new C17672b(), mt0Var, ot0Var, new ka1(loadController, mediationData, c22874z4M134472h));
        this.f127727c = zs0Var;
        this.f127726b = new C17671a(loadController, zs0Var, new C17674d(loadController.m134935z(), loadController.m134469e().m136574r()));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    /* JADX INFO: renamed from: a */
    public final void mo116365a(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f127727c.m143607a(context);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    /* JADX INFO: renamed from: a */
    public final void mo116366a(@NotNull Context context, @NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f127727c.m143610a(context, this.f127726b);
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21674gh
    @Nullable
    public final String getAdInfo() {
        return this.f127725a.m138416e();
    }
}
