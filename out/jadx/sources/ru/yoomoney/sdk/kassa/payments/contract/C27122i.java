package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.i */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractBusinessLogic$whenContent$2$1", m151441f = "ContractBusinessLogic.kt", m151442l = {99}, m151443m = "invokeSuspend")
public final class C27122i extends SuspendLambda implements Function1<Continuation<? super AbstractC27091a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192133l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27110e f192134m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192135n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27122i(C27110e c27110e, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192134m = c27110e;
        this.f192135n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27122i(this.f192134m, this.f192135n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27122i) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192133l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192134m.f192100b;
            Object state = this.f192135n.getState();
            this.f192133l = 1;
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
