package com.kursx.smartbook.store;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.kursx.smartbook.store.PurchasesCheckerImpl$startServiceConnection$1$onBillingSetupFinished$1 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$startServiceConnection$1$onBillingSetupFinished$1", m151441f = "PurchasesCheckerImpl.kt", m151442l = {251}, m151443m = "invokeSuspend")
final class C15770x43b40c45 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119013l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function1 f119014m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C15770x43b40c45(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f119014m = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new C15770x43b40c45(this.f119014m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15770x43b40c45) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119013l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Function1 function1 = this.f119014m;
            this.f119013l = 1;
            if (function1.invoke(this) == objF) {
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
