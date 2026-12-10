package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class gn1 implements InterfaceC22230p7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f152862a;

    public gn1(@NotNull C21976l7<?> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        this.f152862a = adResponse;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22230p7
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo136772a() {
        ej1 ej1Var = new ej1((Map) null, 3);
        ej1Var.m135833b(this.f152862a.m138424m(), "ad_source");
        ej1Var.m135833b(this.f152862a.m138426o(), "ad_type_format");
        ej1Var.m135833b(this.f152862a.m138427p(), "block_id");
        ej1Var.m135833b(this.f152862a.m138427p(), "ad_unit_id");
        ej1Var.m135833b(this.f152862a.m138398D(), "product_type");
        ej1Var.m135829a(this.f152862a.m138402H(), "server_log_id");
        ej1Var.m135833b(this.f152862a.m138403I().mo138965a().m138969a(), "size_type");
        ej1Var.m135833b(Integer.valueOf(this.f152862a.m138403I().getWidth()), "width");
        ej1Var.m135833b(Integer.valueOf(this.f152862a.m138403I().getHeight()), "height");
        ej1Var.m135828a(this.f152862a.m138412a());
        return ej1Var;
    }
}
