package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class r21 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f157534a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f157535b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21976l7<?> f157536c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final s11 f157537d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final c31 f157538e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private z21 f157539f;

    @JvmOverloads
    public r21(@NotNull C21645g3 adConfiguration, @NotNull String responseNativeType, @NotNull C21976l7<?> adResponse, @NotNull s11 nativeAdResponse, @NotNull c31 nativeCommonReportDataProvider, @Nullable z21 z21Var) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdResponse, "nativeAdResponse");
        Intrinsics.m151744j(nativeCommonReportDataProvider, "nativeCommonReportDataProvider");
        this.f157534a = adConfiguration;
        this.f157535b = responseNativeType;
        this.f157536c = adResponse;
        this.f157537d = nativeAdResponse;
        this.f157538e = nativeCommonReportDataProvider;
        this.f157539f = z21Var;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m140223a() {
        ej1 ej1VarMo134697a = this.f157538e.mo134697a(this.f157536c, this.f157534a, this.f157537d);
        z21 z21Var = this.f157539f;
        if (z21Var != null) {
            ej1VarMo134697a.m135833b(z21Var.m143485a(), "bind_type");
        }
        ej1VarMo134697a.m135829a(this.f157535b, "native_ad_type");
        ms1 ms1VarM136574r = this.f157534a.m136574r();
        if (ms1VarM136574r != null) {
            ej1VarMo134697a.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
            ej1VarMo134697a.m135833b(Integer.valueOf(ms1VarM136574r.getWidth()), "width");
            ej1VarMo134697a.m135833b(Integer.valueOf(ms1VarM136574r.getHeight()), "height");
        }
        ej1VarMo134697a.m135828a(this.f157536c.m138412a());
        return ej1VarMo134697a;
    }

    /* JADX INFO: renamed from: a */
    public final void m140224a(@NotNull z21 bindType) {
        Intrinsics.m151744j(bindType, "bindType");
        this.f157539f = bindType;
    }
}
