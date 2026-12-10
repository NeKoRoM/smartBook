package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.y */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleFullBankListPaymentStatusError$1$2", m151441f = "BankListBusinessLogic.kt", m151442l = {275}, m151443m = "invokeSuspend")
public final class C27501y extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193058l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f193059m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27501y(C27446b1 c27446b1, Continuation continuation) {
        super(1, continuation);
        this.f193059m = c27446b1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27501y(this.f193059m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27501y) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193058l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27446b1 c27446b1 = this.f193059m;
            InterfaceC27449c1 interfaceC27449c1 = c27446b1.f192915f;
            String str = c27446b1.f192916g;
            this.f193058l = 1;
            obj = interfaceC27449c1.mo167054a(str, this);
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
