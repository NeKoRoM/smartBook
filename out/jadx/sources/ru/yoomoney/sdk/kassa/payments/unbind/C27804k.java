package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.k */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindBusinessLogic$whenLoadingUnbinding$3$1", m151441f = "UnbindBusinessLogic.kt", m151442l = {94}, m151443m = "invokeSuspend")
public final class C27804k extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193963l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27809p f193964m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193965n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27804k(C27809p c27809p, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193964m = c27809p;
        this.f193965n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27804k(this.f193964m, this.f193965n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27804k) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193963l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193964m.f193975c;
            AbstractC27811r.b bVar = new AbstractC27811r.b(((AbstractC27812s.d) this.f193965n.getState()).f193988a);
            this.f193963l = 1;
            if (function2.invoke(bVar, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
