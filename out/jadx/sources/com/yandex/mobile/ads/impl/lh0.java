package com.yandex.mobile.ads.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class lh0 implements q52.InterfaceC22293a {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22732x6 f155126a;

    public lh0(@NotNull C22577uq coreInstreamAdBreak) {
        Intrinsics.m151744j(coreInstreamAdBreak, "coreInstreamAdBreak");
        this.f155126a = new C22732x6(coreInstreamAdBreak.m141647a());
    }

    @Override // com.yandex.mobile.ads.impl.q52.InterfaceC22293a
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> mo138581a() {
        ej1 ej1Var = new ej1((Map) null, 3);
        ej1Var.m135833b(EnumC21747hq.f153296i.m137087a(), "ad_type");
        ej1Var.m135833b(this.f155126a.m142667d(), "page_id");
        ej1Var.m135833b(this.f155126a.m142665b(), "category_id");
        ej1Var.m135833b(this.f155126a.m142666c(), "imp_id");
        return ej1Var.m135832b();
    }
}
