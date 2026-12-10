package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class b62 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<v32> f150221a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<v32> f150222b;

    public b62(@NotNull List<v32> inLineAds, @NotNull List<v32> wrapperAds) {
        Intrinsics.m151744j(inLineAds, "inLineAds");
        Intrinsics.m151744j(wrapperAds, "wrapperAds");
        this.f150221a = inLineAds;
        this.f150222b = wrapperAds;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<v32> m134229a() {
        return this.f150221a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<v32> m134230b() {
        return this.f150222b;
    }
}
