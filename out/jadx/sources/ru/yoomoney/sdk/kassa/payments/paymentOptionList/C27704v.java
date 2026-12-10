package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.v */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleBankCardPaymentOption$1$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {171}, m151443m = "invokeSuspend")
public final class C27704v extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193729l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193730m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ BankCardPaymentOption f193731n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C27421y f193732o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27704v(C27649h2 c27649h2, BankCardPaymentOption bankCardPaymentOption, C27421y c27421y, Continuation continuation) {
        super(1, continuation);
        this.f193730m = c27649h2;
        this.f193731n = bankCardPaymentOption;
        this.f193732o = c27421y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27704v(this.f193730m, this.f193731n, this.f193732o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27704v) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193729l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193730m.f193558c;
            AbstractC27650i.c cVar = new AbstractC27650i.c(this.f193732o.f192815b, this.f193731n.getId());
            this.f193729l = 1;
            if (function2.invoke(cVar, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
