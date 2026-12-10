package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.p */
/* JADX INFO: loaded from: classes14.dex */
public final class C27809p implements Function2<AbstractC27812s, AbstractC27810q, Out<? extends AbstractC27812s, ? extends AbstractC27810q>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f193974b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193975c;

    /* JADX INFO: renamed from: d */
    public final Function1 f193976d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27816w f193977f;

    public C27809p(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27816w unbindCardUseCase) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(unbindCardUseCase, "unbindCardUseCase");
        this.f193974b = showState;
        this.f193975c = showEffect;
        this.f193976d = source;
        this.f193977f = unbindCardUseCase;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Out.Companion companion;
        Function1 c27805l;
        AbstractC27812s state = (AbstractC27812s) obj;
        AbstractC27810q action = (AbstractC27810q) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AbstractC27812s.c) {
            AbstractC27812s.c cVar = (AbstractC27812s.c) state;
            if (action instanceof AbstractC27810q.a) {
                AbstractC27810q.a aVar = (AbstractC27810q.a) action;
                LinkedCard linkedCard = aVar.f193978a;
                if (linkedCard != null) {
                    return Out.INSTANCE.m167262a(new AbstractC27812s.b(linkedCard), new C27790c(this));
                }
                C27421y c27421y = aVar.f193979b;
                if (c27421y != null) {
                    return Out.INSTANCE.m167262a(new AbstractC27812s.a(c27421y), new C27798e(this));
                }
            }
            return Out.INSTANCE.m167263b(cVar, this.f193976d);
        }
        if (state instanceof AbstractC27812s.a) {
            AbstractC27812s.a aVar2 = (AbstractC27812s.a) state;
            return action instanceof AbstractC27810q.b ? Out.INSTANCE.m167262a(new AbstractC27812s.d(aVar2.f193985a), new C27808o(this)) : Out.INSTANCE.m167263b(aVar2, this.f193976d);
        }
        if (!(state instanceof AbstractC27812s.d)) {
            return Out.INSTANCE.m167263b(state, this.f193976d);
        }
        AbstractC27812s.d dVar = (AbstractC27812s.d) state;
        if (action instanceof AbstractC27810q.b) {
            return Out.INSTANCE.m167262a(new AbstractC27812s.d(dVar.f193988a), new C27801h(this));
        }
        if (action instanceof AbstractC27810q.d) {
            companion = Out.INSTANCE;
            c27805l = new C27803j(this);
        } else {
            if (!(action instanceof AbstractC27810q.c)) {
                return Out.INSTANCE.m167263b(dVar, this.f193976d);
            }
            companion = Out.INSTANCE;
            c27805l = new C27805l(this);
        }
        return companion.m167262a(dVar, c27805l);
    }
}
