package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class vc2 implements zj1<v32, List<? extends v32>> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final s52 f159855a;

    public vc2(@NotNull s52 reportParametersProvider) {
        Intrinsics.m151744j(reportParametersProvider, "reportParametersProvider");
        this.f159855a = reportParametersProvider;
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134936a(kk1<List<? extends v32>> kk1Var, int i3, v32 v32Var) {
        dj1.EnumC21484c enumC21484c;
        v32 request = v32Var;
        Intrinsics.m151744j(request, "request");
        List<? extends v32> list = kk1Var != null ? kk1Var.f154708a : null;
        if (204 == i3) {
            enumC21484c = dj1.EnumC21484c.f151580e;
        } else if (list == null || i3 != 200) {
            enumC21484c = dj1.EnumC21484c.f151579d;
        } else {
            enumC21484c = list.isEmpty() ? dj1.EnumC21484c.f151580e : dj1.EnumC21484c.f151578c;
        }
        Map reportData = MapsKt.m151216u(MapsKt.m151210o(TuplesKt.m150704a("page_id", this.f159855a.mo137912a()), TuplesKt.m150704a("imp_id", this.f159855a.mo137913b())), MapsKt.m151196g(TuplesKt.m150704a("status", enumC21484c.m135480a())));
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151566p;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null);
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134937a(v32 v32Var) {
        v32 request = v32Var;
        Intrinsics.m151744j(request, "request");
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151565o;
        Map reportData = MapsKt.m151210o(TuplesKt.m150704a("page_id", this.f159855a.mo137912a()), TuplesKt.m150704a("imp_id", this.f159855a.mo137913b()));
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null);
    }
}
