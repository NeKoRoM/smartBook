package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.l */
/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleBankInteractionFinishedShortList$1$2", m151441f = "BankListBusinessLogic.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT}, m151443m = "invokeSuspend")
public final class C27474l extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193005l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f193006m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27474l(C27446b1 c27446b1, Continuation continuation) {
        super(1, continuation);
        this.f193006m = c27446b1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27474l(this.f193006m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27474l) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193005l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27446b1 c27446b1 = this.f193006m;
            InterfaceC27449c1 interfaceC27449c1 = c27446b1.f192915f;
            String str = c27446b1.f192917h;
            this.f193005l = 1;
            obj = interfaceC27449c1.mo167056b(str, this);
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
