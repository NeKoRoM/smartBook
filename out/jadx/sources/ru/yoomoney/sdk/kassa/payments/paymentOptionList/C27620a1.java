package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.a1 */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenContent$3$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED, IronSourceConstants.FIRST_INSTANCE_RESULT, 117}, m151443m = "invokeSuspend")
public final class C27620a1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193464l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193465m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27620a1(C27649h2 c27649h2, Continuation continuation) {
        super(1, continuation);
        this.f193465m = c27649h2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27620a1(this.f193465m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27620a1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193464l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27285c interfaceC27285c = this.f193465m.f193563i;
            this.f193464l = 1;
            if (interfaceC27285c.mo167022a(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    ResultKt.m150695b(obj);
                    return AbstractC27646h.h.f193541a;
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                return (AbstractC27646h) obj;
            }
            ResultKt.m150695b(obj);
        }
        if (this.f193465m.f193561g.getPaymentMethodTypes().size() == 1) {
            Function2 function2 = this.f193465m.f193558c;
            AbstractC27650i.a aVar = AbstractC27650i.a.f193570a;
            this.f193464l = 2;
            if (function2.invoke(aVar, this) == objF) {
                return objF;
            }
            return AbstractC27646h.h.f193541a;
        }
        C27649h2 c27649h2 = this.f193465m;
        InterfaceC27653i2 interfaceC27653i2 = c27649h2.f193560f;
        Amount amount = c27649h2.f193561g.getAmount();
        this.f193464l = 3;
        obj = interfaceC27653i2.mo167113a(amount, null, this);
        if (obj == objF) {
            return objF;
        }
        return (AbstractC27646h) obj;
    }
}
