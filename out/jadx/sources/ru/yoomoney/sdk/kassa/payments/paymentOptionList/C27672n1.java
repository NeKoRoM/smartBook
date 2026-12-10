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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.n1 */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenShowUnbindingAlertState$1$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {319}, m151443m = "invokeSuspend")
public final class C27672n1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193658l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193659m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193660n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27672n1(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193659m = c27649h2;
        this.f193660n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27672n1(this.f193659m, this.f193660n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27672n1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193658l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193659m.f193557b;
            Object state = this.f193660n.getState();
            this.f193658l = 1;
            obj = function2.invoke(state, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
