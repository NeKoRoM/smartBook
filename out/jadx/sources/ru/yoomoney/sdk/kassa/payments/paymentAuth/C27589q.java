package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.q */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.PaymentAuthBusinessLogic$whenInputCode$2$2", m151441f = "PaymentAuthBusinessLogic.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "invokeSuspend")
public final class C27589q extends SuspendLambda implements Function1<Continuation<? super AbstractC27565i>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193371l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27608x0 f193372m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27565i f193373n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27589q(C27608x0 c27608x0, AbstractC27565i abstractC27565i, Continuation continuation) {
        super(1, continuation);
        this.f193372m = c27608x0;
        this.f193373n = abstractC27565i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27589q(this.f193372m, this.f193373n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27589q) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193371l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27582n1 interfaceC27582n1 = this.f193372m.f193415f;
            AbstractC27565i.h hVar = (AbstractC27565i.h) this.f193373n;
            boolean z2 = hVar.f193310a;
            Amount amount = hVar.f193311b;
            this.f193371l = 1;
            obj = interfaceC27582n1.mo167097a(this, amount, z2);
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
