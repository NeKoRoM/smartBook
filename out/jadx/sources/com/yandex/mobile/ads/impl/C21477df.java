package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.df */
/* JADX INFO: loaded from: classes8.dex */
public final class C21477df {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final EnumC21747hq f151498a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f151499b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22220p1 f151500c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC22230p7 f151501d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private r21 f151502e;

    public /* synthetic */ C21477df(InterfaceC22351r4 interfaceC22351r4, EnumC21747hq enumC21747hq, String str) {
        this(interfaceC22351r4, enumC21747hq, str, interfaceC22351r4.mo135561a(), interfaceC22351r4.mo135562b());
    }

    @JvmOverloads
    public C21477df(@NotNull InterfaceC22351r4 adInfoReportDataProviderFactory, @NotNull EnumC21747hq adType, @Nullable String str, @NotNull InterfaceC22220p1 adAdapterReportDataProvider, @NotNull InterfaceC22230p7 adResponseReportDataProvider) {
        Intrinsics.m151744j(adInfoReportDataProviderFactory, "adInfoReportDataProviderFactory");
        Intrinsics.m151744j(adType, "adType");
        Intrinsics.m151744j(adAdapterReportDataProvider, "adAdapterReportDataProvider");
        Intrinsics.m151744j(adResponseReportDataProvider, "adResponseReportDataProvider");
        this.f151498a = adType;
        this.f151499b = str;
        this.f151500c = adAdapterReportDataProvider;
        this.f151501d = adResponseReportDataProvider;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m135444a() {
        ej1 ej1VarMo136772a = this.f151501d.mo136772a();
        ej1VarMo136772a.m135833b(this.f151498a.m137087a(), "ad_type");
        ej1VarMo136772a.m135829a(this.f151499b, "ad_id");
        ej1VarMo136772a.m135831a((Map<String, ? extends Object>) this.f151500c.mo137069a());
        r21 r21Var = this.f151502e;
        return r21Var != null ? fj1.m136204a(ej1VarMo136772a, r21Var.m140223a()) : ej1VarMo136772a;
    }

    /* JADX INFO: renamed from: a */
    public final void m135445a(@NotNull r21 reportParameterManager) {
        Intrinsics.m151744j(reportParameterManager, "reportParameterManager");
        this.f151502e = reportParameterManager;
    }
}
