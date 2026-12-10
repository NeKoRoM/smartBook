package com.kursx.smartbook.store;

import androidx.fragment.app.FragmentActivity;
import com.afollestad.materialdialogs.MaterialDialog;
import com.android.billingclient.api.Purchase;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.LoggerKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.BillingManager$purchasesUpdatedListener$1$1", m151441f = "BillingManager.kt", m151442l = {91, 97}, m151443m = "invokeSuspend")
final class BillingManager$purchasesUpdatedListener$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f118837l;

    /* JADX INFO: renamed from: m */
    int f118838m;

    /* JADX INFO: renamed from: n */
    private /* synthetic */ Object f118839n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BillingManager f118840o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Purchase f118841p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ UserDto f118842q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BillingManager$purchasesUpdatedListener$1$1(BillingManager billingManager, Purchase purchase, UserDto userDto, Continuation continuation) {
        super(2, continuation);
        this.f118840o = billingManager;
        this.f118841p = purchase;
        this.f118842q = userDto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        BillingManager$purchasesUpdatedListener$1$1 billingManager$purchasesUpdatedListener$1$1 = new BillingManager$purchasesUpdatedListener$1$1(this.f118840o, this.f118841p, this.f118842q, continuation);
        billingManager$purchasesUpdatedListener$1$1.f118839n = obj;
        return billingManager$purchasesUpdatedListener$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BillingManager$purchasesUpdatedListener$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:42:0x00df  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object value;
        Object obj2;
        String orderId;
        BillingManager billingManager;
        Throwable thM150688e;
        IOException iOException;
        String message;
        String strM106298u;
        MaterialDialog materialDialogM108236g;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118838m;
        if (i3 != 0) {
            if (i3 == 1) {
                coroutineScope = (CoroutineScope) this.f118839n;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f118837l;
                ResultKt.m150695b(obj);
            }
            value = obj2;
            billingManager = this.f118840o;
            thM150688e = Result.m150688e(value);
            if (thM150688e != null) {
                DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                FragmentActivity fragmentActivity = billingManager.activity;
                if (thM150688e instanceof IOException) {
                    iOException = (IOException) thM150688e;
                } else {
                    iOException = null;
                }
                if (iOException != null || (strM106298u = IOExtensionsKt.m106298u(iOException, billingManager.stringResource, billingManager.networkManager, billingManager.remoteConfig)) == null) {
                    LoggerKt.m108356c(thM150688e, null, 2, null);
                    message = thM150688e.getMessage();
                    if (message == null) {
                        message = billingManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117566L7, new Object[0]);
                    }
                    strM106298u = message;
                }
                materialDialogM108236g = dialogBuilder.m108236g(fragmentActivity, strM106298u);
                if (materialDialogM108236g != null) {
                    materialDialogM108236g.show();
                }
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        coroutineScope = (CoroutineScope) this.f118839n;
        SendPaymentsUseCase sendPaymentsUseCase = this.f118840o.sendPaymentsUseCase;
        List listE = CollectionsKt.m151033e(this.f118841p.getOriginalJson());
        UserDto userDto = this.f118842q;
        this.f118839n = coroutineScope;
        this.f118838m = 1;
        obj = sendPaymentsUseCase.invoke(listE, userDto, this);
        if (obj == objF) {
            return objF;
        }
        value = ((Result) obj).getValue();
        Purchase purchase = this.f118841p;
        BillingManager billingManager2 = this.f118840o;
        if (Result.m150691i(value)) {
            if (((UserDto) value) == null && (orderId = purchase.getOrderId()) != null && StringsKt.m157971R(orderId, "GPA.", false, 2, null)) {
                Intrinsics.m151741g(purchase);
                billingManager2.m109276x(purchase);
            } else {
                Intrinsics.m151741g(purchase);
                billingManager2.m109272s(purchase);
                MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                BillingManager$purchasesUpdatedListener$1$1$1$1 billingManager$purchasesUpdatedListener$1$1$1$1 = new BillingManager$purchasesUpdatedListener$1$1$1$1(purchase, billingManager2, null);
                this.f118839n = coroutineScope;
                this.f118837l = value;
                this.f118838m = 2;
                if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, billingManager$purchasesUpdatedListener$1$1$1$1, this) == objF) {
                    return objF;
                }
                obj2 = value;
                value = obj2;
            }
        }
        billingManager = this.f118840o;
        thM150688e = Result.m150688e(value);
        if (thM150688e != null) {
            DialogBuilder dialogBuilder2 = DialogBuilder.f117290a;
            FragmentActivity fragmentActivity2 = billingManager.activity;
            if (thM150688e instanceof IOException) {
                iOException = (IOException) thM150688e;
            } else {
                iOException = null;
            }
            if (iOException != null) {
                LoggerKt.m108356c(thM150688e, null, 2, null);
                message = thM150688e.getMessage();
                if (message == null) {
                    message = billingManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117566L7, new Object[0]);
                }
                strM106298u = message;
            } else {
                LoggerKt.m108356c(thM150688e, null, 2, null);
                message = thM150688e.getMessage();
                if (message == null) {
                    message = billingManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117566L7, new Object[0]);
                }
                strM106298u = message;
            }
            materialDialogM108236g = dialogBuilder2.m108236g(fragmentActivity2, strM106298u);
            if (materialDialogM108236g != null) {
                materialDialogM108236g.show();
            }
        }
        return Unit.f175455a;
    }
}
