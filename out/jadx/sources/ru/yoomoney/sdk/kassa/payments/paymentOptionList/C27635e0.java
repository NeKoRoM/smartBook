package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.e0 */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleOpenUnbindScreen$1$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {231}, m151443m = "invokeSuspend")
public final class C27635e0 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193501l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193502m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27367a0 f193503n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27635e0(C27649h2 c27649h2, AbstractC27367a0 abstractC27367a0, Continuation continuation) {
        super(1, continuation);
        this.f193502m = c27649h2;
        this.f193503n = abstractC27367a0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27635e0(this.f193502m, this.f193503n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27635e0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193501l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193502m.f193558c;
            AbstractC27650i.g gVar = new AbstractC27650i.g(this.f193503n);
            this.f193501l = 1;
            if (function2.invoke(gVar, this) == objF) {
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
