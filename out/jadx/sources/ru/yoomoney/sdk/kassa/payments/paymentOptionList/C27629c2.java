package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.c2 */
/* JADX INFO: loaded from: classes10.dex */
public final class C27629c2 extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193484g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27629c2(C27649h2 c27649h2) {
        super(1);
        this.f193484g = c27649h2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        if (this.f193484g.f193561g.getPaymentMethodTypes().size() == 1) {
            CoreKt.m167226g(invoke, new C27621a2(this.f193484g, null));
        } else {
            CoreKt.m167223d(invoke, new C27625b2(this.f193484g, null));
        }
        return Unit.f175455a;
    }
}
