package com.arkivanov.mvikotlin.main.store;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [Action] */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultStore$init$2<Action> extends FunctionReferenceImpl implements Function1<Action, Unit> {
    DefaultStore$init$2(Object obj) {
        super(1, obj, DefaultStore.class, "onAction", "onAction(Ljava/lang/Object;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m55316M(Object p2) {
        Intrinsics.m151744j(p2, "p0");
        ((DefaultStore) this.receiver).m55311k(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m55316M(obj);
        return Unit.f175455a;
    }
}
