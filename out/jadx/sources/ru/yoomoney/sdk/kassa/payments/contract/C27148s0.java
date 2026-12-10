package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.extensions.C27266g;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27336o0;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.s0 */
/* JADX INFO: loaded from: classes.dex */
public final class C27148s0 extends Lambda implements Function2<AbstractC27367a0, C27421y, AbstractC27336o0> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27140o0 f192217g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27148s0(C27140o0 c27140o0) {
        super(2);
        this.f192217g = c27140o0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AbstractC27367a0 paymentOption = (AbstractC27367a0) obj;
        Intrinsics.m151744j(paymentOption, "paymentOption");
        return C27266g.m167003b(paymentOption, this.f192217g.f192188d, (C27421y) obj2);
    }
}
