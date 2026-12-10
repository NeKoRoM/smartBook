package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;
import ru.yoomoney.sdk.march.RuntimeViewModelDependencies;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.x */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationVmFactory$create$1$1$1", m151441f = "SberPayConfirmationVmFactory.kt", m151442l = {50}, m151443m = "invokeSuspend")
public final class C27067x extends SuspendLambda implements Function1<Continuation<? super AbstractC27056m>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191914l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ RuntimeViewModelDependencies f191915m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f191916n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27067x(RuntimeViewModelDependencies runtimeViewModelDependencies, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f191915m = runtimeViewModelDependencies;
        this.f191916n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27067x(this.f191915m, this.f191916n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27067x) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191914l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 showState = this.f191915m.getShowState();
            Object state = this.f191916n.getState();
            this.f191914l = 1;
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
