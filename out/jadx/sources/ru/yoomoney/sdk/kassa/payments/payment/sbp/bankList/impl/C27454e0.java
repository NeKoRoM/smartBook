package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.e0 */
/* JADX INFO: loaded from: classes2.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleFullBankListStatusProgress$3$1", m151441f = "BankListBusinessLogic.kt", m151442l = {229}, m151443m = "invokeSuspend")
public final class C27454e0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192948l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f192949m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192950n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27454e0(C27446b1 c27446b1, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192949m = c27446b1;
        this.f192950n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27454e0(this.f192949m, this.f192950n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27454e0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192948l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192949m.f192912b;
            Object state = this.f192950n.getState();
            this.f192948l = 1;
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
