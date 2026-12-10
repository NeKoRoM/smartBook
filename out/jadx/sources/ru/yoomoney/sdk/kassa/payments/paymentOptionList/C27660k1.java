package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.logout.InterfaceC27285c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.k1 */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenLoading$4$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {86}, m151443m = "invokeSuspend")
public final class C27660k1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193623l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193624m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27660k1(C27649h2 c27649h2, Continuation continuation) {
        super(1, continuation);
        this.f193624m = c27649h2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27660k1(this.f193624m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27660k1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193623l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27285c interfaceC27285c = this.f193624m.f193563i;
            this.f193623l = 1;
            if (interfaceC27285c.mo167022a(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return AbstractC27646h.h.f193541a;
    }
}
