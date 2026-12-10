package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class t11 implements ab2<s11> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vj1<s11> f158560a;

    public t11(@NotNull vj1<s11> requestPolicy) {
        Intrinsics.m151744j(requestPolicy, "requestPolicy");
        this.f158560a = requestPolicy;
    }

    @Override // com.yandex.mobile.ads.impl.ab2
    /* JADX INFO: renamed from: a */
    public final s11 mo133902a(d71 networkResponse) {
        Intrinsics.m151744j(networkResponse, "networkResponse");
        return this.f158560a.mo135882a(networkResponse);
    }
}
