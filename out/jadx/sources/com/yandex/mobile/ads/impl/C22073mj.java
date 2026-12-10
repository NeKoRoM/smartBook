package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.mj */
/* JADX INFO: loaded from: classes8.dex */
public final class C22073mj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f155550a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f155551b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21477df f155552c;

    @JvmOverloads
    public C22073mj(@NotNull InterfaceC22351r4 adInfoReportDataProviderFactory, @NotNull EnumC21747hq adType, @NotNull C21976l7 adResponse, @NotNull hj1 metricaReporter, @NotNull C21477df assetViewsValidationReportParametersProvider) {
        Intrinsics.m151744j(adInfoReportDataProviderFactory, "adInfoReportDataProviderFactory");
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        Intrinsics.m151744j(assetViewsValidationReportParametersProvider, "assetViewsValidationReportParametersProvider");
        this.f155550a = adResponse;
        this.f155551b = metricaReporter;
        this.f155552c = assetViewsValidationReportParametersProvider;
    }

    public /* synthetic */ C22073mj(InterfaceC22351r4 interfaceC22351r4, EnumC21747hq enumC21747hq, C21976l7 c21976l7, String str, hj1 hj1Var) {
        this(interfaceC22351r4, enumC21747hq, c21976l7, hj1Var, new C21477df(interfaceC22351r4, enumC21747hq, str));
    }

    /* JADX INFO: renamed from: a */
    public final void m138897a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f155552c.m135445a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m138898a(@Nullable String str) {
        C21477df c21477df = this.f155552c;
        c21477df.getClass();
        Intrinsics.m151744j("no_view_for_asset", "reason");
        ej1 ej1VarM135444a = c21477df.m135444a();
        ej1VarM135444a.m135833b("no_view_for_asset", "reason");
        ej1VarM135444a.m135833b(str, "asset_name");
        Map<String, Object> mapM138430s = this.f155550a.m138430s();
        if (mapM138430s != null) {
            ej1VarM135444a.m135831a((Map<String, ? extends Object>) mapM138430s);
        }
        ej1VarM135444a.m135828a(this.f155550a.m138412a());
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151537K;
        Map<String, Object> mapM135832b = ej1VarM135444a.m135832b();
        this.f155551b.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM135444a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
