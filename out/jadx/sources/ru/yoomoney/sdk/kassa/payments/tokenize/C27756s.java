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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.s */
/* JADX INFO: loaded from: classes11.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$7$1", m151441f = "TokenizeBusinessLogic.kt", m151442l = {93}, m151443m = "invokeSuspend")
public final class C27756s extends SuspendLambda implements Function1<Continuation<? super AbstractC27730a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193876l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193877m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193878n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27756s(C27759v c27759v, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193877m = c27759v;
        this.f193878n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27756s(this.f193877m, this.f193878n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27756s) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193876l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193877m.f193883b;
            Object state = this.f193878n.getState();
            this.f193876l = 1;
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
