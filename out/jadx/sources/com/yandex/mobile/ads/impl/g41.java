package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes12.dex */
public final class g41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22428s8 f152658a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final cx1 f152659b;

    public g41(@NotNull C22428s8 adTracker, @NotNull cx1 targetUrlHandler) {
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(targetUrlHandler, "targetUrlHandler");
        this.f152658a = adTracker;
        this.f152659b = targetUrlHandler;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final f41 m136587a(@NotNull ij1 clickReporter) {
        Intrinsics.m151744j(clickReporter, "clickReporter");
        return new f41(this.f152658a, this.f152659b, clickReporter);
    }
}
