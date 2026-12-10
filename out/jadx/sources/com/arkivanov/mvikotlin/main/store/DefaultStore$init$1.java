package com.arkivanov.mvikotlin.main.store;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [Intent] */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultStore$init$1<Intent> extends FunctionReferenceImpl implements Function1<Intent, Unit> {
    DefaultStore$init$1(Object obj) {
        super(1, obj, DefaultStore.class, "onIntent", "onIntent(Ljava/lang/Object;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m55315M(Object p2) {
        Intrinsics.m151744j(p2, "p0");
        ((DefaultStore) this.receiver).m55312l(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m55315M(obj);
        return Unit.f175455a;
    }
}
