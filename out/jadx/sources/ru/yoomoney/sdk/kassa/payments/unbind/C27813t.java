package ru.yoomoney.sdk.kassa.payments.unbind;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.metrics.C27309e;
import ru.yoomoney.sdk.kassa.payments.metrics.C27312f;
import ru.yoomoney.sdk.kassa.payments.metrics.C27353x;
import ru.yoomoney.sdk.kassa.payments.metrics.C27355y;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.t */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C27813t implements Function2<AbstractC27812s, AbstractC27810q, Out<? extends AbstractC27812s, ? extends AbstractC27810q>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f193989b;

    /* JADX INFO: renamed from: c */
    public final Function2 f193990c;

    public C27813t(InterfaceC27313f0 reporter, C27809p businessLogic) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        this.f193989b = reporter;
        this.f193990c = businessLogic;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0058  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str;
        Pair pairM150704a;
        Object c27312f;
        String str2;
        List list;
        AbstractC27812s state = (AbstractC27812s) obj;
        AbstractC27810q action = (AbstractC27810q) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        if (action instanceof AbstractC27810q.a) {
            str = "screenUnbindCard";
            c27312f = ((AbstractC27810q.a) action).f193979b != null ? new C27353x() : new C27355y();
        } else {
            str = "actionUnbindBankCard";
            if (!(action instanceof AbstractC27810q.c)) {
                if (action instanceof AbstractC27810q.d) {
                    c27312f = new C27312f();
                } else {
                    pairM150704a = TuplesKt.m150704a(null, null);
                }
                str2 = (String) pairM150704a.getFirst();
                list = (List) pairM150704a.getSecond();
                if (str2 != null) {
                    this.f193989b.mo167020c(str2, list);
                }
                return (Out) this.f193990c.invoke(state, action);
            }
            c27312f = new C27309e();
        }
        pairM150704a = TuplesKt.m150704a(str, CollectionsKt.m151033e(c27312f));
        str2 = (String) pairM150704a.getFirst();
        list = (List) pairM150704a.getSecond();
        if (str2 != null) {
            this.f193989b.mo167020c(str2, list);
        }
        return (Out) this.f193990c.invoke(state, action);
    }
}
