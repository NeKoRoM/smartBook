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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.h */
/* JADX INFO: loaded from: classes.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.payment.sbp.bankList.impl.BankListBusinessLogic$handleBankInteractionFinishedFullList$1$1", m151441f = "BankListBusinessLogic.kt", m151442l = {IronSourceConstants.USING_CACHE_FOR_INIT_EVENT}, m151443m = "invokeSuspend")
public final class C27462h extends SuspendLambda implements Function1<Continuation<? super AbstractC27438a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192979l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27446b1 f192980m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192981n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27462h(C27446b1 c27446b1, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192980m = c27446b1;
        this.f192981n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27462h(this.f192980m, this.f192981n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27462h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192979l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192980m.f192912b;
            Object state = this.f192981n.getState();
            this.f192979l = 1;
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
