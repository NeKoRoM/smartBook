package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.unbind.InterfaceC27702a;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.p1 */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenShowUnbindingAlertState$2$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {322}, m151443m = "invokeSuspend")
public final class C27680p1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193679l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193680m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193681n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27680p1(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193680m = c27649h2;
        this.f193681n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27680p1(this.f193680m, this.f193681n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27680p1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193679l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27702a interfaceC27702a = this.f193680m.f193564j;
            String str = ((AbstractC27654j.b) this.f193681n.getState()).f193592f;
            this.f193679l = 1;
            obj = interfaceC27702a.mo167140a(str, this);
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
