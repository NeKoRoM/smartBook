package ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27438a;
import ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.AbstractC27440c;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.q */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleFullBankListContent$1$1", m151441f = "BankListBusinessLogic.kt", m151442l = {93}, m151443m = "invokeSuspend")
public final class C27485q extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193025l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f193026m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27440c.c f193027n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27485q(C27446b1 c27446b1, AbstractC27440c.c cVar, Continuation continuation) {
        super(1, continuation);
        this.f193026m = c27446b1;
        this.f193027n = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27485q(this.f193026m, this.f193027n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27485q) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193025l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27449c1 interfaceC27449c1 = this.f193026m.f192915f;
            List list = this.f193027n.f192885a;
            this.f193025l = 1;
            obj = interfaceC27449c1.mo167059d(list, this);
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
