package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class o72 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final hj1 f156198a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final z42 f156199b;

    public o72(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull hj1 metricaReporter, @NotNull z42 reportParametersProvider) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        this.f156198a = metricaReporter;
        this.f156199b = reportParametersProvider;
    }

    /* JADX INFO: renamed from: a */
    public final void m139377a(@Nullable String str) {
        ej1 ej1VarMo139969a = this.f156199b.mo139969a();
        ej1VarMo139969a.m135833b(str, "error_message");
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151569s;
        Map<String, Object> mapM135832b = ej1VarMo139969a.m135832b();
        this.f156198a.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarMo139969a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
