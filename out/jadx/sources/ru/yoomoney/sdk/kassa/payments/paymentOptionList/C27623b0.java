package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.b0 */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleLoadPaymentOptionListSuccess$1$2", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {283}, m151443m = "invokeSuspend")
public final class C27623b0 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193468l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193469m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27654j.e f193470n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27623b0(C27649h2 c27649h2, AbstractC27654j.e eVar, Continuation continuation) {
        super(1, continuation);
        this.f193469m = c27649h2;
        this.f193470n = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27623b0(this.f193469m, this.f193470n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27623b0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193468l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193469m.f193558c;
            AbstractC27650i.c cVar = new AbstractC27650i.c(null, this.f193470n.f193596a);
            this.f193468l = 1;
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
