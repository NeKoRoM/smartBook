package com.yandex.mobile.ads.impl;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes10.dex */
final class cb1 extends Lambda implements Function1<C22730x4, Boolean> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Set<EnumC22809y4> f150923b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    cb1(Set<? extends EnumC22809y4> set) {
        super(1);
        this.f150923b = set;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        C22730x4 it = (C22730x4) obj;
        Intrinsics.m151744j(it, "it");
        return Boolean.valueOf(this.f150923b.contains(it.m142659a()));
    }
}
