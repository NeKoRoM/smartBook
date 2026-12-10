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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.g0 */
/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleOpenBank$1$1", m151441f = "BankListBusinessLogic.kt", m151442l = {283}, m151443m = "invokeSuspend")
public final class C27460g0 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192969l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f192970m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f192971n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27460g0(C27446b1 c27446b1, String str, Continuation continuation) {
        super(1, continuation);
        this.f192970m = c27446b1;
        this.f192971n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27460g0(this.f192970m, this.f192971n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27460g0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192969l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192970m.f192913c;
            AbstractC27439b.c cVar = new AbstractC27439b.c(this.f192971n);
            this.f192969l = 1;
            if (function2.invoke(cVar, this) == objF) {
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
