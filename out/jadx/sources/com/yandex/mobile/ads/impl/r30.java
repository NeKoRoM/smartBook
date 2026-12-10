package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class r30 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f157545a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21477df f157546b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hj1 f157547c;

    @JvmOverloads
    public r30(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull InterfaceC22351r4 adInfoReportDataProviderFactory, @NotNull EnumC21747hq adType, @NotNull C21976l7 adResponse, @NotNull C21477df assetViewsValidationReportParametersProvider, @NotNull hj1 metricaReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adInfoReportDataProviderFactory, "adInfoReportDataProviderFactory");
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(assetViewsValidationReportParametersProvider, "assetViewsValidationReportParametersProvider");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        this.f157545a = adResponse;
        this.f157546b = assetViewsValidationReportParametersProvider;
        this.f157547c = metricaReporter;
    }

    public /* synthetic */ r30(Context context, C21645g3 c21645g3, InterfaceC22351r4 interfaceC22351r4, EnumC21747hq enumC21747hq, C21976l7 c21976l7, String str) {
        C21477df c21477df = new C21477df(interfaceC22351r4, enumC21747hq, str);
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        this(context, c21645g3, interfaceC22351r4, enumC21747hq, c21976l7, c21477df, C22622vb.m141970a(context, ef2Var, kd2.f154614a));
    }

    /* JADX INFO: renamed from: a */
    public final void m140229a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f157546b.m135445a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m140230a(@NotNull ArrayList assetNames) {
        Intrinsics.m151744j(assetNames, "assetNames");
        C21477df c21477df = this.f157546b;
        c21477df.getClass();
        Intrinsics.m151744j("no_view_for_asset", "reason");
        ej1 ej1VarM135444a = c21477df.m135444a();
        ej1VarM135444a.m135833b("no_view_for_asset", "reason");
        ej1VarM135444a.m135833b(assetNames, "assets");
        Map<String, Object> mapM138430s = this.f157545a.m138430s();
        if (mapM138430s != null) {
            ej1VarM135444a.m135831a((Map<String, ? extends Object>) mapM138430s);
        }
        ej1VarM135444a.m135828a(this.f157545a.m138412a());
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151538L;
        Map<String, Object> mapM135832b = ej1VarM135444a.m135832b();
        this.f157547c.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM135444a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }
}
