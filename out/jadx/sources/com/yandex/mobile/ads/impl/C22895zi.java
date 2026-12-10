package com.yandex.mobile.ads.impl;

import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zi */
/* JADX INFO: loaded from: classes4.dex */
public final class C22895zi {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static ej1 m143577a(@Nullable C21279aj c21279aj) {
        EnumC21747hq enumC21747hqM134000a;
        ej1 ej1Var = new ej1((Map) null, 3);
        ej1Var.m135829a((c21279aj == null || (enumC21747hqM134000a = c21279aj.m134000a()) == null) ? null : enumC21747hqM134000a.m137087a(), "ad_type");
        ej1Var.m135829a(c21279aj != null ? c21279aj.m134001b() : null, "parameters");
        ms1 ms1VarM134002c = c21279aj != null ? c21279aj.m134002c() : null;
        if (ms1VarM134002c != null) {
            ej1Var.m135833b(ms1VarM134002c.mo138965a().m138969a(), "size_type");
            ej1Var.m135833b(Integer.valueOf(ms1VarM134002c.getWidth()), "width");
            ej1Var.m135833b(Integer.valueOf(ms1VarM134002c.getHeight()), "height");
        }
        return ej1Var;
    }
}
