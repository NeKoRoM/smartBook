package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.s0 */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleProceedWithPaymentMethod$2$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {143}, m151443m = "invokeSuspend")
public final class C27691s0 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193697l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193698m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27691s0(C27649h2 c27649h2, Continuation continuation) {
        super(1, continuation);
        this.f193698m = c27649h2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27691s0(this.f193698m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27691s0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193697l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193698m.f193558c;
            AbstractC27650i.b bVar = AbstractC27650i.b.f193571a;
            this.f193697l = 1;
            if (function2.invoke(bVar, this) == objF) {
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
