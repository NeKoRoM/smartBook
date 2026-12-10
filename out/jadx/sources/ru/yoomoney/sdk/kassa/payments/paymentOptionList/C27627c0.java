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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.c0 */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleLoadPaymentOptionListSuccess$1$3", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {291}, m151443m = "invokeSuspend")
public final class C27627c0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193478l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193479m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193480n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27627c0(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193479m = c27649h2;
        this.f193480n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27627c0(this.f193479m, this.f193480n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27627c0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193478l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193479m.f193557b;
            Object state = this.f193480n.getState();
            this.f193478l = 1;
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
