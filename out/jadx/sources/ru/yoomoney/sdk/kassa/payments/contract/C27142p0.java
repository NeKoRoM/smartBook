package ru.yoomoney.sdk.kassa.payments.contract;

import com.json.mediationsdk.utils.IronSourceConstants;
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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.p0 */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractVmFactory$create$1$1$1", m151441f = "ContractVmFactory.kt", m151442l = {IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "invokeSuspend")
public final class C27142p0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27091a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192205l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ RuntimeViewModelDependencies f192206m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192207n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27142p0(RuntimeViewModelDependencies runtimeViewModelDependencies, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192206m = runtimeViewModelDependencies;
        this.f192207n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27142p0(this.f192206m, this.f192207n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27142p0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192205l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 showState = this.f192206m.getShowState();
            Object state = this.f192207n.getState();
            this.f192205l = 1;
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
