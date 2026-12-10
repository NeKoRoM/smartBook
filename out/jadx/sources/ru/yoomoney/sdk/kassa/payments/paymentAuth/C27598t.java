package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.t */
/* JADX INFO: loaded from: classes5.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.PaymentAuthBusinessLogic$whenInputCodeProcess$1$2", m151441f = "PaymentAuthBusinessLogic.kt", m151442l = {92}, m151443m = "invokeSuspend")
public final class C27598t extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193391l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27608x0 f193392m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27565i f193393n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27598t(C27608x0 c27608x0, AbstractC27565i abstractC27565i, Continuation continuation) {
        super(1, continuation);
        this.f193392m = c27608x0;
        this.f193393n = abstractC27565i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27598t(this.f193392m, this.f193393n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27598t) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193391l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193392m.f193413c;
            AbstractC27374e.e eVar = ((AbstractC27565i.g) this.f193393n).f193309a;
            AbstractC27568j.a aVar = new AbstractC27568j.a(eVar.f192729c, eVar.f192730d);
            this.f193391l = 1;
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
