package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27309e;
import ru.yoomoney.sdk.kassa.payments.metrics.C27312f;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.k */
/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class C27658k implements Function2<AbstractC27654j, AbstractC27646h, Out<? extends AbstractC27654j, ? extends AbstractC27646h>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f193616b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193617c;

    /* JADX INFO: renamed from: d */
    public final Function0 f193618d;

    /* JADX INFO: renamed from: f */
    public final Function0 f193619f;

    public C27658k(InterfaceC27313f0 reporter, C27649h2 businessLogic, C27305c1 getUserAuthType, C27346t0 getTokenizeScheme) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        Intrinsics.m151744j(getUserAuthType, "getUserAuthType");
        Intrinsics.m151744j(getTokenizeScheme, "getTokenizeScheme");
        this.f193616b = reporter;
        this.f193617c = businessLogic;
        this.f193618d = getUserAuthType;
        this.f193619f = getTokenizeScheme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC27313f0 interfaceC27313f0;
        Object c27312f;
        List listE;
        AbstractC27654j state = (AbstractC27654j) obj;
        AbstractC27646h action = (AbstractC27646h) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (action instanceof AbstractC27646h.e) {
            AbstractC27336o0 abstractC27336o0 = (AbstractC27336o0) this.f193619f.invoke();
            if (abstractC27336o0 == null || (listE = CollectionsKt.m151045q(this.f193618d.invoke(), abstractC27336o0)) == null) {
                listE = CollectionsKt.m151033e(this.f193618d.invoke());
            }
            this.f193616b.mo167020c("screenError", listE);
        } else if (action instanceof AbstractC27646h.f) {
            this.f193616b.mo167020c("screenPaymentOptions", CollectionsKt.m151033e(this.f193618d.invoke()));
        } else {
            if (action instanceof AbstractC27646h.n) {
                interfaceC27313f0 = this.f193616b;
                c27312f = new C27309e();
            } else if (action instanceof AbstractC27646h.o) {
                interfaceC27313f0 = this.f193616b;
                c27312f = new C27312f();
            }
            interfaceC27313f0.mo167020c("actionUnbindBankCard", CollectionsKt.m151033e(c27312f));
        }
        return (Out) this.f193617c.invoke(state, action);
    }
}
