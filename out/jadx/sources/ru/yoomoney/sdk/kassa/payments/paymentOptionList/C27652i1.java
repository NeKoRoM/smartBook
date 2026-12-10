package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i1 */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$whenLoading$3$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "invokeSuspend")
public final class C27652i1 extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193582l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193583m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193584n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27652i1(C27649h2 c27649h2, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193583m = c27649h2;
        this.f193584n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27652i1(this.f193583m, this.f193584n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27652i1) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193582l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193583m.f193557b;
            Object state = this.f193584n.getState();
            this.f193582l = 1;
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
