package com.kursx.smartbook.store;

import com.afollestad.materialdialogs.MaterialDialog;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.Email;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.BillingManager$purchase$2", m151441f = "BillingManager.kt", m151442l = {}, m151443m = "invokeSuspend")
final class BillingManager$purchase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118834l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BillingManager f118835m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f118836n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BillingManager$purchase$2(BillingManager billingManager, String str, Continuation continuation) {
        super(2, continuation);
        this.f118835m = billingManager;
        this.f118836n = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Unit m109283i(BillingManager billingManager, MaterialDialog materialDialog) {
        Email.m108243b(Email.f117299a, billingManager.activity, billingManager.remoteConfig, billingManager.purchasesChecker, null, 8, null);
        return Unit.f175455a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BillingManager$purchase$2(this.f118835m, this.f118836n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BillingManager$purchase$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f118834l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        MaterialDialog materialDialogM108236g = DialogBuilder.f117290a.m108236g(this.f118835m.activity, this.f118836n);
        if (materialDialogM108236g != null) {
            Integer numM151437e = Boxing.m151437e(com.kursx.smartbook.shared.R.string.f117564L5);
            final BillingManager billingManager = this.f118835m;
            MaterialDialog materialDialogM43401q = MaterialDialog.m43401q(materialDialogM108236g, numM151437e, null, new Function1() { // from class: com.kursx.smartbook.store.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return BillingManager$purchase$2.m109283i(billingManager, (MaterialDialog) obj2);
                }
            }, 2, null);
            if (materialDialogM43401q != null) {
                materialDialogM43401q.show();
            }
        }
        return Unit.f175455a;
    }
}
