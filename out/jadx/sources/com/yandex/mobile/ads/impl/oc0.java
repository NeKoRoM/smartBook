package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class oc0 implements wk1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22013lo f156239a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final yu0 f156240b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C21976l7<String> f156241c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private C21645g3 f156242d;

    public /* synthetic */ oc0() {
        this(new C22013lo(), new yu0());
    }

    @JvmOverloads
    public oc0(@NotNull C22013lo commonReportDataProvider, @NotNull yu0 mediationReportDataProvider) {
        Intrinsics.m151744j(commonReportDataProvider, "commonReportDataProvider");
        Intrinsics.m151744j(mediationReportDataProvider, "mediationReportDataProvider");
        this.f156239a = commonReportDataProvider;
        this.f156240b = mediationReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.wk1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo139402a() {
        ej1 ej1Var;
        ej1 ej1Var2 = new ej1(new HashMap(), 2);
        C21976l7<String> c21976l7 = this.f156241c;
        C21645g3 c21645g3 = this.f156242d;
        if (c21976l7 == null || c21645g3 == null) {
            return ej1Var2;
        }
        ej1 ej1VarM136204a = fj1.m136204a(ej1Var2, this.f156239a.m138622a(c21976l7, c21645g3));
        MediationNetwork mediationNetwork = c21645g3.m136565i();
        this.f156240b.getClass();
        if (mediationNetwork != null) {
            Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
            ej1Var = new ej1(new LinkedHashMap(), 2);
            ej1Var.m135833b(mediationNetwork.getAdapter(), "adapter");
            ej1Var.m135833b(mediationNetwork.m116055i(), "adapter_parameters");
        } else {
            ej1Var = new ej1(new LinkedHashMap(), 2);
            ej1Var.m135833b(dj1.C21482a.f151526a, "adapter");
        }
        ej1 ej1VarM136204a2 = fj1.m136204a(ej1VarM136204a, ej1Var);
        ej1VarM136204a2.m135833b(c21976l7.m138403I().mo138965a().m138969a(), "size_type");
        ej1VarM136204a2.m135833b(Integer.valueOf(c21976l7.m138403I().getWidth()), "width");
        ej1VarM136204a2.m135833b(Integer.valueOf(c21976l7.m138403I().getHeight()), "height");
        return ej1VarM136204a2;
    }

    /* JADX INFO: renamed from: a */
    public final void m139403a(@NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        this.f156242d = adConfiguration;
    }

    /* JADX INFO: renamed from: a */
    public final void m139404a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f156241c = adResponse;
    }
}
