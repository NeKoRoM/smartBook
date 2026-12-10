package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class xn1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ww1 f161011a;

    public /* synthetic */ xn1() {
        this(new ww1());
    }

    @JvmOverloads
    public xn1(@NotNull ww1 systemCurrentTimeProvider) {
        Intrinsics.m151744j(systemCurrentTimeProvider, "systemCurrentTimeProvider");
        this.f161011a = systemCurrentTimeProvider;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m142806a(@NotNull un1 sdkConfiguration) {
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        this.f161011a.getClass();
        return System.currentTimeMillis() >= sdkConfiguration.m141559u();
    }
}
