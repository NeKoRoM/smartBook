package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zh */
/* JADX INFO: loaded from: classes8.dex */
public final class C22893zh implements yo1.InterfaceC22851a {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ AbstractC21342bi<Object> f161915a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ g12 f161916b;

    C22893zh(AbstractC21342bi<Object> abstractC21342bi, g12 g12Var) {
        this.f161915a = abstractC21342bi;
        this.f161916b = g12Var;
    }

    @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
    /* JADX INFO: renamed from: a */
    public final void mo135529a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        this.f161915a.mo134465b(error);
    }

    @Override // com.yandex.mobile.ads.impl.yo1.InterfaceC22851a
    /* JADX INFO: renamed from: a */
    public final void mo135530a(@NotNull C22737xa advertisingConfiguration, @NotNull b20 environmentConfiguration) {
        Intrinsics.m151744j(advertisingConfiguration, "advertisingConfiguration");
        Intrinsics.m151744j(environmentConfiguration, "environmentConfiguration");
        this.f161915a.m134469e().m136550a(advertisingConfiguration);
        this.f161915a.m134469e().m136544a(environmentConfiguration);
        this.f161915a.m134464b(this.f161916b);
    }
}
