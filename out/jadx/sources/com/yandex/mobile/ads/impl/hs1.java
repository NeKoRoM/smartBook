package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class hs1 implements c31 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final fz0 f153312a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final rk1 f153313b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22876z6 f153314c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22902zo f153315d;

    @JvmOverloads
    public hs1(@NotNull fz0 fz0Var, @NotNull rk1 responseDataProvider, @NotNull C22876z6 adRequestReportDataProvider, @NotNull C22902zo configurationReportDataProvider) {
        Intrinsics.m151744j(fz0Var, "native");
        Intrinsics.m151744j(responseDataProvider, "responseDataProvider");
        Intrinsics.m151744j(adRequestReportDataProvider, "adRequestReportDataProvider");
        Intrinsics.m151744j(configurationReportDataProvider, "configurationReportDataProvider");
        this.f153312a = fz0Var;
        this.f153313b = responseDataProvider;
        this.f153314c = adRequestReportDataProvider;
        this.f153315d = configurationReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.c31
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo134697a(@Nullable C21976l7 c21976l7, @NotNull C21645g3 adConfiguration, @Nullable s11 s11Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM140384a = this.f153313b.m140384a(c21976l7, s11Var, adConfiguration, this.f153312a);
        ej1 ej1VarM143506a = this.f153314c.m143506a(adConfiguration.m136541a());
        C22902zo c22902zo = this.f153315d;
        c22902zo.getClass();
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarM143601a = c22902zo.m143601a(adConfiguration);
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        ej1Var.m135833b(Boolean.valueOf(adConfiguration.m136577u()), "image_loading_automatically");
        return fj1.m136204a(fj1.m136204a(ej1VarM140384a, ej1VarM143506a), fj1.m136204a(ej1VarM143601a, ej1Var));
    }
}
