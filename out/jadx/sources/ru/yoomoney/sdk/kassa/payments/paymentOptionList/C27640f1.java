package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.f1 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenLoading$1$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {76}, m151443m = "invokeSuspend")
public final class C27640f1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193512l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193513m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27640f1(C27649h2 c27649h2, Continuation continuation) {
        super(1, continuation);
        this.f193513m = c27649h2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27640f1(this.f193513m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27640f1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193512l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27649h2 c27649h2 = this.f193513m;
            InterfaceC27653i2 interfaceC27653i2 = c27649h2.f193560f;
            Amount amount = c27649h2.f193561g.getAmount();
            String str = this.f193513m.f193562h;
            this.f193512l = 1;
            obj = interfaceC27653i2.mo167113a(amount, str, this);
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
