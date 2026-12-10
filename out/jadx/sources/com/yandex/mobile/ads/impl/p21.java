package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class p21 implements c31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final rk1 f156558a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22876z6 f156559b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22902zo f156560c;

    public /* synthetic */ p21() {
        this(new rk1(), new C22876z6(), new C22902zo());
    }

    public p21(@NotNull rk1 responseDataProvider, @NotNull C22876z6 adRequestReportDataProvider, @NotNull C22902zo configurationReportDataProvider) {
        Intrinsics.m151744j(responseDataProvider, "responseDataProvider");
        Intrinsics.m151744j(adRequestReportDataProvider, "adRequestReportDataProvider");
        Intrinsics.m151744j(configurationReportDataProvider, "configurationReportDataProvider");
        this.f156558a = responseDataProvider;
        this.f156559b = adRequestReportDataProvider;
        this.f156560c = configurationReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.c31
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo134697a(@Nullable C21976l7 c21976l7, @NotNull C21645g3 adConfiguration, @Nullable s11 s11Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM140383a = this.f156558a.m140383a(c21976l7, adConfiguration, s11Var);
        ej1 ej1VarM143506a = this.f156559b.m143506a(adConfiguration.m136541a());
        C22902zo c22902zo = this.f156560c;
        c22902zo.getClass();
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM143601a = c22902zo.m143601a(adConfiguration);
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        ej1Var.m135833b(Boolean.valueOf(adConfiguration.m136577u()), "image_loading_automatically");
        return fj1.m136204a(fj1.m136204a(ej1VarM140383a, ej1VarM143506a), fj1.m136204a(ej1VarM143601a, ej1Var));
    }
}
