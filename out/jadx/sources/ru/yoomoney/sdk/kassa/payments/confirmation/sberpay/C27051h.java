package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import ru.yoomoney.sdk.march.Out;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.h */
/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.SberPayConfirmationBusinessLogic$whenLoading$3$1", m151441f = "SberPayConfirmationBusinessLogic.kt", m151442l = {68}, m151443m = "invokeSuspend")
public final class C27051h extends SuspendLambda implements Function1<Continuation<? super AbstractC27056m>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191845l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27055l f191846m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Out.Builder f191847n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27051h(C27055l c27055l, Out.Builder builder, Continuation continuation) {
        super(1, continuation);
        this.f191846m = c27055l;
        this.f191847n = builder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27051h(this.f191846m, this.f191847n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27051h) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191845l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function2 function2 = this.f191846m.f191852b;
            Object state = this.f191847n.getState();
            this.f191845l = 1;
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
