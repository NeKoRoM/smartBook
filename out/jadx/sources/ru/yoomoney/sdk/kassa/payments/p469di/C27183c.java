package ru.yoomoney.sdk.kassa.payments.p469di;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27646h;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.c */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.di.PaymentOptionsViewModelFactory$create$1$1$1", m151441f = "PaymentOptionsViewModelFactory.kt", m151442l = {IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD}, m151443m = "invokeSuspend")
public final class C27183c extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192376l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ RuntimeViewModelDependencies f192377m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192378n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27183c(RuntimeViewModelDependencies runtimeViewModelDependencies, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192377m = runtimeViewModelDependencies;
        this.f192378n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27183c(this.f192377m, this.f192378n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27183c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192376l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 showState = this.f192377m.getShowState();
            Object state = this.f192378n.getState();
            this.f192376l = 1;
            obj = showState.invoke(state, this);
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
