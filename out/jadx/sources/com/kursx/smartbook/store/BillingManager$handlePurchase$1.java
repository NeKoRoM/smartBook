package com.kursx.smartbook.store;

import com.android.billingclient.api.Purchase;
import com.kursx.smartbook.common.UserDto;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.BillingManager$handlePurchase$1", m151441f = "BillingManager.kt", m151442l = {330}, m151443m = "invokeSuspend")
final class BillingManager$handlePurchase$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118831l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BillingManager f118832m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Purchase f118833n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BillingManager$handlePurchase$1(BillingManager billingManager, Purchase purchase, Continuation continuation) {
        super(2, continuation);
        this.f118832m = billingManager;
        this.f118833n = purchase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BillingManager$handlePurchase$1(this.f118832m, this.f118833n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BillingManager$handlePurchase$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118831l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            UserDto userDto = (UserDto) this.f118832m.com.google.android.gms.common.Scopes.PROFILE java.lang.String.getUser().getValue();
            if (userDto != null) {
                SendPaymentsUseCase sendPaymentsUseCase = this.f118832m.sendPaymentsUseCase;
                List listE = CollectionsKt.m151033e(this.f118833n.getOriginalJson());
                this.f118831l = 1;
                if (sendPaymentsUseCase.invoke(listE, userDto, this) == objF) {
                    return objF;
                }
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
