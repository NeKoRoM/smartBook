package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.m */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$4$2", m151441f = "TokenizeBusinessLogic.kt", m151442l = {76}, m151443m = "invokeSuspend")
public final class C27750m extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193864l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193865m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27750m(C27759v c27759v, Continuation continuation) {
        super(1, continuation);
        this.f193865m = c27759v;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27750m(this.f193865m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27750m) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193864l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193865m.f193884c;
            AbstractC27732b.a aVar = AbstractC27732b.a.f193800a;
            this.f193864l = 1;
            if (function2.invoke(aVar, this) == objF) {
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
