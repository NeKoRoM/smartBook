package com.yandex.mobile.ads.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class fs1 implements InterfaceC22718ww {

    /* JADX INFO: renamed from: b */
    private static final long f152531b = TimeUnit.SECONDS.toMillis(5);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f152532a;

    public fs1(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f152532a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22718ww
    /* JADX INFO: renamed from: a */
    public final long mo135234a() {
        Long lM138401G = this.f152532a.m138401G();
        return lM138401G != null ? lM138401G.longValue() : f152531b;
    }
}
