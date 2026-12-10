package ru.yoomoney.sdk.kassa.payments.confirmation;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.AbstractC27083n;
import ru.yoomoney.sdk.kassa.payments.confirmation.sbp.InterfaceC27089t;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.c */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.confirmation.SBPConfirmationVMFactory$create$1$1$2", m151441f = "SBPConfirmationVMFactory.kt", m151442l = {50}, m151443m = "invokeSuspend")
public final class C27037c extends SuspendLambda implements Function1<Continuation<? super AbstractC27083n>, Object> {

    /* JADX INFO: renamed from: l */
    public int f191822l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27035a f191823m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27037c(C27035a c27035a, Continuation continuation) {
        super(1, continuation);
        this.f191823m = c27035a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27037c(this.f191823m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27037c) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f191822l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27035a c27035a = this.f191823m;
            InterfaceC27089t interfaceC27089t = c27035a.f191815d;
            String str = c27035a.f191816e;
            this.f191822l = 1;
            obj = interfaceC27089t.mo166941a(str, this);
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
