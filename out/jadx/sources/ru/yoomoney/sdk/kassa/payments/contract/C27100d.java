package ru.yoomoney.sdk.kassa.payments.contract;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentParameters;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27310e0;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27322i0;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27305c1;
import ru.yoomoney.sdk.kassa.payments.metrics.C27316g0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27319h0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27325j0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27328k0;
import ru.yoomoney.sdk.kassa.payments.metrics.C27346t0;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.payment.selectOption.C27518a;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.d */
/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class C27100d implements Function2<AbstractC27097c, AbstractC27091a, Out<? extends AbstractC27097c, ? extends AbstractC27091a>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f192031b;

    /* JADX INFO: renamed from: c */
    public final Function2 f192032c;

    /* JADX INFO: renamed from: d */
    public final Function0 f192033d;

    /* JADX INFO: renamed from: f */
    public final PaymentParameters f192034f;

    /* JADX INFO: renamed from: g */
    public final C27346t0 f192035g;

    /* JADX INFO: renamed from: h */
    public final Function2 f192036h;

    public C27100d(InterfaceC27313f0 reporter, C27110e businessLogic, C27305c1 getUserAuthType, PaymentParameters paymentParameters, C27346t0 tokenizeSchemeParamProvider, C27148s0 getTokenizeScheme) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        Intrinsics.m151744j(getUserAuthType, "getUserAuthType");
        Intrinsics.m151744j(paymentParameters, "paymentParameters");
        Intrinsics.m151744j(tokenizeSchemeParamProvider, "tokenizeSchemeParamProvider");
        Intrinsics.m151744j(getTokenizeScheme, "getTokenizeScheme");
        this.f192031b = reporter;
        this.f192032c = businessLogic;
        this.f192033d = getUserAuthType;
        this.f192034f = paymentParameters;
        this.f192035g = tokenizeSchemeParamProvider;
        this.f192036h = getTokenizeScheme;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Pair pairM150704a;
        AbstractC27322i0 c27316g0;
        AbstractC27097c state = (AbstractC27097c) obj;
        AbstractC27091a action = (AbstractC27091a) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        List<Pair> listE = null;
        if (Intrinsics.m151739e(action, AbstractC27091a.f.f192002a)) {
            listE = CollectionsKt.m151033e(TuplesKt.m150704a("actionLogout", null));
        } else if (action instanceof AbstractC27091a.e) {
            Function2 function2 = this.f192036h;
            C27518a c27518a = ((AbstractC27091a.e) action).f192001a;
            listE = CollectionsKt.m151033e(TuplesKt.m150704a("screenPaymentContract", CollectionsKt.m151045q(this.f192033d.invoke(), function2.invoke(c27518a.f193119a, c27518a.f193120b))));
        } else {
            if (action instanceof AbstractC27091a.d) {
                AbstractC27336o0 abstractC27336o0 = this.f192035g.f192683b;
                if (abstractC27336o0 != null) {
                    AbstractC27310e0[] abstractC27310e0Arr = new AbstractC27310e0[3];
                    abstractC27310e0Arr[0] = this.f192033d.invoke();
                    abstractC27310e0Arr[1] = abstractC27336o0;
                    PaymentParameters parameters = this.f192034f;
                    Intrinsics.m151744j(parameters, "parameters");
                    int i3 = C27325j0.f192663a[parameters.getSavePaymentMethod().ordinal()];
                    if (i3 == 1) {
                        c27316g0 = new C27316g0();
                    } else if (i3 == 2) {
                        c27316g0 = new C27319h0();
                    } else {
                        if (i3 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        c27316g0 = new C27328k0();
                    }
                    abstractC27310e0Arr[2] = c27316g0;
                    pairM150704a = TuplesKt.m150704a("screenErrorContract", CollectionsKt.m151045q(abstractC27310e0Arr));
                }
            } else {
                pairM150704a = TuplesKt.m150704a(null, null);
            }
            listE = CollectionsKt.m151033e(pairM150704a);
        }
        if (listE != null) {
            for (Pair pair : listE) {
                String str = (String) pair.m150681e();
                if (str != null) {
                    this.f192031b.mo167020c(str, (List) pair.m150682f());
                }
            }
        }
        return (Out) this.f192032c.invoke(state, action);
    }
}
