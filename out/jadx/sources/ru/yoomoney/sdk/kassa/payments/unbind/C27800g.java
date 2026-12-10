package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.g */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindBusinessLogic$whenLoadingUnbinding$1$2", m151441f = "UnbindBusinessLogic.kt", m151442l = {87}, m151443m = "invokeSuspend")
public final class C27800g extends SuspendLambda implements Function1<Continuation<? super AbstractC27810q>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193955l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27809p f193956m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193957n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27800g(C27809p c27809p, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193956m = c27809p;
        this.f193957n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27800g(this.f193956m, this.f193957n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27800g) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193955l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27816w interfaceC27816w = this.f193956m.f193977f;
            String str = ((AbstractC27812s.d) this.f193957n.getState()).f193988a.f192815b;
            this.f193955l = 1;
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
