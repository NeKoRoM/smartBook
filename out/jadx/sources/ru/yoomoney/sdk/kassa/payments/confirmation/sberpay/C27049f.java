package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.f */
/* JADX INFO: loaded from: classes6.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationBusinessLogic$whenLoading$2$1", m151441f = "SberPayConfirmationBusinessLogic.kt", m151442l = {IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
public final class C27049f extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191840l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27055l f191841m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27056m f191842n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27049f(C27055l c27055l, AbstractC27056m abstractC27056m, Continuation continuation) {
        super(1, continuation);
        this.f191841m = c27055l;
        this.f191842n = abstractC27056m;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27049f(this.f191841m, this.f191842n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27049f) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191840l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f191841m.f191853c;
            AbstractC27056m.d dVar = (AbstractC27056m.d) this.f191842n;
            AbstractC27058o.c cVar = new AbstractC27058o.c(dVar.f191861a, dVar.f191862b, dVar.f191863c);
            this.f191840l = 1;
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
