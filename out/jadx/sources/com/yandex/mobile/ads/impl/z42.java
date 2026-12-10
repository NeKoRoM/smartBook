package com.yandex.mobile.ads.impl;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class z42 implements q52.InterfaceC22294b {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f161797a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<?> f161798b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final c31 f161799c;

    public /* synthetic */ z42(C21645g3 c21645g3, C21976l7 c21976l7) {
        this(c21645g3, c21976l7, new p21());
    }

    @JvmOverloads
    public z42(@NotNull C21645g3 adConfiguration, @NotNull C21976l7<?> adResponse, @NotNull c31 commonReportDataProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        this.f161797a = adConfiguration;
        this.f161798b = adResponse;
        this.f161799c = commonReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.q52.InterfaceC22294b
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo139969a() {
        Object objM138399E = this.f161798b.m138399E();
        ej1 ej1VarMo134697a = this.f161799c.mo134697a(this.f161798b, this.f161797a, objM138399E instanceof s11 ? (s11) objM138399E : null);
        ej1VarMo134697a.m135833b(dj1.C21482a.f151526a, "adapter");
        ej1VarMo134697a.m135828a(this.f161798b.m138412a());
        return ej1VarMo134697a;
    }
}
