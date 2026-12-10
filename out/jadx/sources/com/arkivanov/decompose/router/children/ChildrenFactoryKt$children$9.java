package com.arkivanov.decompose.router.children;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class ChildrenFactoryKt$children$9 extends FunctionReferenceImpl implements Function1<NavEvent<Object>, Unit> {
    ChildrenFactoryKt$children$9(Object obj) {
        super(1, obj, EventProcessor.class, "process", "process(Lcom/arkivanov/decompose/router/children/NavEvent;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m54911M(NavEvent p2) {
        Intrinsics.m151744j(p2, "p0");
        ((EventProcessor) this.receiver).m54930a(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m54911M((NavEvent) obj);
        return Unit.f175455a;
    }
}
