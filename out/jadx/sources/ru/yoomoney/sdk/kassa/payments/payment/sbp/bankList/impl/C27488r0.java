package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.r0 */
/* JADX INFO: loaded from: classes13.dex */
public final class C27488r0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27440c.h, AbstractC27438a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27446b1 f193032g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27488r0(C27446b1 c27446b1) {
        super(1);
        this.f193032g = c27446b1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, this.f193032g.f192914d);
        CoreKt.m167226g(invoke, new C27486q0(this.f193032g, null));
        return Unit.f175455a;
    }
}
