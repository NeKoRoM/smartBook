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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.r0 */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handlePaymentOptionsListSuccess$4", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {312}, m151443m = "invokeSuspend")
public final class C27687r0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193688l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193689m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193690n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27687r0(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193689m = c27649h2;
        this.f193690n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27687r0(this.f193689m, this.f193690n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27687r0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193688l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193689m.f193557b;
            Object state = this.f193690n.getState();
            this.f193688l = 1;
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
