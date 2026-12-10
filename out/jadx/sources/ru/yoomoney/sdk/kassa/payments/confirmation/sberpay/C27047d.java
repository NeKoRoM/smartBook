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

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.d */
/* JADX INFO: loaded from: classes14.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationBusinessLogic$whenLoading$1$1", m151441f = "SberPayConfirmationBusinessLogic.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
public final class C27047d extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191837l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27055l f191838m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27047d(C27055l c27055l, Continuation continuation) {
        super(1, continuation);
        this.f191838m = c27055l;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27047d(this.f191838m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27047d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191837l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f191838m.f191853c;
            AbstractC27058o.a aVar = AbstractC27058o.a.f191865a;
            this.f191837l = 1;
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
