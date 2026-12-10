package ru.yoomoney.sdk.kassa.payments.paymentAuth.p470di;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.paymentAuth.AbstractC27565i;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.di.b */
/* JADX INFO: loaded from: classes10.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.di.PaymentAuthModule$viewModel$1$1$1", m151441f = "PaymentAuthModule.kt", m151442l = {197}, m151443m = "invokeSuspend")
public final class C27540b extends SuspendLambda implements Function1<Continuation<? super AbstractC27565i>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193240l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ RuntimeViewModelDependencies f193241m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193242n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27540b(RuntimeViewModelDependencies runtimeViewModelDependencies, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193241m = runtimeViewModelDependencies;
        this.f193242n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27540b(this.f193241m, this.f193242n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27540b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193240l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 showState = this.f193241m.getShowState();
            Object state = this.f193242n.getState();
            this.f193240l = 1;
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
