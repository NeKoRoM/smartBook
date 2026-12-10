package com.kursx.smartbook.store.p223vm;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.ViewModelKt;
import androidx.view.result.ActivityResultLauncher;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.json.C13832nb;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.BaseViewModel;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.ProductKt;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.ViewModelFactory;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.store.BillingManager;
import com.kursx.smartbook.store.RefreshPaymentTokens;
import com.kursx.smartbook.store.SendPaymentToken;
import com.kursx.smartbook.store.YooMoneyContract;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import dagger.assisted.AssistedFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b'\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u008c\u0001B\u008b\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\b\b\u0001\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J+\u0010)\u001a\u001e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'0&j\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020'`(H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J5\u00103\u001a\u0002012\u0006\u0010.\u001a\u00020'2\b\u0010/\u001a\u0004\u0018\u00010'2\u0012\u00102\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020100H\u0002¢\u0006\u0004\b3\u00104JM\u0010>\u001a\u00020=2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020'2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u000201002\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020100¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020=¢\u0006\u0004\b@\u0010AJ\r\u0010C\u001a\u00020B¢\u0006\u0004\bC\u0010DJ1\u0010I\u001a\u0002012\u0006\u0010E\u001a\u00020B2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010'2\u000e\u0010H\u001a\n\u0012\u0004\u0012\u00020G\u0018\u00010F¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020'¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020'2\u0006\u0010E\u001a\u00020B¢\u0006\u0004\bM\u0010NJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u0002012\u0006\u0010R\u001a\u00020\u0002H\u0016¢\u0006\u0004\bS\u0010TJ\u000f\u0010U\u001a\u000201H\u0014¢\u0006\u0004\bU\u0010VR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010y\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010>R\u001c\u0010}\u001a\n z*\u0004\u0018\u00010'0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010>R/\u0010\u0085\u0001\u001a\u0015\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020'0\u0080\u0001\u0012\u0004\u0012\u00020w008\u0006¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R#\u0010\u008b\u0001\u001a\t\u0012\u0004\u0012\u00020+0\u0086\u00018\u0006¢\u0006\u0010\n\u0006\b\u0087\u0001\u0010\u0088\u0001\u001a\u0006\b\u0089\u0001\u0010\u008a\u0001¨\u0006\u008d\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModel;", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEvent;", "Lcom/kursx/smartbook/store/vm/StoreViewModelEffect;", "Lcom/kursx/smartbook/store/RefreshPaymentTokens;", "refreshPaymentTokens", "Lcom/kursx/smartbook/store/SendPaymentToken;", "sendPaymentToken", "Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;", "refreshUserUseCase", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/store/BillingManager;", "billingManager", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Landroid/content/Context;", "context", "<init>", "(Lcom/kursx/smartbook/store/RefreshPaymentTokens;Lcom/kursx/smartbook/store/SendPaymentToken;Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/store/BillingManager;Lcom/kursx/smartbook/common/InstalledFrom;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/server/TranslateInspector;Landroid/content/Context;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "()Ljava/util/HashMap;", "", "U", "()Z", "id", "offerId", "Lkotlin/Function1;", "", "showSuccess", "N", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;", "paymentMethodType", "token", AppLovinEventParameters.PRODUCT_IDENTIFIER, "Lcom/kursx/smartbook/server/response/PaymentResponse;", "onSuccess", "", "onFailure", "Lkotlinx/coroutines/Job;", "I", "(Lru/yoomoney/sdk/kassa/payments/checkoutParameters/PaymentMethodType;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/Job;", "R", "()Lkotlinx/coroutines/Job;", "Lcom/kursx/smartbook/shared/Product;", "J", "()Lcom/kursx/smartbook/shared/Product;", AppLovinEventTypes.USER_VIEWED_PRODUCT, "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "yooMoneyLauncher", "C", "(Lcom/kursx/smartbook/shared/Product;Ljava/lang/String;Landroidx/activity/result/ActivityResultLauncher;)V", "S", "()Ljava/lang/String;", "P", "(Lcom/kursx/smartbook/shared/Product;)Ljava/lang/String;", "", "K", "()F", NotificationCompat.CATEGORY_EVENT, "M", "(Lcom/kursx/smartbook/store/vm/StoreViewModelEvent;)V", "f", "()V", "g", "Lcom/kursx/smartbook/store/RefreshPaymentTokens;", "h", "Lcom/kursx/smartbook/store/SendPaymentToken;", "i", "Lcom/kursx/smartbook/shared/interfaces/RefreshUserUseCase;", "j", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "m", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "L", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "o", "Lcom/kursx/smartbook/shared/StringResource;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/store/BillingManager;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/common/InstalledFrom;", "r", "Lcom/kursx/smartbook/shared/routing/Router;", "s", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "t", "Lcom/kursx/smartbook/shared/Profile;", "u", "Lcom/kursx/smartbook/server/TranslateInspector;", "", "v", "versionCode", "kotlin.jvm.PlatformType", "w", "Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "x", "missClickCount", "Lcom/kursx/smartbook/prefs/KeyValue;", "y", "Lkotlin/jvm/functions/Function1;", "getPriceConverter", "()Lkotlin/jvm/functions/Function1;", "priceConverter", "Lkotlinx/coroutines/flow/MutableStateFlow;", "z", "Lkotlinx/coroutines/flow/MutableStateFlow;", "O", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "isAnnualSubscription", "Factory", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class StoreViewModel extends BaseViewModel<StoreViewModelEvent, StoreViewModelEffect> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final RefreshPaymentTokens refreshPaymentTokens;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SendPaymentToken sendPaymentToken;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final RefreshUserUseCase refreshUserUseCase;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final BillingManager billingManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final TranslateInspector translateInspector;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final int versionCode;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final String packageName;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private int missClickCount;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Function1 priceConverter;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final MutableStateFlow isAnnualSubscription;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m150671d2 = {"Lcom/kursx/smartbook/store/vm/StoreViewModel$Factory;", "Lcom/kursx/smartbook/shared/ViewModelFactory;", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends ViewModelFactory<StoreViewModel> {
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f119451a;

        static {
            int[] iArr = new int[Product.values().length];
            try {
                iArr[Product.SUBSCRIPTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Product.YEAR_SUBSCRIPTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Product.PREMIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Product.REWORD_PREMIUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Product.DONATION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f119451a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x00fe  */
    public StoreViewModel(RefreshPaymentTokens refreshPaymentTokens, SendPaymentToken sendPaymentToken, RefreshUserUseCase refreshUserUseCase, RegionManagerImpl regionManager, Preferences prefs, AnalyticsImpl analytics, PurchasesChecker purchasesChecker, FirebaseRemoteConfig remoteConfig, StringResource stringResource, BillingManager billingManager, InstalledFrom installedFrom, Router router, EncrDataImpl encrData, Profile profile, TranslateInspector translateInspector, Context context) {
        boolean z2;
        Intrinsics.m151744j(refreshPaymentTokens, "refreshPaymentTokens");
        Intrinsics.m151744j(sendPaymentToken, "sendPaymentToken");
        Intrinsics.m151744j(refreshUserUseCase, "refreshUserUseCase");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(billingManager, "billingManager");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(context, "context");
        this.refreshPaymentTokens = refreshPaymentTokens;
        this.sendPaymentToken = sendPaymentToken;
        this.refreshUserUseCase = refreshUserUseCase;
        this.regionManager = regionManager;
        this.prefs = prefs;
        this.analytics = analytics;
        this.purchasesChecker = purchasesChecker;
        this.remoteConfig = remoteConfig;
        this.stringResource = stringResource;
        this.billingManager = billingManager;
        this.installedFrom = installedFrom;
        this.router = router;
        this.encrData = encrData;
        this.profile = profile;
        this.translateInspector = translateInspector;
        this.versionCode = ContextExtensionsKt.m101035g(context);
        this.packageName = context.getPackageName();
        this.priceConverter = new Function1() { // from class: com.kursx.smartbook.store.vm.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(StoreViewModel.m109589Q(this.f119503b, (KeyValue) obj));
            }
        };
        List listM108390c = Product.INSTANCE.m108390c();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM108390c, 10));
        Iterator it = listM108390c.iterator();
        while (it.hasNext()) {
            arrayList.add(((Product) it.next()).mo108386d());
        }
        if (CollectionsKt.m151126j0(arrayList, this.encrData.m108270z())) {
            z2 = true;
        } else {
            UserDto userDto = (UserDto) this.profile.getUser().getValue();
            if (CollectionsKt.m151126j0(arrayList, userDto != null ? userDto.getSubscription() : null)) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        this.isAnnualSubscription = StateFlowKt.m159308a(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: D */
    public static /* synthetic */ void m109583D(StoreViewModel storeViewModel, Product product, String str, ActivityResultLauncher activityResultLauncher, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            str = null;
        }
        storeViewModel.m109605C(product, str, activityResultLauncher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m109584E(StoreViewModel storeViewModel, final String it) {
        Intrinsics.m151744j(it, "it");
        storeViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.store.vm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StoreViewModel.m109585F(it);
            }
        });
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final StoreViewModelEffect m109585F(String str) {
        return new StoreViewModelEffect.ShowSuccess(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final StoreViewModelEffect m109586G() {
        return StoreViewModelEffect.ShowUserDialog.f119483a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final StoreViewModelEffect m109587H(Product product) {
        return new StoreViewModelEffect.ShowStoreSite(product.mo108386d());
    }

    /* JADX INFO: renamed from: N */
    private final void m109588N(String id, String offerId, Function1 showSuccess) {
        this.billingManager.m109279y(id, offerId, showSuccess);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final int m109589Q(StoreViewModel storeViewModel, KeyValue keyValue) throws IOException {
        int i3;
        String strSubstring;
        Intrinsics.m151744j(keyValue, "keyValue");
        String strM104946g = storeViewModel.prefs.m104946g(keyValue);
        int iE0 = StringsKt.m158023e0(strM104946g);
        while (true) {
            if (-1 >= iE0) {
                strSubstring = "";
                break;
            }
            if (Character.isDigit(strM104946g.charAt(iE0))) {
                strSubstring = strM104946g.substring(0, iE0 + 1);
                Intrinsics.m151743i(strSubstring, "substring(...)");
                break;
            }
            iE0--;
        }
        String strJ = StringsKt.m157963J(strSubstring, StringUtils.COMMA, ".", false, 4, null);
        StringBuilder sb = new StringBuilder();
        int length = strJ.length();
        for (i3 = 0; i3 < length; i3++) {
            char cCharAt = strJ.charAt(i3);
            if (Character.isDigit(cCharAt) || cCharAt == '.') {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        if (new Regex(".*\\D00$").m157911i(string)) {
            string = StringsKt.m158078w1(string, 3);
        }
        return (int) Float.parseFloat(string);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final HashMap m109590T() {
        Object objM87083n = new Gson().m87083n(this.prefs.m104947h(SBKey.YOO_KASSA_TOKENS.f112739c, JsonUtils.EMPTY_JSON), new TypeToken<HashMap<String, String>>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$tokens$type$1
        }.m87432d());
        Intrinsics.m151743i(objM87083n, "fromJson(...)");
        return (HashMap) objM87083n;
    }

    /* JADX INFO: renamed from: U */
    private final boolean m109591U() {
        return !this.translateInspector.m106125b() || this.profile.m108398e() || this.installedFrom.invoke() == InstalledFrom.Store.Rustore || (this.remoteConfig.mo101053c("yoo_kassa") && this.versionCode <= this.remoteConfig.mo101052b("yoo_version") && !DateTime.f117260a.m108209j(this.prefs)) || this.prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) > 30;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:101:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:103:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:109:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:112:0x0220  */
    /* JADX WARN: Code duplicated, block: B:113:0x0244  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:98:0x01cd  */
    /* JADX INFO: renamed from: C */
    public final void m109605C(final Product product, String offerId, ActivityResultLauncher yooMoneyLauncher) {
        UserDto userDto;
        boolean zAfter;
        boolean z2;
        String str;
        String str2;
        String str3;
        int iMo101052b;
        int i3;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(product, "product");
        DateTime dateTime = DateTime.f117260a;
        if (dateTime.m108209j(this.prefs) || this.regionManager.m108430j() || this.prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) < this.remoteConfig.mo101052b("time_for_old_purchases_handling")) {
            if (this.profile.getUser().getValue() == null) {
                Router.DefaultImpls.m108935d(this.router, new Router.BottomSheet.Authorization(true), null, 2, null);
                return;
            }
            UserDto userDto2 = (UserDto) this.profile.getUser().getValue();
            if ((userDto2 != null ? userDto2.getId() : null) == null) {
                Router.DefaultImpls.m108935d(this.router, Router.BottomSheet.EmailConfirmation.f118296a, null, 2, null);
                return;
            }
        }
        if (!this.regionManager.m108430j()) {
            this.analytics.mo101014a("START_PAYMENT", TuplesKt.m150704a(AppLovinEventTypes.USER_VIEWED_PRODUCT, product.mo108386d()));
            if (this.encrData.m108270z() == null && (userDto = (UserDto) this.profile.getUser().getValue()) != null) {
                userDto.getSubscription();
            }
            m109588N(product.mo108386d(), offerId, new Function1() { // from class: com.kursx.smartbook.store.vm.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StoreViewModel.m109584E(this.f119502b, (String) obj);
                }
            });
            return;
        }
        String strM108270z = this.encrData.m108270z();
        if (strM108270z == null) {
            UserDto userDto3 = (UserDto) this.profile.getUser().getValue();
            strM108270z = userDto3 != null ? userDto3.getSubscription() : null;
        }
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        Profile profile = purchasesChecker.getProfile();
        UserDto userDto4 = (UserDto) profile.getUser().getValue();
        if (userDto4 == null || (subscriptionEnd = userDto4.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = dateTime.m108210k(subscriptionEnd).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto5 = (UserDto) profile.getUser().getValue();
                if (userDto5 == null || (email = userDto5.getEmail()) == null) {
                    email = "email";
                }
                LoggerKt.m108355b(e3, email);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product2 = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$buy$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product2.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                final Product product3 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$buy$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product3.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product4 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.mo108403b();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$buy$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product4.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product5 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$buy$$inlined$isSubscribed$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product5.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2 && ProductKt.m108392b(product) && Intrinsics.m151739e(strM108270z, product.mo108386d())) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.store.vm.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StoreViewModel.m109586G();
                }
            });
            return;
        }
        this.analytics.mo101014a("START_PAYMENT", TuplesKt.m150704a(AppLovinEventTypes.USER_VIEWED_PRODUCT, product.mo108386d()));
        if (this.missClickCount >= 3 || !m109591U()) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.store.vm.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return StoreViewModel.m109587H(product);
                }
            });
            return;
        }
        this.analytics.mo101014a("YOO_PAYMENT", TuplesKt.m150704a(AppLovinEventTypes.USER_VIEWED_PRODUCT, product.mo108386d()));
        if (ProductKt.m108391a(product)) {
            str = "Месячная подписка";
        } else if (ProductKt.m108393c(product)) {
            str = "Годовая подписка";
        } else if (product == Product.PREMIUM) {
            str = "Ограниченный доступ";
        } else if (product == Product.REWORD_PREMIUM) {
            str = "Ограниченный доступ со скидой Reword";
        } else if (product != Product.DONATION) {
            return;
        } else {
            str = "Донат";
        }
        String str4 = str;
        if (ProductKt.m108391a(product)) {
            str2 = "Разовая оплата подписки на один месяц";
        } else {
            if (!ProductKt.m108393c(product)) {
                if (product == Product.PREMIUM || product == Product.REWORD_PREMIUM) {
                    str3 = "Доступ к ограниченному списку платных возможностей";
                } else if (product != Product.DONATION) {
                    return;
                } else {
                    str2 = "Благодарность разработчику";
                }
                if (ProductKt.m108391a(product)) {
                    iMo101052b = this.remoteConfig.mo101052b("yoo_subscription_month");
                } else if (ProductKt.m108393c(product)) {
                    iMo101052b = this.remoteConfig.mo101052b("yoo_subscription_year");
                } else if (product == Product.PREMIUM) {
                    iMo101052b = this.remoteConfig.mo101052b("yoo_premium");
                } else if (product == Product.REWORD_PREMIUM) {
                    iMo101052b = this.remoteConfig.mo101052b("yoo_premium_reword");
                } else if (product == Product.DONATION) {
                    return;
                } else {
                    iMo101052b = this.remoteConfig.mo101052b("yoo_premium_donation");
                }
                i3 = iMo101052b;
                this.missClickCount++;
                BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new StoreViewModel$buy$2(this, null), 3, null);
                if (yooMoneyLauncher != null) {
                    throw new IllegalStateException("YooMoneyLauncher is null");
                }
                yooMoneyLauncher.m420a(new YooMoneyContract.Dto(this.remoteConfig.mo101051a("auth_client_id"), this.remoteConfig.mo101051a("shop_id"), this.remoteConfig.mo101051a("shop_id"), str4, str3, i3, product.mo108386d()));
            }
            str2 = "Разовая оплата подписки на один год";
        }
        str3 = str2;
        if (ProductKt.m108391a(product)) {
            iMo101052b = this.remoteConfig.mo101052b("yoo_subscription_month");
        } else if (ProductKt.m108393c(product)) {
            iMo101052b = this.remoteConfig.mo101052b("yoo_subscription_year");
        } else if (product == Product.PREMIUM) {
            iMo101052b = this.remoteConfig.mo101052b("yoo_premium");
        } else if (product == Product.REWORD_PREMIUM) {
            iMo101052b = this.remoteConfig.mo101052b("yoo_premium_reword");
        } else if (product == Product.DONATION) {
            return;
        } else {
            iMo101052b = this.remoteConfig.mo101052b("yoo_premium_donation");
        }
        i3 = iMo101052b;
        this.missClickCount++;
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new StoreViewModel$buy$2(this, null), 3, null);
        if (yooMoneyLauncher != null) {
            throw new IllegalStateException("YooMoneyLauncher is null");
        }
        yooMoneyLauncher.m420a(new YooMoneyContract.Dto(this.remoteConfig.mo101051a("auth_client_id"), this.remoteConfig.mo101051a("shop_id"), this.remoteConfig.mo101051a("shop_id"), str4, str3, i3, product.mo108386d()));
    }

    /* JADX INFO: renamed from: I */
    public final Job m109606I(PaymentMethodType paymentMethodType, String token, String sku, Function1 onSuccess, Function1 onFailure) {
        Intrinsics.m151744j(paymentMethodType, "paymentMethodType");
        Intrinsics.m151744j(token, "token");
        Intrinsics.m151744j(sku, "sku");
        Intrinsics.m151744j(onSuccess, "onSuccess");
        Intrinsics.m151744j(onFailure, "onFailure");
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new StoreViewModel$createPayment$1(this, token, sku, paymentMethodType, onSuccess, onFailure, null), 3, null);
    }

    /* JADX INFO: renamed from: J */
    public final Product m109607J() {
        return ((Boolean) this.isAnnualSubscription.getValue()).booleanValue() ? Product.YEAR_SUBSCRIPTION_1 : Product.SUBSCRIPTION;
    }

    /* JADX INFO: renamed from: K */
    public final float m109608K() {
        try {
            Function1 function1 = this.priceConverter;
            KeyValue.Companion companion = KeyValue.INSTANCE;
            int iIntValue = ((Number) function1.invoke(companion.m104923w())).intValue();
            int iIntValue2 = ((Number) this.priceConverter.invoke(companion.m104925y())).intValue();
            float f3 = ((iIntValue2 - iIntValue) / iIntValue2) * 100.0f;
            if (1.0f > f3 || f3 > 99.0f) {
                return 16.666666f;
            }
            return f3;
        } catch (NumberFormatException e3) {
            e3.printStackTrace();
            return 16.666666f;
        }
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final PurchasesChecker getPurchasesChecker() {
        return this.purchasesChecker;
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public void mo103456j(StoreViewModelEvent event) {
        Intrinsics.m151744j(event, "event");
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final MutableStateFlow getIsAnnualSubscription() {
        return this.isAnnualSubscription;
    }

    /* JADX INFO: renamed from: P */
    public final String m109612P(Product product) {
        String strM104946g;
        int iMo101052b;
        Intrinsics.m151744j(product, "product");
        if (this.regionManager.m108430j()) {
            int i3 = WhenMappings.f119451a[product.ordinal()];
            if (i3 == 1) {
                iMo101052b = this.remoteConfig.mo101052b("yoo_subscription_month");
            } else if (i3 == 2) {
                iMo101052b = this.remoteConfig.mo101052b("yoo_subscription_year");
            } else if (i3 == 3) {
                iMo101052b = this.remoteConfig.mo101052b("yoo_premium");
            } else if (i3 == 4) {
                iMo101052b = this.remoteConfig.mo101052b("yoo_premium_reword");
            } else {
                if (i3 != 5) {
                    throw new IllegalArgumentException("Unknown product");
                }
                iMo101052b = this.remoteConfig.mo101052b("yoo_premium_donation");
            }
            strM104946g = iMo101052b + " ₽";
        } else {
            strM104946g = this.prefs.m104946g(product.mo108385b());
        }
        return StringsKt.m157963J(strM104946g, ".00", "", false, 4, null);
    }

    /* JADX INFO: renamed from: R */
    public final Job m109613R() {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new StoreViewModel$refreshUser$1(this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007d  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x0164  */
    /* JADX WARN: Code duplicated, block: B:72:0x016a  */
    /* JADX INFO: renamed from: S */
    public final String m109614S() {
        boolean z2;
        boolean z3;
        boolean zAfter;
        String subscriptionEnd;
        String email;
        boolean z4;
        UserDto userDto;
        boolean zAfter2;
        boolean z5;
        String subscriptionEnd2;
        String email2;
        String str = "email";
        if (!((Boolean) this.isAnnualSubscription.getValue()).booleanValue()) {
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$subscriptionButtonText$$inlined$hasMonthSubscription$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z2 = true;
            } else {
                Profile profile = purchasesChecker.getProfile();
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product.mo108386d())) {
                    UserDto userDto3 = (UserDto) profile.getUser().getValue();
                    if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto4 = (UserDto) profile.getUser().getValue();
                            if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                                str = email;
                            }
                            LoggerKt.m108355b(e3, str);
                            zAfter = false;
                        }
                    }
                    if (zAfter) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    z3 = false;
                }
                if (z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            return z2 ? this.stringResource.invoke(R.string.f117509F4, new Object[0]) : this.stringResource.invoke(R.string.f117811m5, m109612P(Product.SUBSCRIPTION));
        }
        PurchasesChecker purchasesChecker2 = this.purchasesChecker;
        final Product product2 = Product.YEAR_SUBSCRIPTION;
        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker2.mo108403b();
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$subscriptionButtonText$$inlined$hasYearSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                Intrinsics.m151744j(purchasesChecker3, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
            }
        }.invoke(purchasesChecker2)).booleanValue()) {
            z4 = true;
        } else {
            final Product product3 = Product.YEAR_SUBSCRIPTION_1;
            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker2.mo108403b();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.vm.StoreViewModel$subscriptionButtonText$$inlined$hasYearSubscription$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                }
            }.invoke(purchasesChecker2)).booleanValue()) {
                z4 = true;
            } else {
                Profile profile2 = purchasesChecker2.getProfile();
                UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                if (Intrinsics.m151739e(userDto5 != null ? userDto5.getSubscription() : null, product2.mo108386d())) {
                    userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto != null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
                        zAfter2 = false;
                    } else {
                        try {
                            zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                        } catch (NumberFormatException e4) {
                            UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                            if (userDto6 != null && (email2 = userDto6.getEmail()) != null) {
                                str = email2;
                            }
                            LoggerKt.m108355b(e4, str);
                            zAfter2 = false;
                        }
                    }
                    if (zAfter2) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                } else {
                    UserDto userDto7 = (UserDto) profile2.getUser().getValue();
                    if (Intrinsics.m151739e(userDto7 != null ? userDto7.getSubscription() : null, product3.mo108386d())) {
                        userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto != null) {
                            zAfter2 = false;
                        } else {
                            zAfter2 = false;
                        }
                        if (zAfter2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    } else {
                        z5 = false;
                    }
                }
                if (z5) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
        }
        return z4 ? this.stringResource.invoke(R.string.f117787k, new Object[0]) : this.stringResource.invoke(R.string.f117820n5, m109612P(Product.YEAR_SUBSCRIPTION), 12);
    }

    @Override // androidx.p504lifecycle.ViewModel
    /* JADX INFO: renamed from: f */
    protected void mo31059f() {
        this.billingManager.m109278u();
    }
}
