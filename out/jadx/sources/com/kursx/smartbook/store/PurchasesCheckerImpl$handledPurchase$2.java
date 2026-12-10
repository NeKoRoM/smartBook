package com.kursx.smartbook.store;

import android.content.Context;
import android.widget.Toast;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.ProductKt;
import com.kursx.smartbook.shared.PurchasesChecker;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$handledPurchase$2", m151441f = "PurchasesCheckerImpl.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class PurchasesCheckerImpl$handledPurchase$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118931l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ PurchasesCheckerImpl f118932m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Purchase f118933n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Context f118934o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PurchasesCheckerImpl$handledPurchase$2(PurchasesCheckerImpl purchasesCheckerImpl, Purchase purchase, Context context, Continuation continuation) {
        super(2, continuation);
        this.f118932m = purchasesCheckerImpl;
        this.f118933n = purchase;
        this.f118934o = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final void m109336i(Context context, BillingResult billingResult) {
        ContextExtensionsKt.m101033e(context, com.kursx.smartbook.shared.R.string.f117919y5, 0, 2, null);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PurchasesCheckerImpl$handledPurchase$2(this.f118932m, this.f118933n, this.f118934o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((PurchasesCheckerImpl$handledPurchase$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f118931l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (this.f118932m.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String().getUser().getValue() == null && this.f118932m.prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) < this.f118932m.remoteConfig.mo101052b("time_for_old_purchases_handling")) {
            return Unit.f175455a;
        }
        if (this.f118933n.getPurchaseState() == 1) {
            String strM109286a = BillingManagerKt.m109286a(this.f118933n);
            if (Intrinsics.m151739e(strM109286a, Product.OXFORD.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.ADS.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.RECOMMENDATIONS.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.PREMIUM_BOOKS.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.REVERSO.mo108386d())) {
                final Product productM109328x = this.f118932m.m109328x(BillingManagerKt.m109286a(this.f118933n));
                PurchasesCheckerImpl purchasesCheckerImpl = this.f118932m;
                final EncrDataImpl secretPrefs = purchasesCheckerImpl.getSecretPrefs();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$handledPurchase$2$invokeSuspend$$inlined$isPurchased$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(productM109328x.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerImpl)).booleanValue()) {
                    this.f118932m.getSecretPrefs().m108266v(productM109328x, true);
                    Context context = this.f118934o;
                    Toast.makeText(context, context.getString(com.kursx.smartbook.shared.R.string.f117919y5) + "\n" + BillingManagerKt.m109286a(this.f118933n), 1).show();
                }
            } else {
                final Product product = Product.PREMIUM;
                if (Intrinsics.m151739e(strM109286a, product.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.REWORD_PREMIUM.mo108386d())) {
                    if (new Date(this.f118933n.getPurchaseTime()).before(DateTime.f117260a.m108205e().parse("2019-07-09"))) {
                        this.f118932m.prefs.m104932D(SBKey.NMT_FROM_PAST.f112632c, true);
                    }
                    PurchasesCheckerImpl purchasesCheckerImpl2 = this.f118932m;
                    final EncrDataImpl secretPrefs2 = purchasesCheckerImpl2.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$handledPurchase$2$invokeSuspend$$inlined$isPurchased$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerImpl2)).booleanValue()) {
                        PurchasesCheckerImpl purchasesCheckerImpl3 = this.f118932m;
                        final Product product2 = Product.REWORD_PREMIUM;
                        final EncrDataImpl secretPrefs3 = purchasesCheckerImpl3.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$handledPurchase$2$invokeSuspend$$inlined$isPurchased$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerImpl3)).booleanValue()) {
                            this.f118932m.getSecretPrefs().m108266v(product, true);
                            Context context2 = this.f118934o;
                            Toast.makeText(context2, context2.getString(com.kursx.smartbook.shared.R.string.f117919y5) + "\n" + BillingManagerKt.m109286a(this.f118933n), 1).show();
                        }
                    }
                } else {
                    Set setM108389b = Product.INSTANCE.m108389b();
                    ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setM108389b, 10));
                    Iterator it = setM108389b.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Product) it.next()).mo108386d());
                    }
                    if (arrayList.contains(strM109286a)) {
                        final Product productM109328x2 = this.f118932m.m109328x(BillingManagerKt.m109286a(this.f118933n));
                        PurchasesCheckerImpl purchasesCheckerImpl4 = this.f118932m;
                        final EncrDataImpl secretPrefs4 = purchasesCheckerImpl4.getSecretPrefs();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$handledPurchase$2$invokeSuspend$$inlined$isPurchased$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(productM109328x2.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerImpl4)).booleanValue()) {
                            if (ProductKt.m108393c(productM109328x2)) {
                                this.f118932m._yearSubscriptionOrderId.setValue(this.f118933n.getOrderId());
                            }
                            this.f118932m.getSecretPrefs().m108266v(productM109328x2, true);
                            this.f118932m.getSecretPrefs().m108268x(BillingManagerKt.m109286a(this.f118933n));
                            Context context3 = this.f118934o;
                            Toast.makeText(context3, context3.getString(com.kursx.smartbook.shared.R.string.f117919y5) + "\n" + BillingManagerKt.m109286a(this.f118933n), 1).show();
                        }
                    }
                }
            }
            if (!this.f118933n.isAcknowledged()) {
                AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(this.f118933n.getPurchaseToken()).build();
                Intrinsics.m151743i(acknowledgePurchaseParamsBuild, "build(...)");
                BillingClient billingClient = this.f118932m.billingClient;
                final Context context4 = this.f118934o;
                billingClient.acknowledgePurchase(acknowledgePurchaseParamsBuild, new AcknowledgePurchaseResponseListener() { // from class: com.kursx.smartbook.store.i
                    @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
                    public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                        PurchasesCheckerImpl$handledPurchase$2.m109336i(context4, billingResult);
                    }
                });
            }
        }
        return Unit.f175455a;
    }
}
