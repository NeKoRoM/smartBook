package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackDispatcher;
import com.arkivanov.essenty.backhandler.BackEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultChildBackHandler$parentCallback$2 extends FunctionReferenceImpl implements Function1<BackEvent, Unit> {
    DefaultChildBackHandler$parentCallback$2(Object obj) {
        super(1, obj, BackDispatcher.class, "progressPredictiveBack", "progressPredictiveBack(Lcom/arkivanov/essenty/backhandler/BackEvent;)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m54654M(BackEvent p2) {
        Intrinsics.m151744j(p2, "p0");
        ((BackDispatcher) this.receiver).mo55096f(p2);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m54654M((BackEvent) obj);
        return Unit.f175455a;
    }
}
