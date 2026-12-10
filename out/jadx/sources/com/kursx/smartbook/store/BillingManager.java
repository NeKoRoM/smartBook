package com.kursx.smartbook.store;

import androidx.fragment.app.FragmentActivity;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.ProductKt;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.ActivityScoped;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes2.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 f2\u00020\u0001:\u0001gBu\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001d\u0010$\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\"2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b*\u0010%J\u0017\u0010-\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\"2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b/\u0010.J5\u00103\u001a\u00020\"2\u0006\u00100\u001a\u00020\u001e2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u001e2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\"02¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\"¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010\u001b\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010Y\u001a\u00020V8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010]\u001a\u00020Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010a\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010d\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\"\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010e¨\u0006h"}, m150671d2 = {"Lcom/kursx/smartbook/store/BillingManager;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "secretPrefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/store/SendPaymentsUseCase;", "sendPaymentsUseCase", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/common/InstalledFrom;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/store/SendPaymentsUseCase;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "", "C", "()Ljava/lang/String;", "Lkotlin/Function0;", "", "callback", "D", "(Lkotlin/jvm/functions/Function0;)V", "", "code", "v", "(I)Ljava/lang/String;", "w", "Lcom/android/billingclient/api/Purchase;", "purchase", "x", "(Lcom/android/billingclient/api/Purchase;)V", "s", AppLovinEventParameters.PRODUCT_IDENTIFIER, "offerId", "Lkotlin/Function1;", "y", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "u", "()V", "a", "Landroidx/fragment/app/FragmentActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "c", "Lcom/kursx/smartbook/shared/EncrDataImpl;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "e", "Lcom/kursx/smartbook/shared/StringResource;", "f", "Lcom/kursx/smartbook/common/InstalledFrom;", "g", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "h", "Lcom/kursx/smartbook/store/SendPaymentsUseCase;", "i", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "j", "Lcom/kursx/smartbook/shared/Profile;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/NetworkManager;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "Lcom/kursx/smartbook/store/PurchasesCheckerImpl;", "m", "Lcom/kursx/smartbook/store/PurchasesCheckerImpl;", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", C13832nb.f102296q, "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "purchasesUpdatedListener", "Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;", "o", "Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;", "acknowledgePurchaseResponseListener", "Lcom/android/billingclient/api/BillingClient;", TtmlNode.TAG_P, "Lcom/android/billingclient/api/BillingClient;", "billingClient", "", CampaignEx.JSON_KEY_AD_Q, "Z", "isServiceConnected", "r", "I", "serviceConnectionCode", "Lkotlin/jvm/functions/Function1;", "t", "Companion", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BillingManager {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope coroutineScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final EncrDataImpl secretPrefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SendPaymentsUseCase sendPaymentsUseCase;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final PurchasesCheckerImpl purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final PurchasesUpdatedListener purchasesUpdatedListener;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final AcknowledgePurchaseResponseListener acknowledgePurchaseResponseListener;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private BillingClient billingClient;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private boolean isServiceConnected;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private int serviceConnectionCode;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private Function1 callback;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/store/BillingManager$Companion;", "", "<init>", "()V", "", "id", "Lcom/kursx/smartbook/shared/Product;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lcom/kursx/smartbook/shared/Product;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final Product m109281b(String id) {
            for (Product product : Product.m108384c()) {
                if (Intrinsics.m151739e(product.mo108386d(), id)) {
                    return product;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    public BillingManager(FragmentActivity activity, CoroutineScope coroutineScope, EncrDataImpl secretPrefs, AnalyticsImpl analytics, StringResource stringResource, InstalledFrom installedFrom, FirebaseRemoteConfig remoteConfig, SendPaymentsUseCase sendPaymentsUseCase, RegionManagerImpl regionManager, Profile profile, NetworkManager networkManager, Router router, final PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(secretPrefs, "secretPrefs");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(sendPaymentsUseCase, "sendPaymentsUseCase");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        this.activity = activity;
        this.coroutineScope = coroutineScope;
        this.secretPrefs = secretPrefs;
        this.analytics = analytics;
        this.stringResource = stringResource;
        this.installedFrom = installedFrom;
        this.remoteConfig = remoteConfig;
        this.sendPaymentsUseCase = sendPaymentsUseCase;
        this.regionManager = regionManager;
        this.profile = profile;
        this.networkManager = networkManager;
        this.router = router;
        this.purchasesChecker = (PurchasesCheckerImpl) purchasesChecker;
        PurchasesUpdatedListener purchasesUpdatedListener = new PurchasesUpdatedListener() { // from class: com.kursx.smartbook.store.b
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                BillingManager.m109251B(this.f119321a, purchasesChecker, billingResult, list);
            }
        };
        this.purchasesUpdatedListener = purchasesUpdatedListener;
        this.acknowledgePurchaseResponseListener = new AcknowledgePurchaseResponseListener() { // from class: com.kursx.smartbook.store.c
            @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
            public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                BillingManager.m109271r(this.f119328a, billingResult);
            }
        };
        BillingClient billingClientBuild = BillingClient.newBuilder(activity).setListener(purchasesUpdatedListener).enablePendingPurchases().build();
        Intrinsics.m151743i(billingClientBuild, "build(...)");
        this.billingClient = billingClientBuild;
        this.serviceConnectionCode = -5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Unit m109250A() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final void m109251B(BillingManager billingManager, PurchasesChecker purchasesChecker, BillingResult billingResult, List list) {
        Intrinsics.m151744j(billingResult, "billingResult");
        if (billingResult.getResponseCode() == 0 && list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Purchase purchase = (Purchase) it.next();
                String orderId = purchase.getOrderId();
                if ((orderId == null || !StringsKt.m157971R(orderId, "GPA.", false, 2, null)) && billingManager.profile.getUser().getValue() == null) {
                    Router.DefaultImpls.m108935d(billingManager.router, new Router.BottomSheet.Authorization(true), null, 2, null);
                    return;
                }
                String[] strArr = {Product.PREMIUM.mo108386d(), Product.SUBSCRIPTION.mo108386d(), Product.YEAR_SUBSCRIPTION.mo108386d(), Product.YEAR_SUBSCRIPTION_1.mo108386d()};
                Intrinsics.m151741g(purchase);
                if (ArraysKt.m150978h0(strArr, BillingManagerKt.m109286a(purchase))) {
                    billingManager.analytics.mo101014a("SUCCESS_PAYMENT", TuplesKt.m150704a(AppLovinEventTypes.USER_VIEWED_PRODUCT, BillingManagerKt.m109286a(purchase)));
                }
                UserDto userDto = (UserDto) billingManager.profile.getUser().getValue();
                if (userDto != null) {
                    BuildersKt__Builders_commonKt.m158294d(billingManager.coroutineScope, null, null, new BillingManager$purchasesUpdatedListener$1$1(billingManager, purchase, userDto, null), 3, null);
                    return;
                }
                billingManager.m109276x(purchase);
            }
            return;
        }
        if (billingResult.getResponseCode() == 1) {
            billingManager.analytics.mo101014a("GOOGLE_PURCHASE_CANCELED", TuplesKt.m150704a(MBridgeConstans.DYNAMIC_VIEW_WX_APP, ((InstalledFrom.Store) billingManager.installedFrom.invoke()).getValue()));
            return;
        }
        billingManager.analytics.mo101014a("GOOGLE_PURCHASE_ERROR", TuplesKt.m150704a("code", String.valueOf(billingResult.getResponseCode())), TuplesKt.m150704a(MBridgeConstans.DYNAMIC_VIEW_WX_APP, ((InstalledFrom.Store) billingManager.installedFrom.invoke()).getValue()));
        String strInvoke = billingManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117468B, billingManager.remoteConfig.mo101051a("mail"));
        String str = "\n\n" + billingManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117459A, new Object[0]);
        if (billingManager.regionManager.m108430j()) {
            str = str + "\n\n" + billingManager.m109252C();
        }
        ActivityExtensionsKt.m108699f(billingManager.activity, new BillingManager$purchasesUpdatedListener$1$2(billingManager, strInvoke + ((Object) str), purchasesChecker, null));
    }

    /* JADX INFO: renamed from: C */
    private final String m109252C() {
        return "🇷🇺 Если вы из РФ: на экране Настройки - Расширенные настройки - Регион выберите Россия и повторите попытку оплаты.";
    }

    /* JADX INFO: renamed from: D */
    private final void m109253D(final Function0 callback) {
        this.billingClient.startConnection(new BillingClientStateListener() { // from class: com.kursx.smartbook.store.BillingManager$startServiceConnection$1
            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingServiceDisconnected() {
                this.f118851a.serviceConnectionCode = -5;
                this.f118851a.isServiceConnected = false;
            }

            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingSetupFinished(BillingResult billingResult) {
                Intrinsics.m151744j(billingResult, "billingResult");
                this.f118851a.serviceConnectionCode = billingResult.getResponseCode();
                if (billingResult.getResponseCode() == 0) {
                    this.f118851a.isServiceConnected = true;
                    callback.invoke();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m109271r(BillingManager billingManager, BillingResult billingResult) {
        Intrinsics.m151744j(billingResult, "billingResult");
        if (billingResult.getResponseCode() == 0) {
            ContextExtensionsKt.m101034f(billingManager.activity, billingManager.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117919y5, new Object[0]), 0, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public final void m109272s(Purchase purchase) {
        if (INSTANCE.m109281b(BillingManagerKt.m109286a(purchase)) == Product.DONATION) {
            ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
            Intrinsics.m151743i(consumeParamsBuild, "build(...)");
            this.billingClient.consumeAsync(consumeParamsBuild, new ConsumeResponseListener() { // from class: com.kursx.smartbook.store.a
                @Override // com.android.billingclient.api.ConsumeResponseListener
                public final void onConsumeResponse(BillingResult billingResult, String str) {
                    BillingManager.m109273t(billingResult, str);
                }
            });
        } else {
            if (purchase.isAcknowledged()) {
                return;
            }
            AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchase.getPurchaseToken()).build();
            Intrinsics.m151743i(acknowledgePurchaseParamsBuild, "build(...)");
            this.billingClient.acknowledgePurchase(acknowledgePurchaseParamsBuild, this.acknowledgePurchaseResponseListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m109273t(BillingResult billingResult, String str) {
        Intrinsics.m151744j(billingResult, "<unused var>");
        Intrinsics.m151744j(str, "<unused var>");
    }

    /* JADX INFO: renamed from: v */
    private final String m109274v(int code) {
        if (code == -5) {
            return "DISCONNECTED";
        }
        if (code == 12) {
            return "NETWORK ERROR";
        }
        if (code == -2) {
            return "FEATURE NOT SUPPORTED";
        }
        if (code == -1) {
            return "SERVICE DISCONNECTED";
        }
        switch (code) {
            case 1:
                return "USER CANCELED";
            case 2:
                return "SERVICE UNAVAILABLE";
            case 3:
                return "BILLING UNAVAILABLE";
            case 4:
                return "ITEM UNAVAILABLE";
            case 5:
                return "DEVELOPER ERROR";
            case 6:
                return "ERROR";
            case 7:
                return "ITEM ALREADY OWNED";
            case 8:
                return "ITEM NOT OWNED";
            default:
                return "";
        }
    }

    /* JADX INFO: renamed from: w */
    private final void m109275w(Function0 callback) {
        if (this.isServiceConnected) {
            callback.invoke();
        } else {
            m109253D(callback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m109276x(Purchase purchase) {
        ProductDetails productDetails;
        String name;
        ProductDetails productDetails2;
        String name2;
        String name3;
        ProductDetails productDetails3;
        Function1 function1;
        ProductDetails productDetails4;
        String name4;
        if (purchase.getPurchaseState() == 1) {
            String strM109286a = BillingManagerKt.m109286a(purchase);
            Product productM109281b = INSTANCE.m109281b(strM109286a);
            if (Intrinsics.m151739e(strM109286a, Product.OXFORD.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.ADS.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.RECOMMENDATIONS.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.PREMIUM_BOOKS.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.REVERSO.mo108386d())) {
                this.secretPrefs.m108266v(productM109281b, true);
                Function1 function2 = this.callback;
                if (function2 != null) {
                    MutableStateFlow mutableStateFlowM109332s = this.purchasesChecker.m109332s(strM109286a);
                    if (mutableStateFlowM109332s != null && (productDetails = (ProductDetails) mutableStateFlowM109332s.getValue()) != null && (name = productDetails.getName()) != null) {
                        strM109286a = name;
                    }
                    function2.invoke(strM109286a);
                }
            } else {
                Product product = Product.PREMIUM;
                if (Intrinsics.m151739e(strM109286a, product.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.REWORD_PREMIUM.mo108386d())) {
                    this.secretPrefs.m108266v(product, true);
                    Function1 function3 = this.callback;
                    if (function3 != null) {
                        MutableStateFlow mutableStateFlowM109332s2 = this.purchasesChecker.m109332s(strM109286a);
                        if (mutableStateFlowM109332s2 != null && (productDetails2 = (ProductDetails) mutableStateFlowM109332s2.getValue()) != null && (name2 = productDetails2.getName()) != null) {
                            strM109286a = name2;
                        }
                        function3.invoke(strM109286a);
                    }
                } else if (Intrinsics.m151739e(strM109286a, Product.SUBSCRIPTION.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.HALF_YEAR_SUBSCRIPTION.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.YEAR_SUBSCRIPTION.mo108386d()) || Intrinsics.m151739e(strM109286a, Product.YEAR_SUBSCRIPTION_1.mo108386d())) {
                    this.secretPrefs.m108266v(productM109281b, true);
                    Function1 function4 = this.callback;
                    if (function4 != null) {
                        MutableStateFlow mutableStateFlowM109332s3 = this.purchasesChecker.m109332s(strM109286a);
                        if (mutableStateFlowM109332s3 == null || (productDetails3 = (ProductDetails) mutableStateFlowM109332s3.getValue()) == null || (name3 = productDetails3.getName()) == null) {
                            name3 = strM109286a;
                        }
                        function4.invoke(name3);
                    }
                    this.secretPrefs.m108268x(strM109286a);
                } else if (Intrinsics.m151739e(strM109286a, Product.DONATION.mo108386d()) && (function1 = this.callback) != null) {
                    MutableStateFlow mutableStateFlowM109332s4 = this.purchasesChecker.m109332s(strM109286a);
                    if (mutableStateFlowM109332s4 != null && (productDetails4 = (ProductDetails) mutableStateFlowM109332s4.getValue()) != null && (name4 = productDetails4.getName()) != null) {
                        strM109286a = name4;
                    }
                    function1.invoke(strM109286a);
                }
            }
            m109272s(purchase);
            BuildersKt__Builders_commonKt.m158294d(this.coroutineScope, null, null, new BillingManager$handlePurchase$1(this, purchase, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Unit m109277z(BillingManager billingManager, ProductDetails productDetails, Product product, String str) {
        List listR0;
        Object next;
        String strMo108404c = billingManager.purchasesChecker.mo108404c();
        BillingFlowParams.ProductDetailsParams.Builder productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
        List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails();
        String offerToken = null;
        if (subscriptionOfferDetails != null && (listR0 = CollectionsKt.m151142r0(subscriptionOfferDetails)) != null) {
            Iterator it = listR0.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m151739e(((ProductDetails.SubscriptionOfferDetails) next).getOfferId(), str));
            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetailsM109363a = (ProductDetails.SubscriptionOfferDetails) next;
            if (subscriptionOfferDetailsM109363a == null) {
                subscriptionOfferDetailsM109363a = PurchasesCheckerImplKt.m109363a(listR0);
            }
            if (subscriptionOfferDetailsM109363a != null) {
                offerToken = subscriptionOfferDetailsM109363a.getOfferToken();
            }
        }
        if (offerToken != null) {
            productDetails2 = productDetails2.setOfferToken(offerToken);
        }
        BillingFlowParams.Builder productDetailsParamsList = BillingFlowParams.newBuilder().setProductDetailsParamsList(CollectionsKt.m151033e(productDetails2.build()));
        Intrinsics.m151743i(productDetailsParamsList, "setProductDetailsParamsList(...)");
        if (strMo108404c != null && ProductKt.m108393c(product)) {
            productDetailsParamsList = productDetailsParamsList.setSubscriptionUpdateParams(BillingFlowParams.SubscriptionUpdateParams.newBuilder().setOldPurchaseToken(strMo108404c).setSubscriptionReplacementMode(5).build());
        }
        billingManager.billingClient.launchBillingFlow(billingManager.activity, productDetailsParamsList.build());
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: u */
    public final void m109278u() {
        if (this.billingClient.isReady()) {
            this.billingClient.endConnection();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m109279y(String sku, final String offerId, Function1 callback) {
        String str;
        Intrinsics.m151744j(sku, "sku");
        Intrinsics.m151744j(callback, "callback");
        MutableStateFlow mutableStateFlowM109332s = this.purchasesChecker.m109332s(sku);
        final ProductDetails productDetails = mutableStateFlowM109332s != null ? (ProductDetails) mutableStateFlowM109332s.getValue() : null;
        final Product productM109281b = INSTANCE.m109281b(sku);
        if (productDetails != null) {
            this.callback = callback;
            m109275w(new Function0() { // from class: com.kursx.smartbook.store.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BillingManager.m109277z(this.f119334b, productDetails, productM109281b, offerId);
                }
            });
            return;
        }
        String strInvoke = this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117459A, new Object[0]);
        if (ArraysKt.m150978h0(new Integer[]{2, 3}, Integer.valueOf(this.serviceConnectionCode))) {
            str = this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117468B, this.remoteConfig.mo101051a("mail")) + "\n\n" + strInvoke;
        } else {
            String strM109274v = m109274v(this.serviceConnectionCode);
            String strInvoke2 = this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117856r5, new Object[0]);
            String str2 = "\n\n" + strInvoke;
            if (this.regionManager.m108430j()) {
                str2 = str2 + "\n\n" + m109252C();
            }
            str = strM109274v + ": " + strInvoke2 + ((Object) str2);
        }
        ActivityExtensionsKt.m108699f(this.activity, new BillingManager$purchase$2(this, str, null));
        this.analytics.mo101014a("EMPTY_PRODUCT", TuplesKt.m150704a(MBridgeConstans.DYNAMIC_VIEW_WX_APP, ((InstalledFrom.Store) this.installedFrom.invoke()).getValue()), TuplesKt.m150704a("code", String.valueOf(this.serviceConnectionCode)));
        if (this.isServiceConnected) {
            return;
        }
        m109253D(new Function0() { // from class: com.kursx.smartbook.store.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BillingManager.m109250A();
            }
        });
    }
}
