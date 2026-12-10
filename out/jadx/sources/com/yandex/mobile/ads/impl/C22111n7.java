package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.n7 */
/* JADX INFO: loaded from: classes.dex */
public final class C22111n7<T> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final AbstractC21410ci.a<T> f155812a;

    public C22111n7(@NotNull AbstractC21410ci.a<T> responseReportDataProvider) {
        Intrinsics.m151744j(responseReportDataProvider, "responseReportDataProvider");
        this.f155812a = responseReportDataProvider;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 m139040a(int i3, @NotNull C21645g3 adConfiguration, @Nullable kk1 kk1Var) {
        String str;
        C21976l7 c21976l7;
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        ej1 ej1VarMo134939a = this.f155812a.mo134939a(kk1Var, adConfiguration);
        ms1 ms1VarM136574r = adConfiguration.m136574r();
        if (ms1VarM136574r != null) {
            ej1VarMo134939a.m135833b(ms1VarM136574r.mo138965a().m138969a(), "size_type");
            ej1VarMo134939a.m135833b(Integer.valueOf(ms1VarM136574r.getWidth()), "width");
            ej1VarMo134939a.m135833b(Integer.valueOf(ms1VarM136574r.getHeight()), "height");
        }
        ej1VarMo134939a.m135833b(Integer.valueOf(i3), i3 == -1 ? "error_code" : "code");
        if (kk1Var == null || (c21976l7 = (C21976l7) kk1Var.f154708a) == null) {
            str = "empty";
        } else if (c21976l7.m138396B() != null) {
            str = "mediation";
        } else if (c21976l7.m138399E() != null) {
            str = "ad";
        } else {
            str = "empty";
        }
        ej1VarMo134939a.m135833b(str, "response_type");
        if (kk1Var != null) {
            C21976l7 c21976l8 = (C21976l7) kk1Var.f154708a;
            ej1VarMo134939a.m135828a(c21976l8 != null ? c21976l8.m138412a() : null);
        }
        return ej1VarMo134939a;
    }
}
