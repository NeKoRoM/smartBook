package com.yandex.div.core.timer;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class TimerController$ticker$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    TimerController$ticker$1(Object obj) {
        super(1, obj, TimerController.class, "updateTimerVariable", "updateTimerVariable(J)V", 0);
    }

    /* JADX INFO: renamed from: M */
    public final void m120665M(long j3) {
        ((TimerController) this.receiver).m120658q(j3);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m120665M(((Number) obj).longValue());
        return Unit.f175455a;
    }
}
