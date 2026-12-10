package com.arkivanov.decompose.backhandler;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
/* synthetic */ class ChildBackHandlerKt$child$3 extends FunctionReferenceImpl implements Function0<Unit> {
    ChildBackHandlerKt$child$3(Object obj) {
        super(0, obj, ChildBackHandler.class, "stop", "stop()V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m54646M() {
        ((ChildBackHandler) this.receiver).stop();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m54646M();
        return Unit.f175455a;
    }
}
