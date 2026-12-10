package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.march.CoreKt;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.y */
/* JADX INFO: loaded from: classes9.dex */
public final class C27714y extends Lambda implements Function1<Out.Builder<? extends AbstractC27654j.a, AbstractC27646h>, Unit> {

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C27649h2 f193755g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ BankCardPaymentOption f193756h;

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ C27421y f193757i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27714y(C27649h2 c27649h2, BankCardPaymentOption bankCardPaymentOption, C27421y c27421y) {
        super(1);
        this.f193755g = c27649h2;
        this.f193756h = bankCardPaymentOption;
        this.f193757i = c27421y;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Out.Builder invoke = (Out.Builder) obj;
        Intrinsics.m151744j(invoke, "$this$invoke");
        CoreKt.m167226g(invoke, new C27711x(this.f193755g, this.f193756h, this.f193757i, null));
        CoreKt.m167223d(invoke, this.f193755g.f193559d);
        return Unit.f175455a;
    }
}
