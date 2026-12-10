package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.m */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic$invoke$3$2", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class C27845m extends SuspendLambda implements Function1<Continuation<? super AbstractC27824c>, Object> {

    /* JADX INFO: renamed from: l */
    public int f194096l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194097m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f194098n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27845m(C27857y c27857y, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f194097m = c27857y;
        this.f194098n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27845m(this.f194097m, this.f194098n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27845m) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194096l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f194097m.f194121b;
            Object state = this.f194098n.getState();
            this.f194096l = 1;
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
