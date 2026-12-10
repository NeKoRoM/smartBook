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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.f */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.unbind.UnbindBusinessLogic$whenLoadingUnbinding$1$1", m151441f = "UnbindBusinessLogic.kt", m151442l = {86}, m151443m = "invokeSuspend")
public final class C27799f extends SuspendLambda implements Function1<Continuation<? super AbstractC27810q>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193952l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27809p f193953m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193954n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27799f(C27809p c27809p, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193953m = c27809p;
        this.f193954n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27799f(this.f193953m, this.f193954n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27799f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193952l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193953m.f193974b;
            Object state = this.f193954n.getState();
            this.f193952l = 1;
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
