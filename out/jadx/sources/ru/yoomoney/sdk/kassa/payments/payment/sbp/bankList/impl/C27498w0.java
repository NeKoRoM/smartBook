package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.w0 */
/* JADX INFO: loaded from: classes14.dex */
public final class C27498w0 extends Lambda implements Function1<Out.Builder<? extends AbstractC27440c.h, AbstractC27438a>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27446b1 f193052g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27498w0(C27446b1 c27446b1) {
        super(1);
        this.f193052g = c27446b1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167223d(invoke, new C27496v0(this.f193052g, invoke, null));
        return Unit.f175455a;
    }
}
