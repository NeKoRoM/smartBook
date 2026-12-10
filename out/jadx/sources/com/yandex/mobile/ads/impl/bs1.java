package com.yandex.mobile.ads.impl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class bs1 implements InterfaceC22417s1 {

    /* JADX INFO: renamed from: b */
    private static final long f150633b = TimeUnit.SECONDS.toMillis(5);

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f150634a;

    public bs1(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f150634a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22417s1
    /* JADX INFO: renamed from: a */
    public final long mo133841a() {
        Long lM138401G = this.f150634a.m138401G();
        return lM138401G != null ? lM138401G.longValue() : f150633b;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22417s1
    /* JADX INFO: renamed from: a */
    public final long mo133842a(long j3) {
        Long lM138401G = this.f150634a.m138401G();
        return lM138401G != null ? Math.min(j3, lM138401G.longValue()) : j3;
    }
}
