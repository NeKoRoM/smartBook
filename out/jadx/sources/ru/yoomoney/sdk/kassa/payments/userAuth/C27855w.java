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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.w */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic$invoke$8$1", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {94}, m151443m = "invokeSuspend")
public final class C27855w extends SuspendLambda implements Function1<Continuation<? super AbstractC27824c>, Object> {

    /* JADX INFO: renamed from: l */
    public int f194117l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194118m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f194119n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27855w(C27857y c27857y, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f194118m = c27857y;
        this.f194119n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27855w(this.f194118m, this.f194119n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27855w) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194117l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f194118m.f194121b;
            Object state = this.f194119n.getState();
            this.f194117l = 1;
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
