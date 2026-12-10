package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.metrics.InterfaceC27313f0;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.a */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C27441a implements Function2<AbstractC27440c, AbstractC27438a, Out<? extends AbstractC27440c, ? extends AbstractC27438a>> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC27313f0 f192902b;

    /* JADX INFO: renamed from: c */
    public final Function2 f192903c;

    public C27441a(InterfaceC27313f0 reporter, C27446b1 businessLogic) {
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(businessLogic, "businessLogic");
        this.f192902b = reporter;
        this.f192903c = businessLogic;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x004c A[SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Pair pairM150704a;
        String str;
        String str2;
        AbstractC27440c state = (AbstractC27440c) obj;
        AbstractC27438a action = (AbstractC27438a) obj2;
        Intrinsics.m151744j(state, "state");
        Intrinsics.m151744j(action, "action");
        boolean z2 = action instanceof AbstractC27438a.n;
        if (z2 && (state instanceof AbstractC27440c.h)) {
            str = "actionSelectPriorityBank";
        } else if (z2 && (state instanceof AbstractC27440c.c)) {
            str = "actionSelectOrdinaryBank";
        } else {
            if (!(action instanceof AbstractC27438a.g)) {
                if ((action instanceof AbstractC27438a.j) && ((state instanceof AbstractC27440c.i) || (state instanceof AbstractC27440c.d))) {
                    str = "actionSBPConfirmation";
                } else {
                    pairM150704a = TuplesKt.m150704a(null, null);
                }
                for (Pair pair : CollectionsKt.m151033e(pairM150704a)) {
                    str2 = (String) pair.m150681e();
                    if (str2 != null) {
                        this.f192902b.mo167020c(str2, (List) pair.m150682f());
                    }
                }
                return (Out) this.f192903c.invoke(state, action);
            }
            str = "actionShowFullList";
        }
        pairM150704a = TuplesKt.m150704a(str, null);
        while (r0.hasNext()) {
            str2 = (String) pair.m150681e();
            if (str2 != null) {
                this.f192902b.mo167020c(str2, (List) pair.m150682f());
            }
        }
        return (Out) this.f192903c.invoke(state, action);
    }
}
