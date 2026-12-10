package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.l */
/* JADX INFO: loaded from: classes14.dex */
public final class C27055l implements Function2<AbstractC27059p, AbstractC27056m, Out<? extends AbstractC27059p, ? extends AbstractC27056m>> {

    /* JADX INFO: renamed from: b */
    public final Function2 f191852b;

    /* JADX INFO: renamed from: c */
    public final Function2 f191853c;

    /* JADX INFO: renamed from: d */
    public final Function1 f191854d;

    /* JADX INFO: renamed from: f */
    public final InterfaceC27064u f191855f;

    /* JADX INFO: renamed from: g */
    public final String f191856g;

    /* JADX INFO: renamed from: h */
    public final String f191857h;

    public C27055l(Function2 showState, Function2 showEffect, Function1 source, InterfaceC27064u sberPayConfirmationInteractor, String confirmationData, String shopId) {
        Intrinsics.m151744j(showState, "showState");
        Intrinsics.m151744j(showEffect, "showEffect");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(sberPayConfirmationInteractor, "sberPayConfirmationInteractor");
        Intrinsics.m151744j(confirmationData, "confirmationData");
        Intrinsics.m151744j(shopId, "shopId");
        this.f191852b = showState;
        this.f191853c = showEffect;
        this.f191854d = source;
        this.f191855f = sberPayConfirmationInteractor;
        this.f191856g = confirmationData;
        this.f191857h = shopId;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AbstractC27059p state = (AbstractC27059p) obj;
        AbstractC27056m action = (AbstractC27056m) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!(state instanceof AbstractC27059p.b)) {
            if (state instanceof AbstractC27059p.a) {
                return action instanceof AbstractC27056m.b ? Out.INSTANCE.m167262a(AbstractC27059p.b.f191871a, new C27045c(this)) : Out.INSTANCE.m167263b((AbstractC27059p.a) state, this.f191854d);
            }
            throw new NoWhenBranchMatchedException();
        }
        AbstractC27059p.b bVar = (AbstractC27059p.b) state;
        if (action instanceof AbstractC27056m.a) {
            return Out.INSTANCE.m167262a(bVar, new C27048e(this));
        }
        if (action instanceof AbstractC27056m.d) {
            return Out.INSTANCE.m167262a(bVar, new C27050g(this, action));
        }
        if (action instanceof AbstractC27056m.c) {
            return Out.INSTANCE.m167262a(new AbstractC27059p.a(((AbstractC27056m.c) action).f191860a), new C27052i(this));
        }
        return action instanceof AbstractC27056m.e ? Out.INSTANCE.m167262a(bVar, new C27054k(this)) : Out.INSTANCE.m167263b(bVar, this.f191854d);
    }
}
