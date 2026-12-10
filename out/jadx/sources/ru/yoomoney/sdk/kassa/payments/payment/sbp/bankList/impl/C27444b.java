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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.b */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleActivityNotFound$1$1", m151441f = "BankListBusinessLogic.kt", m151442l = {289}, m151443m = "invokeSuspend")
public final class C27444b extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192908l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f192909m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192910n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27444b(C27446b1 c27446b1, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192909m = c27446b1;
        this.f192910n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27444b(this.f192909m, this.f192910n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27444b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192908l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192909m.f192912b;
            Object state = this.f192910n.getState();
            this.f192908l = 1;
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
