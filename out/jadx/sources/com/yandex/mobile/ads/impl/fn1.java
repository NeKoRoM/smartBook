package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class fn1 implements InterfaceC22351r4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f152474a;

    public fn1(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f152474a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22351r4
    /* JADX INFO: renamed from: a */
    public final InterfaceC22220p1 mo135561a() {
        return new hn1();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22351r4
    /* JADX INFO: renamed from: b */
    public final InterfaceC22230p7 mo135562b() {
        return new gn1(this.f152474a);
    }
}
