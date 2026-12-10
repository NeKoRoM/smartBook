package com.arkivanov.decompose.backhandler;

import com.arkivanov.essenty.backhandler.BackDispatcher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class DefaultChildBackHandler$parentCallback$3 extends FunctionReferenceImpl implements Function0<Unit> {
    DefaultChildBackHandler$parentCallback$3(Object obj) {
        super(0, obj, BackDispatcher.class, "cancelPredictiveBack", "cancelPredictiveBack()V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m54655M() {
        ((BackDispatcher) this.receiver).mo55098h();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m54655M();
        return Unit.f175455a;
    }
}
