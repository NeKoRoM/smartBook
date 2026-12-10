package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class ra2 implements zj1<oa2, ka2> {
    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134936a(kk1<ka2> kk1Var, int i3, oa2 oa2Var) {
        oa2 requestConfiguration = oa2Var;
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Map reportData = MapsKt.m151205F(MapsKt.m151210o(TuplesKt.m150704a("page_id", requestConfiguration.mo136146a()), TuplesKt.m150704a("category_id", requestConfiguration.mo136147b())));
        if (i3 != -1) {
            reportData.put("code", Integer.valueOf(i3));
        }
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151571u;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null);
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134937a(oa2 oa2Var) {
        oa2 requestConfiguration = oa2Var;
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Map reportData = MapsKt.m151210o(TuplesKt.m150704a("page_id", requestConfiguration.mo136146a()), TuplesKt.m150704a("category_id", requestConfiguration.mo136147b()));
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151570t;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null);
    }
}
