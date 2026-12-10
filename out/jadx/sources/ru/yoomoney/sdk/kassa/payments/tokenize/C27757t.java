package ru.yoomoney.sdk.kassa.payments.tokenize;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.tokenize.t */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.tokenize.TokenizeBusinessLogic$whenState$7$2", m151441f = "TokenizeBusinessLogic.kt", m151442l = {94}, m151443m = "invokeSuspend")
public final class C27757t extends SuspendLambda implements Function1<Continuation<? super AbstractC27730a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193879l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27759v f193880m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f193881n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27757t(C27759v c27759v, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f193880m = c27759v;
        this.f193881n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27757t(this.f193880m, this.f193881n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27757t) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193879l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27763z interfaceC27763z = this.f193880m.f193886f;
            AbstractC27521c abstractC27521c = ((AbstractC27733c.b) this.f193881n.getState()).f193806a;
            this.f193879l = 1;
            obj = interfaceC27763z.mo167155a(abstractC27521c, this);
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
