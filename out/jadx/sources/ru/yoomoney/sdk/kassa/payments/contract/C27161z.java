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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.z */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractBusinessLogic$whenLoading$2$1", m151441f = "ContractBusinessLogic.kt", m151442l = {86}, m151443m = "invokeSuspend")
public final class C27161z extends SuspendLambda implements Function1<Continuation<? super AbstractC27091a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192261l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27110e f192262m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f192263n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27161z(C27110e c27110e, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f192262m = c27110e;
        this.f192263n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27161z(this.f192262m, this.f192263n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27161z) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192261l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f192262m.f192100b;
            Object state = this.f192263n.getState();
            this.f192261l = 1;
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
