package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.e0 */
/* JADX INFO: loaded from: classes3.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentAuth.PaymentAuthBusinessLogic$whenInputCodeVerifyExceeded$1$2", m151441f = "PaymentAuthBusinessLogic.kt", m151442l = {118}, m151443m = "invokeSuspend")
public final class C27554e0 extends SuspendLambda implements Function1<Continuation<? super AbstractC27565i>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193278l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27608x0 f193279m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27565i f193280n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27554e0(C27608x0 c27608x0, AbstractC27565i abstractC27565i, Continuation continuation) {
        super(1, continuation);
        this.f193279m = c27608x0;
        this.f193280n = abstractC27565i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27554e0(this.f193279m, this.f193280n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27554e0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193278l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27582n1 interfaceC27582n1 = this.f193279m.f193415f;
            AbstractC27565i.h hVar = (AbstractC27565i.h) this.f193280n;
            boolean z2 = hVar.f193310a;
            Amount amount = hVar.f193311b;
            this.f193278l = 1;
            obj = interfaceC27582n1.mo167097a(this, amount, z2);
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
