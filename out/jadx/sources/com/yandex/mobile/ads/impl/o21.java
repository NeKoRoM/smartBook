package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class o21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f156148a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final s11 f156149b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21645g3 f156150c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final c31 f156151d;

    public /* synthetic */ o21(C21976l7 c21976l7, s11 s11Var, C21645g3 c21645g3) {
        this(c21976l7, s11Var, c21645g3, new p21());
    }

    public o21(@NotNull C21976l7<?> adResponse, @Nullable s11 s11Var, @NotNull C21645g3 adConfiguration, @NotNull c31 commonReportDataProvider) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        this.f156148a = adResponse;
        this.f156149b = s11Var;
        this.f156150c = adConfiguration;
        this.f156151d = commonReportDataProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m139339a() {
        return this.f156151d.mo134697a(this.f156148a, this.f156150c, this.f156149b);
    }
}
