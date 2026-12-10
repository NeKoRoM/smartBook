package com.arkivanov.mvikotlin.core.p039rx.internal;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class BaseSubject$serializer$1<T> extends FunctionReferenceImpl implements Function1<BaseSubject.Event<? extends T>, Unit> {
    BaseSubject$serializer$1(Object obj) {
        super(1, obj, BaseSubject.class, "onEvent", "onEvent(Lcom/arkivanov/mvikotlin/core/rx/internal/BaseSubject$Event;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m55233M(BaseSubject.Event p2) {
        Intrinsics.m151744j(p2, "p0");
        ((BaseSubject) this.receiver).m55223h(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m55233M((BaseSubject.Event) obj);
        return Unit.f175455a;
    }
}
