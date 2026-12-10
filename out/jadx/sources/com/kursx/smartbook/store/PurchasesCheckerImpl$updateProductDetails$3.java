package com.kursx.smartbook.store;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$updateProductDetails$3", m151441f = "PurchasesCheckerImpl.kt", m151442l = {143}, m151443m = "invokeSuspend")
final class PurchasesCheckerImpl$updateProductDetails$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119022l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PurchasesCheckerImpl f119023m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$updateProductDetails$3(PurchasesCheckerImpl purchasesCheckerImpl, Continuation continuation) {
        super(2, continuation);
        this.f119023m = purchasesCheckerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PurchasesCheckerImpl$updateProductDetails$3(this.f119023m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PurchasesCheckerImpl$updateProductDetails$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119022l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            PurchasesCheckerImpl purchasesCheckerImpl = this.f119023m;
            this.f119022l = 1;
            if (purchasesCheckerImpl.m109329y(this) == objF) {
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
