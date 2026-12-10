package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.h */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationBusinessLogic$showLoadingDataFailed$1$1", m151441f = "SBPConfirmationBusinessLogic.kt", m151442l = {79}, m151443m = "invokeSuspend")
public final class C27077h extends SuspendLambda implements Function1<Continuation<? super AbstractC27083n>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191937l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27082m f191938m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f191939n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27077h(C27082m c27082m, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f191938m = c27082m;
        this.f191939n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27077h(this.f191938m, this.f191939n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27077h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191937l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f191938m.f191949b;
            Object state = this.f191939n.getState();
            this.f191937l = 1;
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
