package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.x0 */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenContent$1$2", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {101}, m151443m = "invokeSuspend")
public final class C27712x0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193752l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193753m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27712x0(C27649h2 c27649h2, Continuation continuation) {
        super(1, continuation);
        this.f193753m = c27649h2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27712x0(this.f193753m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27712x0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193752l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27649h2 c27649h2 = this.f193753m;
            InterfaceC27653i2 interfaceC27653i2 = c27649h2.f193560f;
            Amount amount = c27649h2.f193561g.getAmount();
            String str = this.f193753m.f193562h;
            this.f193752l = 1;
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
