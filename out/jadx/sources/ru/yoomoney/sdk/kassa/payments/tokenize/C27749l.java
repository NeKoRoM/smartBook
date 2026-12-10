package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.l */
/* JADX INFO: loaded from: classes8.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$4$1", m151441f = "TokenizeBusinessLogic.kt", m151442l = {75}, m151443m = "invokeSuspend")
public final class C27749l extends SuspendLambda implements Function1<Continuation<? super AbstractC27730a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193861l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193862m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193863n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27749l(C27759v c27759v, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193862m = c27759v;
        this.f193863n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27749l(this.f193862m, this.f193863n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27749l) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193861l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193862m.f193883b;
            Object state = this.f193863n.getState();
            this.f193861l = 1;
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
