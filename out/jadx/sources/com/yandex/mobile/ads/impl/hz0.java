package com.yandex.mobile.ads.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class hz0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final tv0 f153372a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21477df f153373b;

    public hz0(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull InterfaceC22351r4 adInfoReportDataProviderFactory, @NotNull EnumC21747hq adType, @Nullable String str) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adInfoReportDataProviderFactory, "adInfoReportDataProviderFactory");
        Intrinsics.m151744j(adType, "adType");
        adConfiguration.m136573q().mo138628e();
        ef2 ef2Var = ef2.f151931a;
        adConfiguration.m136573q().getClass();
        this.f153372a = C22622vb.m141970a(context, ef2Var, kd2.f154614a);
        this.f153373b = new C21477df(adInfoReportDataProviderFactory, adType, str);
    }

    /* JADX INFO: renamed from: a */
    public final void m137129a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f153373b.m135445a(reportParameterManager);
    }

    /* JADX INFO: renamed from: a */
    public final void m137130a(@NotNull ArrayList assetNames, @NotNull dj1.EnumC21483b reportType) {
        Intrinsics.m151744j(assetNames, "assetNames");
        Intrinsics.m151744j(reportType, "reportType");
        ej1 ej1VarM135444a = this.f153373b.m135444a();
        ej1VarM135444a.m135833b(assetNames, "assets");
        Map<String, Object> mapM135832b = ej1VarM135444a.m135832b();
        this.f153372a.mo137040a(new dj1(reportType.m135479a(), (Map<String, Object>) MapsKt.m151205F(mapM135832b), h91.m136928a(ej1VarM135444a, reportType, "reportType", mapM135832b, "reportData")));
    }
}
