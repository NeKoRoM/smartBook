package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.y1 */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenWaitingForAuthState$1$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {258}, m151443m = "invokeSuspend")
public final class C27716y1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193759l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193760m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27716y1(C27649h2 c27649h2, Continuation continuation) {
        super(1, continuation);
        this.f193760m = c27649h2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27716y1(this.f193760m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27716y1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193759l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27649h2 c27649h2 = this.f193760m;
            InterfaceC27653i2 interfaceC27653i2 = c27649h2.f193560f;
            Amount amount = c27649h2.f193561g.getAmount();
            this.f193759l = 1;
            obj = interfaceC27653i2.mo167113a(amount, null, this);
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
