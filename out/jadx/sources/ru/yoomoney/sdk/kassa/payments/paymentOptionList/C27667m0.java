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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.m0 */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleOpenUnbindingAlert$3$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {219}, m151443m = "invokeSuspend")
public final class C27667m0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193652l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193653m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193654n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27667m0(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193653m = c27649h2;
        this.f193654n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27667m0(this.f193653m, this.f193654n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27667m0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193652l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193653m.f193557b;
            Object state = this.f193654n.getState();
            this.f193652l = 1;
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
