package com.yandex.mobile.ads.impl;

import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.C17678a;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class kt0 implements InterfaceC22220p1 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final ys0<?> f154775a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final jt0 f154776b;

    public kt0(@Nullable ys0<?> ys0Var, @NotNull jt0 mediatedAdapterInfoReportDataProvider) {
        Intrinsics.m151744j(mediatedAdapterInfoReportDataProvider, "mediatedAdapterInfoReportDataProvider");
        this.f154775a = ys0Var;
        this.f154776b = mediatedAdapterInfoReportDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22220p1
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo137069a() {
        ej1 ej1Var = new ej1((Map) null, 3);
        ys0<?> ys0Var = this.f154775a;
        if (ys0Var != null) {
            MediationNetwork mediationNetworkM143334b = ys0Var.m143334b();
            C17678a c17678aM143332a = this.f154775a.m143332a();
            ej1Var.m135833b(mediationNetworkM143334b.getAdapter(), "adapter");
            ej1Var.m135833b(mediationNetworkM143334b.m116055i(), "adapter_parameters");
            this.f154776b.getClass();
            ej1Var.m135831a(new HashMap(jt0.m137846a(c17678aM143332a)));
        }
        return ej1Var.m135832b();
    }
}
