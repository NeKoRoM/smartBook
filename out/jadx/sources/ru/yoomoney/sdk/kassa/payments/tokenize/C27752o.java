package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.o */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$5$1", m151441f = "TokenizeBusinessLogic.kt", m151442l = {80}, m151443m = "invokeSuspend")
public final class C27752o extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193867l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193868m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27732b.c f193869n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27752o(C27759v c27759v, AbstractC27732b.c cVar, Continuation continuation) {
        super(1, continuation);
        this.f193868m = c27759v;
        this.f193869n = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27752o(this.f193868m, this.f193869n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27752o) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193867l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193868m.f193884c;
            AbstractC27732b.c cVar = this.f193869n;
            this.f193867l = 1;
            if (function2.invoke(cVar, this) == objF) {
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
