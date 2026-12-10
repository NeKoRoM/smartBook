package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.n */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.PaymentAuthBusinessLogic$whenInputCode$1$2", m151441f = "PaymentAuthBusinessLogic.kt", m151442l = {78}, m151443m = "invokeSuspend")
public final class C27580n extends SuspendLambda implements Function1<Continuation<? super AbstractC27565i>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193352l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27608x0 f193353m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27565i f193354n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27580n(C27608x0 c27608x0, AbstractC27565i abstractC27565i, Continuation continuation) {
        super(1, continuation);
        this.f193353m = c27608x0;
        this.f193354n = abstractC27565i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27580n(this.f193353m, this.f193354n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27580n) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193352l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27576l1 interfaceC27576l1 = this.f193353m.f193416g;
            AbstractC27565i.c cVar = (AbstractC27565i.c) this.f193354n;
            String str = cVar.f193304a;
            boolean z2 = cVar.f193305b;
            this.f193352l = 1;
            obj = interfaceC27576l1.mo167096a(str, z2, this);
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
