package ru.yoomoney.sdk.kassa.payments.confirmation;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27083n;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.b */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.SBPConfirmationVMFactory$create$1$1$1", m151441f = "SBPConfirmationVMFactory.kt", m151442l = {49}, m151443m = "invokeSuspend")
public final class C27036b extends SuspendLambda implements Function1<Continuation<? super AbstractC27083n>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191819l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ RuntimeViewModelDependencies f191820m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f191821n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27036b(RuntimeViewModelDependencies runtimeViewModelDependencies, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f191820m = runtimeViewModelDependencies;
        this.f191821n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27036b(this.f191820m, this.f191821n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27036b) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191819l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 showState = this.f191820m.getShowState();
            Object state = this.f191821n.getState();
            this.f191819l = 1;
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
