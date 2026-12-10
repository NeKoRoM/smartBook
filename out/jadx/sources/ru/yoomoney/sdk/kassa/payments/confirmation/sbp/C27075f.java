package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.f */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationBusinessLogic$handleResultPaymentDetails$2$1", m151441f = "SBPConfirmationBusinessLogic.kt", m151442l = {92}, m151443m = "invokeSuspend")
public final class C27075f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191932l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27082m f191933m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27083n.e f191934n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27075f(C27082m c27082m, AbstractC27083n.e eVar, Continuation continuation) {
        super(1, continuation);
        this.f191933m = c27082m;
        this.f191934n = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27075f(this.f191933m, this.f191934n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27075f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191932l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f191933m.f191950c;
            AbstractC27083n.e eVar = this.f191934n;
            AbstractC27084o.a aVar = new AbstractC27084o.a(eVar.f191958a, eVar.f191959b);
            this.f191932l = 1;
            if (function2.invoke(aVar, this) == objF) {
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
