package com.kursx.smartbook.store;

import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.kursx.smartbook.shared.ProductKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.BillingManager$purchasesUpdatedListener$1$1$1$1", m151441f = "BillingManager.kt", m151442l = {100}, m151443m = "invokeSuspend")
final class BillingManager$purchasesUpdatedListener$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f118843l;

    /* JADX INFO: renamed from: m */
    int f118844m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Purchase f118845n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BillingManager f118846o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BillingManager$purchasesUpdatedListener$1$1$1$1(Purchase purchase, BillingManager billingManager, Continuation continuation) {
        super(2, continuation);
        this.f118845n = purchase;
        this.f118846o = billingManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BillingManager$purchasesUpdatedListener$1$1$1$1(this.f118845n, this.f118846o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BillingManager$purchasesUpdatedListener$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProductDetails productDetails;
        String name;
        Function1 function1;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118844m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            Purchase purchase = this.f118845n;
            Intrinsics.m151741g(purchase);
            String strM109286a = BillingManagerKt.m109286a(purchase);
            BillingManager.Companion companion = BillingManager.INSTANCE;
            Purchase purchase2 = this.f118845n;
            Intrinsics.m151741g(purchase2);
            if (ProductKt.m108392b(companion.m109281b(BillingManagerKt.m109286a(purchase2)))) {
                Function1 function2 = this.f118846o.callback;
                if (function2 != null) {
                    this.f118843l = function2;
                    this.f118844m = 1;
                    Object objM109983a = StringResKt.m109983a(StringRes.subscription_acivated, new Object[0], this);
                    if (objM109983a == objF) {
                        return objF;
                    }
                    function1 = function2;
                    obj = objM109983a;
                }
            } else {
                Function1 function3 = this.f118846o.callback;
                if (function3 != null) {
                    MutableStateFlow mutableStateFlowM109332s = this.f118846o.purchasesChecker.m109332s(strM109286a);
                    if (mutableStateFlowM109332s != null && (productDetails = (ProductDetails) mutableStateFlowM109332s.getValue()) != null && (name = productDetails.getName()) != null) {
                        strM109286a = name;
                    }
                    function3.invoke(strM109286a);
                }
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        function1 = (Function1) this.f118843l;
        ResultKt.m150695b(obj);
        function1.invoke(obj);
        return Unit.f175455a;
    }
}
