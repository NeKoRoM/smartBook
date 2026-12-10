package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.metrics.C27321i;
import ru.yoomoney.sdk.kassa.payments.metrics.C27324j;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.l */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C27574l implements Function2<AbstractC27571k, AbstractC27565i, Out<? extends AbstractC27571k, ? extends AbstractC27565i>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f193334b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193335c;

    public C27574l(InterfaceC27313f0 reporter, C27608x0 businessLogic) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        this.f193334b = reporter;
        this.f193335c = businessLogic;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004d  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Pair pairM150704a;
        Object c27321i;
        String str;
        List list;
        AbstractC27571k state = (AbstractC27571k) obj;
        AbstractC27565i action = (AbstractC27565i) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (!Intrinsics.m151739e(action, AbstractC27565i.e.f193307a)) {
            if ((action instanceof AbstractC27565i.g) || (action instanceof AbstractC27565i.a)) {
                c27321i = new C27321i();
            } else {
                pairM150704a = TuplesKt.m150704a(null, null);
            }
            str = (String) pairM150704a.getFirst();
            list = (List) pairM150704a.getSecond();
            if (str != null) {
                this.f193334b.mo167020c(str, list);
            }
            return (Out) this.f193335c.invoke(state, action);
        }
        c27321i = new C27324j();
        pairM150704a = TuplesKt.m150704a("actionPaymentAuthorization", CollectionsKt.m151033e(c27321i));
        str = (String) pairM150704a.getFirst();
        list = (List) pairM150704a.getSecond();
        if (str != null) {
            this.f193334b.mo167020c(str, list);
        }
        return (Out) this.f193335c.invoke(state, action);
    }
}
