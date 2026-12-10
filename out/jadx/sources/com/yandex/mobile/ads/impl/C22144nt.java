package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nt */
/* JADX INFO: loaded from: classes5.dex */
public final class C22144nt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f156004a;

    public C22144nt(@NotNull wp1 sdkSettings) {
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        this.f156004a = sdkSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22522tu m139222a() {
        return new C22522tu(this.f156004a.m142502i());
    }

    /* JADX INFO: renamed from: a */
    public final void m139223a(boolean z2) {
        this.f156004a.m142492b(z2);
    }
}
