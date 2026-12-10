package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.r1 */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenShowUnbindingAlertState$3$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {326}, m151443m = "invokeSuspend")
public final class C27688r1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193691l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193692m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193693n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27688r1(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193692m = c27649h2;
        this.f193693n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27688r1(this.f193692m, this.f193693n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27688r1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193691l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193692m.f193558c;
            AbstractC27650i.h hVar = new AbstractC27650i.h(((AbstractC27654j.b) this.f193693n.getState()).f193588b);
            this.f193691l = 1;
            if (function2.invoke(hVar, this) == objF) {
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
