package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x7 */
/* JADX INFO: loaded from: classes6.dex */
public final class C22733x7 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private EnumC22675w7 f160789a = EnumC22675w7.f160427b;

    @NotNull
    /* JADX INFO: renamed from: a */
    public final synchronized EnumC22675w7 m142671a() {
        return this.f160789a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m142672a(@NotNull EnumC22675w7 enumC22675w7) {
        Intrinsics.m151744j(enumC22675w7, "<set-?>");
        this.f160789a = enumC22675w7;
    }
}
