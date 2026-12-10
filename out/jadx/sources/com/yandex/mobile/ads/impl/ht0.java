package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class ht0 implements InterfaceC22230p7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f153316a;

    public ht0(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f153316a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22230p7
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo136772a() {
        ej1 ej1Var = new ej1(new HashMap(), 2);
        ej1Var.m135833b(this.f153316a.m138424m(), "ad_source");
        ej1Var.m135833b(this.f153316a.m138427p(), "block_id");
        ej1Var.m135833b(this.f153316a.m138427p(), "ad_unit_id");
        ej1Var.m135829a(this.f153316a.m138402H(), "server_log_id");
        ej1Var.m135828a(this.f153316a.m138412a());
        return ej1Var;
    }
}
