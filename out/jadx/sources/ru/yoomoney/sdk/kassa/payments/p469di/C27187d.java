package ru.yoomoney.sdk.kassa.payments.p469di;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.AbstractC27646h;
import ru.yoomoney.sdk.kassa.payments.paymentOptionList.InterfaceC27622b;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.di.d */
/* JADX INFO: loaded from: classes7.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.di.PaymentOptionsViewModelFactory$create$1$1$2", m151441f = "PaymentOptionsViewModelFactory.kt", m151442l = {75}, m151443m = "invokeSuspend")
public final class C27187d extends SuspendLambda implements Function1<Continuation<? super AbstractC27646h>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192443l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27182b f192444m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27187d(C27182b c27182b, Continuation continuation) {
        super(1, continuation);
        this.f192444m = c27182b;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27187d(this.f192444m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27187d) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192443l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27622b interfaceC27622b = this.f192444m.f192371o;
            this.f192443l = 1;
            obj = interfaceC27622b.mo167110a(this);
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
