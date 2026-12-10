package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.v */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.PaymentAuthBusinessLogic$whenInputCodeProcess$2$1", m151441f = "PaymentAuthBusinessLogic.kt", m151442l = {98}, m151443m = "invokeSuspend")
public final class C27603v extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193401l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27608x0 f193402m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27603v(C27608x0 c27608x0, Continuation continuation) {
        super(1, continuation);
        this.f193402m = c27608x0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27603v(this.f193402m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27603v) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193401l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193402m.f193413c;
            AbstractC27568j.b bVar = AbstractC27568j.b.f193320a;
            this.f193401l = 1;
            if (function2.invoke(bVar, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
