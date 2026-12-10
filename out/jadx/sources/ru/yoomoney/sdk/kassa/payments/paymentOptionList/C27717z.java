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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.z */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleBankCardPaymentOption$3$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {195}, m151443m = "invokeSuspend")
public final class C27717z extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193761l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193762m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ BankCardPaymentOption f193763n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27717z(C27649h2 c27649h2, BankCardPaymentOption bankCardPaymentOption, Continuation continuation) {
        super(1, continuation);
        this.f193762m = c27649h2;
        this.f193763n = bankCardPaymentOption;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27717z(this.f193762m, this.f193763n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27717z) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193761l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193762m.f193558c;
            AbstractC27650i.c cVar = new AbstractC27650i.c(null, this.f193763n.getId());
            this.f193761l = 1;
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
