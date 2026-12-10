package com.yandex.mobile.ads.impl;

import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
final class f61 extends Lambda implements Function1<fz0, Set<? extends ms0>> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ e61 f152304b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    f61(e61 e61Var) {
        super(1);
        this.f152304b = e61Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        fz0 it = (fz0) obj;
        Intrinsics.m151744j(it, "it");
        this.f152304b.f151843a.getClass();
        return os0.m139533a(it);
    }
}
