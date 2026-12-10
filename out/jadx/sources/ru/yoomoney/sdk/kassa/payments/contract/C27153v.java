package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.v */
/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "ru.yoomoney.sdk.kassa.payments.contract.ContractBusinessLogic$whenError$1$2", m151441f = "ContractBusinessLogic.kt", m151442l = {154}, m151443m = "invokeSuspend")
public final class C27153v extends SuspendLambda implements Function1<Continuation<? super AbstractC27091a>, Object> {

    /* JADX INFO: renamed from: l */
    public int f192235l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C27110e f192236m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C27153v(C27110e c27110e, Continuation continuation) {
        super(1, continuation);
        this.f192236m = c27110e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C27153v(this.f192236m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C27153v) create((Continuation) obj)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f192235l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            C27110e c27110e = this.f192236m;
            InterfaceC27158x0 interfaceC27158x0 = c27110e.f192104g;
            int i4 = c27110e.f192112o;
            String str = c27110e.f192113p;
            this.f192235l = 1;
            obj = interfaceC27158x0.mo166977a(i4, str, this);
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
