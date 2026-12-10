package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.s */
/* JADX INFO: loaded from: classes2.dex */
public final class C27489s extends Lambda implements Function1<Out.Builder<? extends AbstractC27440c.c, AbstractC27438a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27446b1 f193033g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ AbstractC27440c.c f193034h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27489s(C27446b1 c27446b1, AbstractC27440c.c cVar) {
        super(1);
        this.f193033g = c27446b1;
        this.f193034h = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, this.f193033g.f192914d);
        AbstractC27440c.c cVar = this.f193034h;
        if (cVar.f192886b) {
            CoreKt.m167223d(invoke, new C27485q(this.f193033g, cVar, null));
        } else {
            CoreKt.m167226g(invoke, new C27487r(this.f193033g, null));
        }
        return Unit.f175455a;
    }
}
