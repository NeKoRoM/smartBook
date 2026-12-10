package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class x11 implements wk1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21645g3 f160714a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final c31 f160715b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final yu0 f160716c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C21976l7<s11> f160717d;

    public /* synthetic */ x11(C21645g3 c21645g3) {
        this(c21645g3, new p21(), new yu0());
    }

    public x11(@NotNull C21645g3 adConfiguration, @NotNull c31 commonReportDataProvider, @NotNull yu0 mediationNetworkReportDataProvider) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        Intrinsics.m151744j(mediationNetworkReportDataProvider, "mediationNetworkReportDataProvider");
        this.f160714a = adConfiguration;
        this.f160715b = commonReportDataProvider;
        this.f160716c = mediationNetworkReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.wk1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo139402a() {
        ej1 ej1Var;
        ej1 ej1Var2 = new ej1((Map) null, 3);
        C21976l7<s11> c21976l7 = this.f160717d;
        if (c21976l7 == null) {
            return ej1Var2;
        }
        ej1 ej1VarM136204a = fj1.m136204a(ej1Var2, this.f160715b.mo134697a(c21976l7, this.f160714a, c21976l7.m138399E()));
        MediationNetwork mediationNetwork = this.f160714a.m136565i();
        this.f160716c.getClass();
        if (mediationNetwork != null) {
            Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
            ej1Var = new ej1(new LinkedHashMap(), 2);
            ej1Var.m135833b(mediationNetwork.getAdapter(), "adapter");
            ej1Var.m135833b(mediationNetwork.m116055i(), "adapter_parameters");
        } else {
            ej1Var = new ej1(new LinkedHashMap(), 2);
            ej1Var.m135833b(dj1.C21482a.f151526a, "adapter");
        }
        return fj1.m136204a(ej1VarM136204a, ej1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m142598a(@Nullable C21976l7<s11> c21976l7) {
        this.f160717d = c21976l7;
    }
}
