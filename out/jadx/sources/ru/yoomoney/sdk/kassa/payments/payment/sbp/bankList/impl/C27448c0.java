package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27439b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.c0 */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleFullBankListStatusProgress$2$1", m151441f = "BankListBusinessLogic.kt", m151442l = {219}, m151443m = "invokeSuspend")
public final class C27448c0 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192919l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f192920m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27448c0(C27446b1 c27446b1, Continuation continuation) {
        super(1, continuation);
        this.f192920m = c27446b1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27448c0(this.f192920m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27448c0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192919l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192920m.f192913c;
            AbstractC27439b.b bVar = AbstractC27439b.b.f192880a;
            this.f192919l = 1;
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
