package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class p42 implements yo1.InterfaceC22851a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ q42 f156592a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ sj1<ka2> f156593b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ oa2 f156594c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Object f156595d;

    p42(q42 q42Var, ii0 ii0Var, oa2 oa2Var, Object obj) {
        this.f156592a = q42Var;
        this.f156593b = ii0Var;
        this.f156594c = oa2Var;
        this.f156595d = obj;
    }

    @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
    /* JADX INFO: renamed from: a */
    public final void mo135529a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f156592a.f157108f.getClass();
        Intrinsics.m151744j(error, "error");
        this.f156593b.mo135243a(new b42(error.m139730b(), error.m139732d() != null ? error.m139731c() : "Internal error occured while loading ads."));
    }

    @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
    /* JADX INFO: renamed from: a */
    public final void mo135530a(@NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        qa2 qa2Var = new qa2(this.f156592a.f157103a, this.f156593b);
        q42.m139951a(this.f156592a, advertisingConfiguration, environmentConfiguration);
        C22874z4 c22874z4 = this.f156592a.f157103a;
        EnumC22809y4 adLoadingPhaseType = EnumC22809y4.f161274u;
        c22874z4.getClass();
        Intrinsics.m151744j(adLoadingPhaseType, "adLoadingPhaseType");
        c22874z4.m143499a(adLoadingPhaseType, null);
        this.f156592a.f157105c.m139031a(this.f156592a.f157109g, this.f156592a.f157104b, this.f156594c, this.f156595d, qa2Var);
    }
}
