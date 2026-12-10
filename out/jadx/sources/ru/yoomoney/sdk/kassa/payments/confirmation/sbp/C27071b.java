package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.b */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationBusinessLogic$getConfirmationDetails$1$2", m151441f = "SBPConfirmationBusinessLogic.kt", m151442l = {75}, m151443m = "invokeSuspend")
public final class C27071b extends SuspendLambda implements Function1<Continuation<? super AbstractC27083n>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191924l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27082m f191925m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27083n.a f191926n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27071b(C27082m c27082m, AbstractC27083n.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f191925m = c27082m;
        this.f191926n = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27071b(this.f191925m, this.f191926n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27071b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191924l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27089t interfaceC27089t = this.f191925m.f191952f;
            String str = this.f191926n.f191953a;
            this.f191924l = 1;
            obj = interfaceC27089t.mo166941a(str, this);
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
