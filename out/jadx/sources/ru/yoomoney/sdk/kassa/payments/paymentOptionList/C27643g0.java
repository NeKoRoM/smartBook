package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.BankCardPaymentOption;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.g0 */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.paymentOptionList.PaymentOptionsListBusinessLogic$handleOpenUnbindScreen$2$1", m151441f = "PaymentOptionsListBusinessLogic.kt", m151442l = {239}, m151443m = "invokeSuspend")
@SourceDebugExtension
public final class C27643g0 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f193527l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27649h2 f193528m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27367a0 f193529n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ AbstractC27646h.i f193530o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27643g0(C27649h2 c27649h2, AbstractC27367a0 abstractC27367a0, AbstractC27646h.i iVar, Continuation continuation) {
        super(1, continuation);
        this.f193528m = c27649h2;
        this.f193529n = abstractC27367a0;
        this.f193530o = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27643g0(this.f193528m, this.f193529n, this.f193530o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27643g0) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f193527l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f193528m.f193558c;
            List<C27421y> paymentInstruments = ((BankCardPaymentOption) this.f193529n).getPaymentInstruments();
            AbstractC27646h.i iVar = this.f193530o;
            for (C27421y c27421y : paymentInstruments) {
                if (Intrinsics.m151739e(c27421y.f192815b, iVar.f193543b)) {
                    AbstractC27650i.f fVar = new AbstractC27650i.f(c27421y);
                    this.f193527l = 1;
                    if (function2.invoke(fVar, this) == objF) {
                        return objF;
                    }
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Unit.f175455a;
    }
}
