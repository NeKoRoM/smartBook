package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.x0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27608x0 implements Function2<AbstractC27571k, AbstractC27565i, Out<? extends AbstractC27571k, ? extends AbstractC27565i>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f193412b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193413c;

    /* JADX INFO: renamed from: d */
    public final Function1 f193414d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27582n1 f193415f;

    /* JADX INFO: renamed from: g */
    public final InterfaceC27576l1 f193416g;

    public C27608x0(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27582n1 requestPaymentAuthUseCase, InterfaceC27576l1 processPaymentAuthUseCase) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(requestPaymentAuthUseCase, "requestPaymentAuthUseCase");
        Intrinsics.m151744j(processPaymentAuthUseCase, "processPaymentAuthUseCase");
        this.f193412b = showState;
        this.f193413c = showEffect;
        this.f193414d = source;
        this.f193415f = requestPaymentAuthUseCase;
        this.f193416g = processPaymentAuthUseCase;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AbstractC27571k state = (AbstractC27571k) obj;
        AbstractC27565i action = (AbstractC27565i) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (state instanceof AbstractC27571k.d) {
            AbstractC27571k.d dVar = (AbstractC27571k.d) state;
            if (action instanceof AbstractC27565i.h) {
                return Out.INSTANCE.m167262a(dVar, new C27563h0(this, action));
            }
            if (action instanceof AbstractC27565i.j) {
                return Out.INSTANCE.m167262a(new AbstractC27571k.a(((AbstractC27565i.j) action).f193313a), new C27569j0(this));
            }
            if (action instanceof AbstractC27565i.i) {
                return Out.INSTANCE.m167262a(new AbstractC27571k.f(((AbstractC27565i.i) action).f193312a), new C27575l0(this));
            }
            if (action instanceof AbstractC27565i.b) {
                return Out.INSTANCE.m167262a(dVar, new C27581n0(this, action));
            }
            if (action instanceof AbstractC27565i.e) {
                return Out.INSTANCE.m167262a(dVar, new C27587p0(this));
            }
            return action instanceof AbstractC27565i.a ? Out.INSTANCE.m167262a(new AbstractC27571k.f(((AbstractC27565i.a) action).f193302a), new C27593r0(this)) : Out.INSTANCE.m167263b(dVar, this.f193414d);
        }
        if (state instanceof AbstractC27571k.f) {
            return action instanceof AbstractC27565i.h ? Out.INSTANCE.m167262a(AbstractC27571k.d.f193327a, new C27606w0(this, action)) : Out.INSTANCE.m167263b((AbstractC27571k.f) state, this.f193414d);
        }
        if (state instanceof AbstractC27571k.a) {
            AbstractC27571k.a aVar = (AbstractC27571k.a) state;
            if (action instanceof AbstractC27565i.c) {
                return Out.INSTANCE.m167262a(new AbstractC27571k.b(((AbstractC27565i.c) action).f193304a, aVar.f193322a), new C27583o(this, action));
            }
            return action instanceof AbstractC27565i.h ? Out.INSTANCE.m167262a(AbstractC27571k.d.f193327a, new C27592r(this, action)) : Out.INSTANCE.m167263b(aVar, this.f193414d);
        }
        if (!(state instanceof AbstractC27571k.b)) {
            if (state instanceof AbstractC27571k.c) {
                return action instanceof AbstractC27565i.h ? Out.INSTANCE.m167262a(AbstractC27571k.d.f193327a, new C27557f0(this, action)) : Out.INSTANCE.m167263b((AbstractC27571k.c) state, this.f193414d);
            }
            if (state instanceof AbstractC27571k.e) {
                return action instanceof AbstractC27565i.j ? Out.INSTANCE.m167262a(new AbstractC27571k.a(((AbstractC27565i.j) action).f193313a), new C27599t0(this)) : Out.INSTANCE.m167263b((AbstractC27571k.e) state, this.f193414d);
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27571k.b bVar = (AbstractC27571k.b) state;
        if (action instanceof AbstractC27565i.g) {
            return Out.INSTANCE.m167262a(new AbstractC27571k.a(((AbstractC27565i.g) action).f193309a), new C27601u(this, action));
        }
        if (action instanceof AbstractC27565i.e) {
            return Out.INSTANCE.m167262a(bVar, new C27605w(this));
        }
        if (action instanceof AbstractC27565i.a) {
            return Out.INSTANCE.m167262a(new AbstractC27571k.e(bVar.f193324b, ((AbstractC27565i.a) action).f193302a), new C27609y(this));
        }
        if (action instanceof AbstractC27565i.f) {
            return Out.INSTANCE.m167262a(new AbstractC27571k.c(bVar.f193323a, bVar.f193324b), new C27528a0(this));
        }
        return action instanceof AbstractC27565i.d ? Out.INSTANCE.m167262a(new AbstractC27571k.f(((AbstractC27565i.d) action).f193306a), new C27534c0(this)) : Out.INSTANCE.m167263b(bVar, this.f193414d);
    }
}
