package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.u1 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenShowUnbindingAlertState$4$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {333}, m151443m = "invokeSuspend")
public final class C27700u1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193718l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193719m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ C27421y f193720n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27700u1(C27649h2 c27649h2, C27421y c27421y, Continuation continuation) {
        super(1, continuation);
        this.f193719m = c27649h2;
        this.f193720n = c27421y;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27700u1(this.f193719m, this.f193720n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27700u1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193718l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193719m.f193558c;
            AbstractC27650i.e eVar = new AbstractC27650i.e(this.f193720n);
            this.f193718l = 1;
            if (function2.invoke(eVar, this) == objF) {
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
