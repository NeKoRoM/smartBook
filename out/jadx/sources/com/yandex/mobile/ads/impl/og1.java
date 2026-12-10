package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class og1 implements InterfaceC21386c3 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22348r1 f156306a;

    public og1(@NotNull InterfaceC22348r1 adBlockCompleteListener) {
        Intrinsics.m151744j(adBlockCompleteListener, "adBlockCompleteListener");
        this.f156306a = adBlockCompleteListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21386c3
    /* JADX INFO: renamed from: a */
    public final void mo134695a() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21386c3
    /* JADX INFO: renamed from: b */
    public final void mo134696b() {
        this.f156306a.mo135872b();
    }
}
