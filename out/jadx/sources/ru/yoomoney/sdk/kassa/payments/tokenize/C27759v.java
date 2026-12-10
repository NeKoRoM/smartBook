package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.v */
/* JADX INFO: loaded from: classes.dex */
public final class C27759v implements Function2<AbstractC27733c, AbstractC27730a, Out<? extends AbstractC27733c, ? extends AbstractC27730a>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f193883b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193884c;

    /* JADX INFO: renamed from: d */
    public final Function1 f193885d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27763z f193886f;

    public C27759v(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27763z tokenizeUseCase) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(tokenizeUseCase, "tokenizeUseCase");
        this.f193883b = showState;
        this.f193884c = showEffect;
        this.f193885d = source;
        this.f193886f = tokenizeUseCase;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Out.Companion companion;
        Function1 c27753p;
        Out.Companion companion2;
        Function1 c27751n;
        AbstractC27733c state = (AbstractC27733c) obj;
        AbstractC27730a action = (AbstractC27730a) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AbstractC27733c.a) {
            return action instanceof AbstractC27730a.d ? Out.INSTANCE.m167262a(new AbstractC27733c.b(((AbstractC27730a.d) action).f193787a), new C27744g(this)) : Out.INSTANCE.m167263b((AbstractC27733c.a) state, this.f193885d);
        }
        if (!(state instanceof AbstractC27733c.b)) {
            if (state instanceof AbstractC27733c.c) {
                return action instanceof AbstractC27730a.d ? Out.INSTANCE.m167262a(new AbstractC27733c.b(((AbstractC27730a.d) action).f193787a), new C27758u(this)) : Out.INSTANCE.m167263b((AbstractC27733c.c) state, this.f193885d);
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27733c.b bVar = (AbstractC27733c.b) state;
        if (!(action instanceof AbstractC27730a.b)) {
            if (action instanceof AbstractC27730a.c) {
                companion2 = Out.INSTANCE;
                c27751n = new C27748k(this);
            } else if (action instanceof AbstractC27730a.a) {
                companion2 = Out.INSTANCE;
                c27751n = new C27751n(this);
            } else {
                if (!(action instanceof AbstractC27730a.f)) {
                    return action instanceof AbstractC27730a.e ? Out.INSTANCE.m167262a(new AbstractC27733c.c(bVar.f193806a, ((AbstractC27730a.e) action).f193788a), new C27755r(this)) : Out.INSTANCE.m167263b(bVar, this.f193885d);
                }
                companion = Out.INSTANCE;
                c27753p = new C27753p(action, this);
            }
            return companion2.m167262a(bVar, c27751n);
        }
        companion = Out.INSTANCE;
        c27753p = new C27746i(action, this);
        return companion.m167262a(bVar, c27753p);
    }
}
