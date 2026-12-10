package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.d */
/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationBusinessLogic$handleResultPaymentDetails$1$1", m151441f = "SBPConfirmationBusinessLogic.kt", m151442l = {86}, m151443m = "invokeSuspend")
public final class C27073d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191929l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27082m f191930m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27073d(C27082m c27082m, Continuation continuation) {
        super(1, continuation);
        this.f191930m = c27082m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27073d(this.f191930m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27073d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191929l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f191930m.f191950c;
            AbstractC27084o.b bVar = AbstractC27084o.b.f191964a;
            this.f191929l = 1;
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
