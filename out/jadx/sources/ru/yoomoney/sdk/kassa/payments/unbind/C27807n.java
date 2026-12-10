package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.n */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindBusinessLogic$whenUnbinding$1$2", m151441f = "UnbindBusinessLogic.kt", m151442l = {75}, m151443m = "invokeSuspend")
public final class C27807n extends SuspendLambda implements Function1<Continuation<? super AbstractC27810q>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193970l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27809p f193971m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193972n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27807n(C27809p c27809p, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193971m = c27809p;
        this.f193972n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27807n(this.f193971m, this.f193972n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27807n) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193970l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27816w interfaceC27816w = this.f193971m.f193977f;
            String str = ((AbstractC27812s.d) this.f193972n.getState()).f193988a.f192815b;
            this.f193970l = 1;
            obj = interfaceC27816w.mo167185a(str, this);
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
