package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class g92 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ h92 f152727b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    g92(h92 h92Var) {
        super(1);
        this.f152727b = h92Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String id = (String) obj;
        Intrinsics.m151744j(id, "id");
        this.f152727b.f153117a.invoke(new InterfaceC22211ov.b(id));
        return Unit.f175455a;
    }
}
