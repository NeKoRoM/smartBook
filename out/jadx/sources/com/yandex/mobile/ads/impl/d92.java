package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class d92 extends Lambda implements Function1<AbstractC22526tv.g, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ h92 f151335b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    d92(h92 h92Var) {
        super(1);
        this.f151335b = h92Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC22526tv.g uiUnit = (AbstractC22526tv.g) obj;
        Intrinsics.m151744j(uiUnit, "uiUnit");
        this.f151335b.f153117a.invoke(new InterfaceC22211ov.f(uiUnit));
        return Unit.f175455a;
    }
}
