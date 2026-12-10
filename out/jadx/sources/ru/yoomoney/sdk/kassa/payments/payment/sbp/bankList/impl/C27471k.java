package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.k */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleBankInteractionFinishedShortList$1$1", m151441f = "BankListBusinessLogic.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT}, m151443m = "invokeSuspend")
public final class C27471k extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192998l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f192999m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193000n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27471k(C27446b1 c27446b1, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192999m = c27446b1;
        this.f193000n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27471k(this.f192999m, this.f193000n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27471k) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192998l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192999m.f192912b;
            Object state = this.f193000n.getState();
            this.f192998l = 1;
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
