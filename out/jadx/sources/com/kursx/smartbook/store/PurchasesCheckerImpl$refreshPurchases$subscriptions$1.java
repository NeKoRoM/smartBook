package com.kursx.smartbook.store;

import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResult;
import com.android.billingclient.api.QueryPurchasesParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/android/billingclient/api/Purchase;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$refreshPurchases$subscriptions$1", m151441f = "PurchasesCheckerImpl.kt", m151442l = {171}, m151443m = "invokeSuspend")
final class PurchasesCheckerImpl$refreshPurchases$subscriptions$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Purchase>>, Object> {

    /* JADX INFO: renamed from: l */
    int f118995l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PurchasesCheckerImpl f118996m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ QueryPurchasesParams f118997n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$refreshPurchases$subscriptions$1(PurchasesCheckerImpl purchasesCheckerImpl, QueryPurchasesParams queryPurchasesParams, Continuation continuation) {
        super(2, continuation);
        this.f118996m = purchasesCheckerImpl;
        this.f118997n = queryPurchasesParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PurchasesCheckerImpl$refreshPurchases$subscriptions$1(this.f118996m, this.f118997n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PurchasesCheckerImpl$refreshPurchases$subscriptions$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118995l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BillingClient billingClient = this.f118996m.billingClient;
            QueryPurchasesParams queryPurchasesParams = this.f118997n;
            this.f118995l = 1;
            obj = BillingClientKotlinKt.queryPurchasesAsync(billingClient, queryPurchasesParams, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return ((PurchasesResult) obj).getPurchasesList();
    }
}
