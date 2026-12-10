package com.yandex.mobile.ads.impl;

import java.io.IOException;
import kotlin.ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class im1 extends RuntimeException {

    /* JADX INFO: renamed from: b */
    @NotNull
    private final IOException f153863b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private IOException f153864c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im1(@NotNull IOException firstConnectException) {
        super(firstConnectException);
        Intrinsics.m151744j(firstConnectException, "firstConnectException");
        this.f153863b = firstConnectException;
        this.f153864c = firstConnectException;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final IOException m137545a() {
        return this.f153863b;
    }

    /* JADX INFO: renamed from: a */
    public final void m137546a(@NotNull IOException e3) {
        Intrinsics.m151744j(e3, "e");
        ExceptionsKt.m150662a(this.f153863b, e3);
        this.f153864c = e3;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final IOException m137547b() {
        return this.f153864c;
    }
}
