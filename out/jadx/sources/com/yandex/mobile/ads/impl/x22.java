package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class x22 implements zj1<u22, m22> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22732x6 f160728a;

    public x22(@NotNull C22732x6 adRequestParametersProvider) {
        Intrinsics.m151744j(adRequestParametersProvider, "adRequestParametersProvider");
        this.f160728a = adRequestParametersProvider;
    }

    /* JADX INFO: renamed from: a */
    private final Map<String, Object> m142602a() {
        String strM142667d = this.f160728a.m142667d();
        if (strM142667d == null) {
            strM142667d = "";
        }
        if (strM142667d.length() == 0) {
            strM142667d = "null";
        }
        Pair pairM150704a = TuplesKt.m150704a("page_id", strM142667d);
        String strM142666c = this.f160728a.m142666c();
        String str = strM142666c != null ? strM142666c : "";
        return MapsKt.m151210o(pairM150704a, TuplesKt.m150704a("imp_id", str.length() != 0 ? str : "null"));
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134936a(kk1<m22> kk1Var, int i3, u22 u22Var) {
        u22 requestConfiguration = u22Var;
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Map reportData = MapsKt.m151205F(m142602a());
        if (i3 != -1) {
            reportData.put("code", Integer.valueOf(i3));
        }
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151564n;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null);
    }

    @Override // com.yandex.mobile.ads.impl.zj1
    /* JADX INFO: renamed from: a */
    public final dj1 mo134937a(u22 u22Var) {
        u22 requestConfiguration = u22Var;
        Intrinsics.m151744j(requestConfiguration, "requestConfiguration");
        Map<String, Object> reportData = m142602a();
        dj1.EnumC21483b reportType = dj1.EnumC21483b.f151563m;
        Intrinsics.m151744j(reportType, "reportType");
        Intrinsics.m151744j(reportData, "reportData");
        return new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(reportData), (C21576f) null);
    }
}
