package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27414t0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.m */
/* JADX INFO: loaded from: classes14.dex */
public final class C27082m implements Function2<AbstractC27085p, AbstractC27083n, Out<? extends AbstractC27085p, ? extends AbstractC27083n>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f191949b;

    /* JADX INFO: renamed from: c */
    public final Function2 f191950c;

    /* JADX INFO: renamed from: d */
    public final Function1 f191951d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27089t f191952f;

    public C27082m(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27089t paymentDetailsUseCase) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(paymentDetailsUseCase, "paymentDetailsUseCase");
        this.f191949b = showState;
        this.f191950c = showEffect;
        this.f191951d = source;
        this.f191952f = paymentDetailsUseCase;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Throwable th;
        AbstractC27085p state = (AbstractC27085p) obj;
        AbstractC27083n action = (AbstractC27083n) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!(state instanceof AbstractC27085p.a)) {
            if (state instanceof AbstractC27085p.b) {
                return action instanceof AbstractC27083n.a ? Out.INSTANCE.m167262a(AbstractC27085p.a.f191965a, new C27072c(this, (AbstractC27083n.a) action)) : Out.INSTANCE.m167263b((AbstractC27085p.b) state, this.f191951d);
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27085p.a aVar = (AbstractC27085p.a) state;
        if (action instanceof AbstractC27083n.a) {
            return Out.INSTANCE.m167262a(AbstractC27085p.a.f191965a, new C27072c(this, (AbstractC27083n.a) action));
        }
        if (action instanceof AbstractC27083n.c) {
            return Out.INSTANCE.m167262a(aVar, new C27081l(this, action));
        }
        if (action instanceof AbstractC27083n.e) {
            AbstractC27083n.e eVar = (AbstractC27083n.e) action;
            return eVar.f191961d == EnumC27414t0.FINISHED ? Out.INSTANCE.m167262a(AbstractC27085p.a.f191965a, new C27074e(this)) : Out.INSTANCE.m167262a(AbstractC27085p.a.f191965a, new C27076g(this, eVar));
        }
        if (action instanceof AbstractC27083n.d) {
            th = ((AbstractC27083n.d) action).f191957a;
        } else {
            if (!(action instanceof AbstractC27083n.b)) {
                return Out.INSTANCE.m167263b(aVar, this.f191951d);
            }
            th = ((AbstractC27083n.b) action).f191954a;
        }
        return Out.INSTANCE.m167262a(new AbstractC27085p.b(th), new C27078i(this));
    }
}
