package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
final class e92 extends Lambda implements Function1<String, Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ h92 f151878b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    e92(h92 h92Var) {
        super(1);
        this.f151878b = h92Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String message = (String) obj;
        Intrinsics.m151744j(message, "message");
        this.f151878b.f153117a.invoke(new InterfaceC22211ov.h(message));
        return Unit.f175455a;
    }
}
