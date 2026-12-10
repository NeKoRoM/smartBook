package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.k */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sbp.SBPConfirmationBusinessLogic$whenLoading$1$2", m151441f = "SBPConfirmationBusinessLogic.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "invokeSuspend")
public final class C27080k extends SuspendLambda implements Function1<Continuation<? super AbstractC27083n>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191944l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27082m f191945m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27083n f191946n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27080k(C27082m c27082m, AbstractC27083n abstractC27083n, Continuation continuation) {
        super(1, continuation);
        this.f191945m = c27082m;
        this.f191946n = abstractC27083n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27080k(this.f191945m, this.f191946n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27080k) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191944l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27089t interfaceC27089t = this.f191945m.f191952f;
            AbstractC27083n.c cVar = (AbstractC27083n.c) this.f191946n;
            String str = cVar.f191955a;
            String str2 = cVar.f191956b;
            this.f191944l = 1;
            obj = interfaceC27089t.mo166942b(str, str2, this);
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
