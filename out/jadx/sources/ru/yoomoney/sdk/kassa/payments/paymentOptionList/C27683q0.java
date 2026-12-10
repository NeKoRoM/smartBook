package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.q0 */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handlePaymentOptionsListSuccess$3", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {}, m151443m = "invokeSuspend")
public final class C27683q0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ AbstractC27367a0 f193685l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27683q0(AbstractC27367a0 abstractC27367a0, Continuation continuation) {
        super(1, continuation);
        this.f193685l = abstractC27367a0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27683q0(this.f193685l, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27683q0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        return new AbstractC27646h.m(null, this.f193685l.getId());
    }
}
