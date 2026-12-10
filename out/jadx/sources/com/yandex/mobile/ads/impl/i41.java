package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class i41 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final r21 f153458a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private C21794if f153459b;

    public i41(@NotNull r21 reportManager, @NotNull C21794if assetsRenderedReportParameterProvider) {
        Intrinsics.m151744j(reportManager, "reportManager");
        Intrinsics.m151744j(assetsRenderedReportParameterProvider, "assetsRenderedReportParameterProvider");
        this.f153458a = reportManager;
        this.f153459b = assetsRenderedReportParameterProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m137218a() {
        return MapsKt.m151216u(this.f153458a.m140223a().m135832b(), MapsKt.m151196g(TuplesKt.m150704a("assets", MapsKt.m151196g(TuplesKt.m150704a("rendered", this.f153459b.m137435a())))));
    }
}
