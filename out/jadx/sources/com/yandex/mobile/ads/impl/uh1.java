package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class uh1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f159206a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f159207b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21477df f159208c;

    /* JADX INFO: renamed from: d */
    private boolean f159209d;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ uh1(Context context, C21645g3 c21645g3, InterfaceC22351r4 interfaceC22351r4, EnumC21747hq enumC21747hq, C21976l7 c21976l7, String str) {
        c21645g3.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        c21645g3.m136573q().getClass();
        this(context, c21645g3, interfaceC22351r4, enumC21747hq, c21976l7, str, C22622vb.m141970a(context, ef2Var, kd2.f154614a));
    }

    @JvmOverloads
    public uh1(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull InterfaceC22351r4 adInfoReportDataProviderFactory, @NotNull EnumC21747hq adType, @NotNull C21976l7<?> adResponse, @Nullable String str, @NotNull hj1 metricaReporter) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adInfoReportDataProviderFactory, "adInfoReportDataProviderFactory");
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(metricaReporter, "metricaReporter");
        this.f159206a = adResponse;
        this.f159207b = metricaReporter;
        this.f159208c = new C21477df(adInfoReportDataProviderFactory, adType, str);
        this.f159209d = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m141417a() {
        if (this.f159209d) {
            this.f159209d = false;
            return;
        }
        ej1 ej1VarM135444a = this.f159208c.m135444a();
        Map<String, Object> mapM138430s = this.f159206a.m138430s();
        if (mapM138430s != null) {
            ej1VarM135444a.m135831a((Map<String, ? extends Object>) mapM138430s);
        }
        ej1VarM135444a.m135828a(this.f159206a.m138412a());
        dj1.EnumC21483b enumC21483b = dj1.EnumC21483b.f151536J;
        Map<String, Object> mapM135832b = ej1VarM135444a.m135832b();
        this.f159207b.mo137040a(new dj1(enumC21483b.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM135444a, enumC21483b, "reportType", mapM135832b, "reportData")));
    }

    /* JADX INFO: renamed from: a */
    public final void m141418a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f159208c.m135445a(reportParameterManager);
    }
}
