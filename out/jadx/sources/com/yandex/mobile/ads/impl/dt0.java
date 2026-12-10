package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class dt0 implements InterfaceC22351r4 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f151655a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final ys0<?> f151656b;

    public dt0(@NotNull C21976l7<?> adResponse, @Nullable ys0<?> ys0Var) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f151655a = adResponse;
        this.f151656b = ys0Var;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22351r4
    /* JADX INFO: renamed from: a */
    public final InterfaceC22220p1 mo135561a() {
        return new kt0(this.f151656b, new jt0());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22351r4
    /* JADX INFO: renamed from: b */
    public final InterfaceC22230p7 mo135562b() {
        return new ht0(this.f151655a);
    }
}
