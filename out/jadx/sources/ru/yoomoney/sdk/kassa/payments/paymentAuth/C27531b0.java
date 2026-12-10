package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.b0 */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.PaymentAuthBusinessLogic$whenInputCodeProcess$5$1", m151441f = "PaymentAuthBusinessLogic.kt", m151442l = {108}, m151443m = "invokeSuspend")
public final class C27531b0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27565i>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193219l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27608x0 f193220m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193221n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27531b0(C27608x0 c27608x0, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193220m = c27608x0;
        this.f193221n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27531b0(this.f193220m, this.f193221n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27531b0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193219l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193220m.f193412b;
            Object state = this.f193221n.getState();
            this.f193219l = 1;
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
