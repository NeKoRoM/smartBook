package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.q */
/* JADX INFO: loaded from: classes9.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.userAuth.MoneyAuthBusinessLogic$invoke$5$1", m151441f = "MoneyAuthBusinessLogic.kt", m151442l = {76}, m151443m = "invokeSuspend")
public final class C27849q extends SuspendLambda implements Function1<Continuation<? super AbstractC27824c>, Object> {

    /* JADX INFO: renamed from: l */
    public int f194104l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27857y f194105m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ AbstractC27824c f194106n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27849q(C27857y c27857y, AbstractC27824c abstractC27824c, Continuation continuation) {
        super(1, continuation);
        this.f194105m = c27857y;
        this.f194106n = abstractC27824c;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27849q(this.f194105m, this.f194106n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27849q) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f194104l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            InterfaceC27820a interfaceC27820a = this.f194105m.f194127i;
            String str = ((AbstractC27824c.e) this.f194106n).f194038a;
            this.f194104l = 1;
            obj = interfaceC27820a.mo167186a(str);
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
