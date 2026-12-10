package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27384j;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27522d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.x */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleBankCardPaymentOption$2$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {177}, m151443m = "invokeSuspend")
public final class C27711x extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193748l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193749m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ BankCardPaymentOption f193750n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C27421y f193751o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27711x(C27649h2 c27649h2, BankCardPaymentOption bankCardPaymentOption, C27421y c27421y, Continuation continuation) {
        super(1, continuation);
        this.f193749m = c27649h2;
        this.f193750n = bankCardPaymentOption;
        this.f193751o = c27421y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27711x(this.f193749m, this.f193750n, this.f193751o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27711x) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193748l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193749m.f193558c;
            AbstractC27650i.d dVar = new AbstractC27650i.d(new C27522d(this.f193750n.getId(), false, this.f193751o, false, (AbstractC27384j) this.f193749m.f193565k.invoke(this.f193750n), null));
            this.f193748l = 1;
            if (function2.invoke(dVar, this) == objF) {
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
