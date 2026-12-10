package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class th0 implements q52.InterfaceC22294b {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final l42 f158776a;

    @JvmOverloads
    public th0(@NotNull tj0 videoAd, @NotNull l42 infoDataProvider) {
        Intrinsics.m151744j(videoAd, "videoAd");
        Intrinsics.m151744j(infoDataProvider, "infoDataProvider");
        this.f158776a = infoDataProvider;
    }

    @Override // com.yandex.mobile.ads.impl.q52.InterfaceC22294b
    @NotNull
    /* JADX INFO: renamed from: a */
    public final ej1 mo139969a() {
        ej1 ej1Var = new ej1(new LinkedHashMap(), 2);
        ej1Var.m135833b(this.f158776a.m138382a(), "product_type");
        return ej1Var;
    }
}
