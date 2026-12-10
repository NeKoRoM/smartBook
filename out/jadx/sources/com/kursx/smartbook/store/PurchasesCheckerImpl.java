package com.kursx.smartbook.store;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientKotlinKt;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.SubscriptionDetails;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.CombineKt;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0015\u0010\u0014J5\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u001b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010!\u001a\u00020\u00122\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b!\u0010\"J \u0010$\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u001fH\u0082@¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J.\u0010,\u001a\u00020\u00122\u001c\u0010+\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0096@¢\u0006\u0004\b,\u0010-J\u001b\u00101\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u0002000.H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\f\u0012\u0006\u0012\u0004\u0018\u000104\u0018\u0001032\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b7\u0010AR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b,\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bE\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001c\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u001c\u0010R\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010OR\u001c\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010OR\u001c\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010OR\u001c\u0010X\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010OR\u001c\u0010Z\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010OR\u001c\u0010\\\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010OR\u001c\u0010^\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010OR\u001c\u0010`\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010OR\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010b0a8\u0006¢\u0006\f\n\u0004\b5\u0010c\u001a\u0004\bd\u0010eR\u001c\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u000104038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010OR\u001c\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010OR\"\u0010m\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010j\u001a\u0004\bk\u0010lR\u001e\u0010o\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010nR(\u0010q\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020&\u0018\u00010\u001e038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010O\u001a\u0004\bG\u0010pR\"\u0010v\u001a\u00020/8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010r\u001a\u0004\b?\u0010s\"\u0004\bt\u0010uR&\u0010y\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020x0w038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010OR,\u0010{\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020x0w0i8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010j\u001a\u0004\bz\u0010lR\u0016\u0010}\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010|¨\u0006~"}, m150671d2 = {"Lcom/kursx/smartbook/store/PurchasesCheckerImpl;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "secretPrefs", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Landroid/content/Context;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/RegionManagerImpl;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "", "z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "y", "Lcom/android/billingclient/api/BillingClient;", "billingClient", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "callback", "B", "(Lcom/android/billingclient/api/BillingClient;Lkotlin/jvm/functions/Function1;)V", "", "Lcom/android/billingclient/api/Purchase;", "result", "w", "(Ljava/util/List;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "purchase", "v", "(Landroid/content/Context;Lcom/android/billingclient/api/Purchase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "id", "Lcom/kursx/smartbook/shared/Product;", "x", "(Ljava/lang/String;)Lcom/kursx/smartbook/shared/Product;", "refreshScreen", "e", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Pair;", "", "", "a", "()Lkotlin/Pair;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/android/billingclient/api/ProductDetails;", "s", "(Ljava/lang/String;)Lkotlinx/coroutines/flow/MutableStateFlow;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/CoroutineScope;", "t", "()Lkotlinx/coroutines/CoroutineScope;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "Lcom/kursx/smartbook/shared/Profile;", "getProfile", "()Lcom/kursx/smartbook/shared/Profile;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "g", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "h", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "i", "Lcom/android/billingclient/api/BillingClient;", "j", "Lkotlinx/coroutines/flow/MutableStateFlow;", "premium", CampaignEx.JSON_KEY_AD_K, "rewordPremium", "l", "oxford", "m", "reverso", C13832nb.f102296q, "recommendations", "o", AbstractC16378b.JSON_KEY_ADS, TtmlNode.TAG_P, "premiumBooks", CampaignEx.JSON_KEY_AD_Q, "donation", "r", "monthlySubscription", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/entities/SubscriptionDetails;", "Lkotlinx/coroutines/flow/Flow;", "u", "()Lkotlinx/coroutines/flow/Flow;", "firstDayTrialDetails", "annualSubscription", "_yearSubscriptionOrderId", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getYearSubscriptionOrderId", "()Lkotlinx/coroutines/flow/StateFlow;", "yearSubscriptionOrderId", "Ljava/util/List;", "purchases", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "purchasesJson", "Z", "()Z", "A", "(Z)V", "hasFakeOrderId", "", "", "_subscriptionStarts", "getSubscriptionStarts", "subscriptionStarts", "()Ljava/lang/String;", "subscriptionUpdateToken", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PurchasesCheckerImpl implements PurchasesChecker {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final StateFlow subscriptionStarts;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EncrDataImpl secretPrefs;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final BillingClient billingClient;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final MutableStateFlow premium;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final MutableStateFlow rewordPremium;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final MutableStateFlow oxford;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final MutableStateFlow reverso;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final MutableStateFlow recommendations;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final MutableStateFlow ads;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final MutableStateFlow premiumBooks;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final MutableStateFlow donation;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final MutableStateFlow monthlySubscription;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Flow firstDayTrialDetails;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final MutableStateFlow annualSubscription;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final MutableStateFlow _yearSubscriptionOrderId;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final StateFlow yearSubscriptionOrderId;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private List purchases;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final MutableStateFlow purchasesJson;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private boolean hasFakeOrderId;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final MutableStateFlow _subscriptionStarts;

    /* JADX INFO: renamed from: com.kursx.smartbook.store.PurchasesCheckerImpl$1 */
    @Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$1", m151441f = "PurchasesCheckerImpl.kt", m151442l = {128, TsExtractor.TS_STREAM_TYPE_AC3}, m151443m = "invokeSuspend")
    static final class C157481 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f118929l;

        C157481(Continuation continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return PurchasesCheckerImpl.this.new C157481(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation continuation) {
            return ((C157481) create(continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f118929l;
            if (i3 != 0) {
                if (i3 == 1) {
                    ResultKt.m150695b(obj);
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m150695b(obj);
                }
                PurchasesCheckerImpl.this.billingClient.endConnection();
                return Unit.f175455a;
            }
            ResultKt.m150695b(obj);
            PurchasesCheckerImpl purchasesCheckerImpl = PurchasesCheckerImpl.this;
            this.f118929l = 1;
            if (purchasesCheckerImpl.m109329y(this) == objF) {
                return objF;
            }
            PurchasesCheckerImpl purchasesCheckerImpl2 = PurchasesCheckerImpl.this;
            this.f118929l = 2;
            if (purchasesCheckerImpl2.m109330z(this) == objF) {
                return objF;
            }
            PurchasesCheckerImpl.this.billingClient.endConnection();
            return Unit.f175455a;
        }
    }

    public PurchasesCheckerImpl(CoroutineScope applicationScope, Context context, EncrDataImpl secretPrefs, Profile profile, Preferences prefs, RegionManagerImpl regionManager, FirebaseRemoteConfig remoteConfig) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(secretPrefs, "secretPrefs");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        this.applicationScope = applicationScope;
        this.context = context;
        this.secretPrefs = secretPrefs;
        this.profile = profile;
        this.prefs = prefs;
        this.regionManager = regionManager;
        this.remoteConfig = remoteConfig;
        BillingClient billingClientBuild = BillingClient.newBuilder(context).setListener(new PurchasesUpdatedListener() { // from class: com.kursx.smartbook.store.h
            @Override // com.android.billingclient.api.PurchasesUpdatedListener
            public final void onPurchasesUpdated(BillingResult billingResult, List list) {
                PurchasesCheckerImpl.m109325r(billingResult, list);
            }
        }).enablePendingPurchases().build();
        Intrinsics.m151743i(billingClientBuild, "build(...)");
        this.billingClient = billingClientBuild;
        this.premium = StateFlowKt.m159308a(null);
        this.rewordPremium = StateFlowKt.m159308a(null);
        this.oxford = StateFlowKt.m159308a(null);
        this.reverso = StateFlowKt.m159308a(null);
        this.recommendations = StateFlowKt.m159308a(null);
        this.ads = StateFlowKt.m159308a(null);
        this.premiumBooks = StateFlowKt.m159308a(null);
        this.donation = StateFlowKt.m159308a(null);
        final MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.monthlySubscription = mutableStateFlowM159308a;
        this.firstDayTrialDetails = new Flow<SubscriptionDetails>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$map$1

            /* JADX INFO: renamed from: com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C157692<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f119006b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ PurchasesCheckerImpl f119007c;

                /* JADX INFO: renamed from: com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes13.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$map$1$2", m151441f = "PurchasesCheckerImpl.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f119008l;

                    /* JADX INFO: renamed from: m */
                    int f119009m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f119008l = obj;
                        this.f119009m |= Integer.MIN_VALUE;
                        return C157692.this.emit(null, this);
                    }
                }

                public C157692(FlowCollector flowCollector, PurchasesCheckerImpl purchasesCheckerImpl) {
                    this.f119006b = flowCollector;
                    this.f119007c = purchasesCheckerImpl;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails;
                    T next;
                    String offerId;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f119009m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f119009m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f119008l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f119009m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f119006b;
                        ProductDetails productDetails = (ProductDetails) obj;
                        SubscriptionDetails subscriptionDetails = null;
                        if (productDetails != null && (subscriptionOfferDetails = productDetails.getSubscriptionOfferDetails()) != null) {
                            Iterator<T> it = subscriptionOfferDetails.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = (T) null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.m151739e(((ProductDetails.SubscriptionOfferDetails) next).getOfferId(), this.f119007c.remoteConfig.mo101051a("first_day_offer")));
                            ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails2 = next;
                            if (subscriptionOfferDetails2 != null && (offerId = subscriptionOfferDetails2.getOfferId()) != null) {
                                List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails2.getPricingPhases().getPricingPhaseList();
                                Intrinsics.m151743i(pricingPhaseList, "getPricingPhaseList(...)");
                                List<ProductDetails.PricingPhase> list = pricingPhaseList;
                                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                                for (ProductDetails.PricingPhase pricingPhase : list) {
                                    int billingCycleCount = Intrinsics.m151739e(pricingPhase.getBillingPeriod(), "P1W") ? pricingPhase.getBillingCycleCount() * 7 : pricingPhase.getBillingCycleCount();
                                    String formattedPrice = pricingPhase.getFormattedPrice();
                                    Intrinsics.m151743i(formattedPrice, "getFormattedPrice(...)");
                                    arrayList.add(new SubscriptionDetails.PricingPhase(StringsKt.m157963J(formattedPrice, ".00", "", false, 4, null), billingCycleCount));
                                }
                                subscriptionDetails = new SubscriptionDetails(offerId, arrayList);
                            }
                        }
                        anonymousClass1.f119009m = 1;
                        if (flowCollector.emit(subscriptionDetails, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlowM159308a.collect(new C157692(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        this.annualSubscription = StateFlowKt.m159308a(null);
        MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(null);
        this._yearSubscriptionOrderId = mutableStateFlowM159308a2;
        this.yearSubscriptionOrderId = FlowKt.m159099c(mutableStateFlowM159308a2);
        this.purchasesJson = StateFlowKt.m159308a(null);
        MutableStateFlow mutableStateFlowM159308a3 = StateFlowKt.m159308a(new HashMap());
        this._subscriptionStarts = mutableStateFlowM159308a3;
        this.subscriptionStarts = FlowKt.m159099c(mutableStateFlowM159308a3);
        m109314B(billingClientBuild, new C157481(null));
    }

    /* JADX INFO: renamed from: B */
    private final void m109314B(BillingClient billingClient, final Function1 callback) {
        billingClient.startConnection(new BillingClientStateListener() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$startServiceConnection$1
            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingServiceDisconnected() {
            }

            @Override // com.android.billingclient.api.BillingClientStateListener
            public void onBillingSetupFinished(BillingResult billingResult) {
                Intrinsics.m151744j(billingResult, "billingResult");
                if (billingResult.getResponseCode() == 0) {
                    BuildersKt__Builders_commonKt.m158294d(this.f119011a.getApplicationScope(), null, null, new C15770x43b40c45(callback, null), 3, null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final void m109325r(BillingResult billingResult, List list) {
        Intrinsics.m151744j(billingResult, "<unused var>");
    }

    /* JADX INFO: renamed from: v */
    private final Object m109326v(Context context, Purchase purchase, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158455c(), new PurchasesCheckerImpl$handledPurchase$2(this, purchase, context, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:106:0x029f  */
    /* JADX WARN: Code duplicated, block: B:117:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:119:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:123:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:125:0x0314  */
    /* JADX WARN: Code duplicated, block: B:128:0x032c  */
    /* JADX WARN: Code duplicated, block: B:129:0x032e  */
    /* JADX WARN: Code duplicated, block: B:131:0x0331  */
    /* JADX WARN: Code duplicated, block: B:134:0x0364  */
    /* JADX WARN: Code duplicated, block: B:146:0x0392  */
    /* JADX WARN: Code duplicated, block: B:148:0x0395  */
    /* JADX WARN: Code duplicated, block: B:150:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:152:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03da  */
    /* JADX WARN: Code duplicated, block: B:157:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:162:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:164:0x0407  */
    /* JADX WARN: Code duplicated, block: B:165:0x0409  */
    /* JADX WARN: Code duplicated, block: B:167:0x041e  */
    /* JADX WARN: Code duplicated, block: B:174:0x044b  */
    /* JADX WARN: Code duplicated, block: B:176:0x044f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0459  */
    /* JADX WARN: Code duplicated, block: B:179:0x045b  */
    /* JADX WARN: Code duplicated, block: B:181:0x0470  */
    /* JADX WARN: Code duplicated, block: B:189:0x049e  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:199:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:200:0x0211 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0235 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0286 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x026e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0254 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x011d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0129  */
    /* JADX WARN: Code duplicated, block: B:52:0x0130  */
    /* JADX WARN: Code duplicated, block: B:54:0x013e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0144  */
    /* JADX WARN: Code duplicated, block: B:57:0x0147  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:60:0x0150  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:70:0x0185  */
    /* JADX WARN: Code duplicated, block: B:72:0x019c  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:78:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x021c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0220  */
    /* JADX WARN: Code duplicated, block: B:98:0x025a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x0182 -> B:69:0x0183). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x01b2 -> B:69:0x0183). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:174:0x044b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: w */
    public final java.lang.Object m109327w(java.util.List r17, android.content.Context r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instruction units count: 1201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.store.PurchasesCheckerImpl.m109327w(java.util.List, android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Product m109328x(String id) {
        for (Product product : Product.m108384c()) {
            if (Intrinsics.m151739e(product.mo108386d(), id)) {
                return product;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:62:0x016a A[Catch: ExceptionInInitializerError -> 0x0037, TryCatch #0 {ExceptionInInitializerError -> 0x0037, blocks: (B:13:0x0032, B:60:0x0162, B:62:0x016a, B:63:0x0170, B:65:0x0176, B:67:0x018d, B:69:0x0193, B:70:0x019c, B:72:0x01a9, B:20:0x0046, B:31:0x00a5, B:33:0x00ad, B:34:0x00b3, B:36:0x00b9, B:38:0x00d0, B:40:0x00d6, B:42:0x00dc, B:44:0x00e2, B:46:0x00ea, B:48:0x00f0, B:49:0x00f9, B:51:0x0106, B:52:0x010a, B:53:0x0123, B:55:0x0129, B:56:0x0149, B:23:0x004d, B:24:0x0066, B:26:0x006c, B:27:0x008c), top: B:77:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0176 A[Catch: ExceptionInInitializerError -> 0x0037, TryCatch #0 {ExceptionInInitializerError -> 0x0037, blocks: (B:13:0x0032, B:60:0x0162, B:62:0x016a, B:63:0x0170, B:65:0x0176, B:67:0x018d, B:69:0x0193, B:70:0x019c, B:72:0x01a9, B:20:0x0046, B:31:0x00a5, B:33:0x00ad, B:34:0x00b3, B:36:0x00b9, B:38:0x00d0, B:40:0x00d6, B:42:0x00dc, B:44:0x00e2, B:46:0x00ea, B:48:0x00f0, B:49:0x00f9, B:51:0x0106, B:52:0x010a, B:53:0x0123, B:55:0x0129, B:56:0x0149, B:23:0x004d, B:24:0x0066, B:26:0x006c, B:27:0x008c), top: B:77:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0170 A[SYNTHETIC] */
    /* JADX INFO: renamed from: y */
    public final Object m109329y(Continuation continuation) {
        PurchasesCheckerImpl$refreshProductDetails$1 purchasesCheckerImpl$refreshProductDetails$1;
        PurchasesCheckerImpl purchasesCheckerImpl;
        PurchasesCheckerImpl purchasesCheckerImpl2;
        ProductDetails.SubscriptionOfferDetails subscriptionOfferDetailsM109363a;
        ProductDetails.PricingPhases pricingPhases;
        List<ProductDetails.PricingPhase> pricingPhaseList;
        ProductDetails.PricingPhase pricingPhase;
        String formattedPrice;
        List<ProductDetails> productDetailsList;
        Product productM109328x;
        ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails;
        MutableStateFlow mutableStateFlowM109332s;
        String formattedPrice2;
        if (continuation instanceof PurchasesCheckerImpl$refreshProductDetails$1) {
            purchasesCheckerImpl$refreshProductDetails$1 = (PurchasesCheckerImpl$refreshProductDetails$1) continuation;
            int i3 = purchasesCheckerImpl$refreshProductDetails$1.f118983o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                purchasesCheckerImpl$refreshProductDetails$1.f118983o = i3 - Integer.MIN_VALUE;
            } else {
                purchasesCheckerImpl$refreshProductDetails$1 = new PurchasesCheckerImpl$refreshProductDetails$1(this, continuation);
            }
        } else {
            purchasesCheckerImpl$refreshProductDetails$1 = new PurchasesCheckerImpl$refreshProductDetails$1(this, continuation);
        }
        Object objQueryProductDetails = purchasesCheckerImpl$refreshProductDetails$1.f118981m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = purchasesCheckerImpl$refreshProductDetails$1.f118983o;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    purchasesCheckerImpl = (PurchasesCheckerImpl) purchasesCheckerImpl$refreshProductDetails$1.f118980l;
                    ResultKt.m150695b(objQueryProductDetails);
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    purchasesCheckerImpl2 = (PurchasesCheckerImpl) purchasesCheckerImpl$refreshProductDetails$1.f118980l;
                    ResultKt.m150695b(objQueryProductDetails);
                }
                productDetailsList = ((ProductDetailsResult) objQueryProductDetails).getProductDetailsList();
                if (productDetailsList != null) {
                    for (ProductDetails productDetails : productDetailsList) {
                        String productId = productDetails.getProductId();
                        Intrinsics.m151743i(productId, "getProductId(...)");
                        productM109328x = purchasesCheckerImpl2.m109328x(productId);
                        oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                        if (oneTimePurchaseOfferDetails != null && (formattedPrice2 = oneTimePurchaseOfferDetails.getFormattedPrice()) != null) {
                            purchasesCheckerImpl2.prefs.m104962y(productM109328x.mo108385b(), formattedPrice2);
                        }
                        String productId2 = productDetails.getProductId();
                        Intrinsics.m151743i(productId2, "getProductId(...)");
                        mutableStateFlowM109332s = purchasesCheckerImpl2.m109332s(productId2);
                        if (mutableStateFlowM109332s != null) {
                            mutableStateFlowM109332s.setValue(productDetails);
                        }
                    }
                }
                return Unit.f175455a;
            }
            ResultKt.m150695b(objQueryProductDetails);
            QueryProductDetailsParams.Builder builderNewBuilder = QueryProductDetailsParams.newBuilder();
            Set setM108389b = Product.INSTANCE.m108389b();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(setM108389b, 10));
            Iterator it = setM108389b.iterator();
            while (it.hasNext()) {
                arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId(((Product) it.next()).mo108386d()).setProductType("subs").build());
            }
            QueryProductDetailsParams queryProductDetailsParamsBuild = builderNewBuilder.setProductList(arrayList).build();
            Intrinsics.m151743i(queryProductDetailsParamsBuild, "build(...)");
            BillingClient billingClient = this.billingClient;
            purchasesCheckerImpl$refreshProductDetails$1.f118980l = this;
            purchasesCheckerImpl$refreshProductDetails$1.f118983o = 1;
            objQueryProductDetails = BillingClientKotlinKt.queryProductDetails(billingClient, queryProductDetailsParamsBuild, purchasesCheckerImpl$refreshProductDetails$1);
            if (objQueryProductDetails == objF) {
                return objF;
            }
            purchasesCheckerImpl = this;
            List<ProductDetails> productDetailsList2 = ((ProductDetailsResult) objQueryProductDetails).getProductDetailsList();
            if (productDetailsList2 != null) {
                for (ProductDetails productDetails2 : productDetailsList2) {
                    String productId3 = productDetails2.getProductId();
                    Intrinsics.m151743i(productId3, "getProductId(...)");
                    Product productM109328x2 = purchasesCheckerImpl.m109328x(productId3);
                    List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = productDetails2.getSubscriptionOfferDetails();
                    if (subscriptionOfferDetails != null && (subscriptionOfferDetailsM109363a = PurchasesCheckerImplKt.m109363a(subscriptionOfferDetails)) != null && (pricingPhases = subscriptionOfferDetailsM109363a.getPricingPhases()) != null && (pricingPhaseList = pricingPhases.getPricingPhaseList()) != null && (pricingPhase = (ProductDetails.PricingPhase) CollectionsKt.m151095I0(pricingPhaseList)) != null && (formattedPrice = pricingPhase.getFormattedPrice()) != null) {
                        purchasesCheckerImpl.prefs.m104962y(productM109328x2.mo108385b(), formattedPrice);
                    }
                    String productId4 = productDetails2.getProductId();
                    Intrinsics.m151743i(productId4, "getProductId(...)");
                    MutableStateFlow mutableStateFlowM109332s2 = purchasesCheckerImpl.m109332s(productId4);
                    if (mutableStateFlowM109332s2 != null) {
                        mutableStateFlowM109332s2.setValue(productDetails2);
                    }
                }
            }
            QueryProductDetailsParams.Builder builderNewBuilder2 = QueryProductDetailsParams.newBuilder();
            List listM108388a = Product.INSTANCE.m108388a();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(listM108388a, 10));
            Iterator it2 = listM108388a.iterator();
            while (it2.hasNext()) {
                arrayList2.add(QueryProductDetailsParams.Product.newBuilder().setProductId(((Product) it2.next()).mo108386d()).setProductType("inapp").build());
            }
            QueryProductDetailsParams queryProductDetailsParamsBuild2 = builderNewBuilder2.setProductList(arrayList2).build();
            Intrinsics.m151743i(queryProductDetailsParamsBuild2, "build(...)");
            BillingClient billingClient2 = purchasesCheckerImpl.billingClient;
            purchasesCheckerImpl$refreshProductDetails$1.f118980l = purchasesCheckerImpl;
            purchasesCheckerImpl$refreshProductDetails$1.f118983o = 2;
            objQueryProductDetails = BillingClientKotlinKt.queryProductDetails(billingClient2, queryProductDetailsParamsBuild2, purchasesCheckerImpl$refreshProductDetails$1);
            if (objQueryProductDetails == objF) {
                return objF;
            }
            purchasesCheckerImpl2 = purchasesCheckerImpl;
            productDetailsList = ((ProductDetailsResult) objQueryProductDetails).getProductDetailsList();
            if (productDetailsList != null) {
                while (r12.hasNext()) {
                    String productId5 = productDetails.getProductId();
                    Intrinsics.m151743i(productId5, "getProductId(...)");
                    productM109328x = purchasesCheckerImpl2.m109328x(productId5);
                    oneTimePurchaseOfferDetails = productDetails.getOneTimePurchaseOfferDetails();
                    if (oneTimePurchaseOfferDetails != null) {
                        purchasesCheckerImpl2.prefs.m104962y(productM109328x.mo108385b(), formattedPrice2);
                    }
                    String productId6 = productDetails.getProductId();
                    Intrinsics.m151743i(productId6, "getProductId(...)");
                    mutableStateFlowM109332s = purchasesCheckerImpl2.m109332s(productId6);
                    if (mutableStateFlowM109332s != null) {
                        mutableStateFlowM109332s.setValue(productDetails);
                    }
                }
            }
            return Unit.f175455a;
        } catch (ExceptionInInitializerError e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    public final Object m109330z(Continuation continuation) {
        PurchasesCheckerImpl$refreshPurchases$1 purchasesCheckerImpl$refreshPurchases$1;
        PurchasesCheckerImpl purchasesCheckerImpl;
        QueryPurchasesParams queryPurchasesParams;
        List list;
        PurchasesCheckerImpl purchasesCheckerImpl2;
        List listT0;
        Context context;
        CoroutineDispatcher coroutineDispatcherM158454b;
        PurchasesCheckerImpl$refreshPurchases$2 purchasesCheckerImpl$refreshPurchases$2;
        if (continuation instanceof PurchasesCheckerImpl$refreshPurchases$1) {
            purchasesCheckerImpl$refreshPurchases$1 = (PurchasesCheckerImpl$refreshPurchases$1) continuation;
            int i3 = purchasesCheckerImpl$refreshPurchases$1.f118988p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                purchasesCheckerImpl$refreshPurchases$1.f118988p = i3 - Integer.MIN_VALUE;
            } else {
                purchasesCheckerImpl$refreshPurchases$1 = new PurchasesCheckerImpl$refreshPurchases$1(this, continuation);
            }
        } else {
            purchasesCheckerImpl$refreshPurchases$1 = new PurchasesCheckerImpl$refreshPurchases$1(this, continuation);
        }
        Object objM158288g = purchasesCheckerImpl$refreshPurchases$1.f118986n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = purchasesCheckerImpl$refreshPurchases$1.f118988p;
        if (i4 != 0) {
            if (i4 == 1) {
                queryPurchasesParams = (QueryPurchasesParams) purchasesCheckerImpl$refreshPurchases$1.f118985m;
                purchasesCheckerImpl = (PurchasesCheckerImpl) purchasesCheckerImpl$refreshPurchases$1.f118984l;
                ResultKt.m150695b(objM158288g);
            } else if (i4 == 2) {
                List list2 = (List) purchasesCheckerImpl$refreshPurchases$1.f118985m;
                PurchasesCheckerImpl purchasesCheckerImpl3 = (PurchasesCheckerImpl) purchasesCheckerImpl$refreshPurchases$1.f118984l;
                ResultKt.m150695b(objM158288g);
                list = list2;
                purchasesCheckerImpl2 = purchasesCheckerImpl3;
                listT0 = CollectionsKt.m151106T0(list, (List) objM158288g);
                context = purchasesCheckerImpl2.context;
                purchasesCheckerImpl$refreshPurchases$1.f118984l = purchasesCheckerImpl2;
                purchasesCheckerImpl$refreshPurchases$1.f118985m = null;
                purchasesCheckerImpl$refreshPurchases$1.f118988p = 3;
                if (purchasesCheckerImpl2.m109327w(listT0, context, purchasesCheckerImpl$refreshPurchases$1) == objF) {
                    return objF;
                }
                coroutineDispatcherM158454b = Dispatchers.m158454b();
                purchasesCheckerImpl$refreshPurchases$2 = new PurchasesCheckerImpl$refreshPurchases$2(purchasesCheckerImpl2, null);
                purchasesCheckerImpl$refreshPurchases$1.f118984l = null;
                purchasesCheckerImpl$refreshPurchases$1.f118988p = 4;
                if (BuildersKt.m158288g(coroutineDispatcherM158454b, purchasesCheckerImpl$refreshPurchases$2, purchasesCheckerImpl$refreshPurchases$1) == objF) {
                    return objF;
                }
            } else if (i4 == 3) {
                purchasesCheckerImpl2 = (PurchasesCheckerImpl) purchasesCheckerImpl$refreshPurchases$1.f118984l;
                ResultKt.m150695b(objM158288g);
                coroutineDispatcherM158454b = Dispatchers.m158454b();
                purchasesCheckerImpl$refreshPurchases$2 = new PurchasesCheckerImpl$refreshPurchases$2(purchasesCheckerImpl2, null);
                purchasesCheckerImpl$refreshPurchases$1.f118984l = null;
                purchasesCheckerImpl$refreshPurchases$1.f118988p = 4;
                if (BuildersKt.m158288g(coroutineDispatcherM158454b, purchasesCheckerImpl$refreshPurchases$2, purchasesCheckerImpl$refreshPurchases$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM158288g);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(objM158288g);
        QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType("inapp").build();
        Intrinsics.m151743i(queryPurchasesParamsBuild, "build(...)");
        QueryPurchasesParams queryPurchasesParamsBuild2 = QueryPurchasesParams.newBuilder().setProductType("subs").build();
        Intrinsics.m151743i(queryPurchasesParamsBuild2, "build(...)");
        CoroutineDispatcher coroutineDispatcherM158454b2 = Dispatchers.m158454b();
        PurchasesCheckerImpl$refreshPurchases$products$1 purchasesCheckerImpl$refreshPurchases$products$1 = new PurchasesCheckerImpl$refreshPurchases$products$1(this, queryPurchasesParamsBuild, null);
        purchasesCheckerImpl$refreshPurchases$1.f118984l = this;
        purchasesCheckerImpl$refreshPurchases$1.f118985m = queryPurchasesParamsBuild2;
        purchasesCheckerImpl$refreshPurchases$1.f118988p = 1;
        objM158288g = BuildersKt.m158288g(coroutineDispatcherM158454b2, purchasesCheckerImpl$refreshPurchases$products$1, purchasesCheckerImpl$refreshPurchases$1);
        if (objM158288g == objF) {
            return objF;
        }
        purchasesCheckerImpl = this;
        queryPurchasesParams = queryPurchasesParamsBuild2;
        List list3 = (List) objM158288g;
        CoroutineDispatcher coroutineDispatcherM158454b3 = Dispatchers.m158454b();
        PurchasesCheckerImpl$refreshPurchases$subscriptions$1 purchasesCheckerImpl$refreshPurchases$subscriptions$1 = new PurchasesCheckerImpl$refreshPurchases$subscriptions$1(purchasesCheckerImpl, queryPurchasesParams, null);
        purchasesCheckerImpl$refreshPurchases$1.f118984l = purchasesCheckerImpl;
        purchasesCheckerImpl$refreshPurchases$1.f118985m = list3;
        purchasesCheckerImpl$refreshPurchases$1.f118988p = 2;
        Object objM158288g2 = BuildersKt.m158288g(coroutineDispatcherM158454b3, purchasesCheckerImpl$refreshPurchases$subscriptions$1, purchasesCheckerImpl$refreshPurchases$1);
        if (objM158288g2 == objF) {
            return objF;
        }
        list = list3;
        objM158288g = objM158288g2;
        purchasesCheckerImpl2 = purchasesCheckerImpl;
        listT0 = CollectionsKt.m151106T0(list, (List) objM158288g);
        context = purchasesCheckerImpl2.context;
        purchasesCheckerImpl$refreshPurchases$1.f118984l = purchasesCheckerImpl2;
        purchasesCheckerImpl$refreshPurchases$1.f118985m = null;
        purchasesCheckerImpl$refreshPurchases$1.f118988p = 3;
        if (purchasesCheckerImpl2.m109327w(listT0, context, purchasesCheckerImpl$refreshPurchases$1) == objF) {
            return objF;
        }
        coroutineDispatcherM158454b = Dispatchers.m158454b();
        purchasesCheckerImpl$refreshPurchases$2 = new PurchasesCheckerImpl$refreshPurchases$2(purchasesCheckerImpl2, null);
        purchasesCheckerImpl$refreshPurchases$1.f118984l = null;
        purchasesCheckerImpl$refreshPurchases$1.f118988p = 4;
        if (BuildersKt.m158288g(coroutineDispatcherM158454b, purchasesCheckerImpl$refreshPurchases$2, purchasesCheckerImpl$refreshPurchases$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: A */
    public void m109331A(boolean z2) {
        this.hasFakeOrderId = z2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x002a  */
    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: a */
    public Pair mo108402a() {
        int i3;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = Product.m108384c().iterator();
        boolean z3 = true;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            final Product product = (Product) it.next();
            if (product == Product.OFFLINE && getRegionManager().m108431m()) {
                z2 = true;
            } else {
                final EncrDataImpl secretPrefs = getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$isAllProductsPurchasedWithCode$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(this)).booleanValue() || ((Boolean) getSecretPrefs().m108259n(product).invoke(this)).booleanValue()) {
                    z2 = true;
                } else {
                    final Profile profile = getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$isAllProductsPurchasedWithCode$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto = (UserDto) profile.getUser().getValue();
                            return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                        }
                    }.invoke(this)).booleanValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            if (!z2) {
                z3 = false;
            }
            arrayList.add(Boolean.valueOf(z2));
        }
        int size = arrayList.size();
        int iPow = 0;
        for (i3 = 0; i3 < size; i3++) {
            if (((Boolean) arrayList.get(i3)).booleanValue()) {
                iPow += (int) Math.pow(2.0d, i3);
            }
        }
        return TuplesKt.m150704a(Boolean.valueOf(z3), Integer.valueOf(iPow));
    }

    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: b, reason: from getter */
    public EncrDataImpl getSecretPrefs() {
        return this.secretPrefs;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:62:0x0127  */
    /* JADX WARN: Code duplicated, block: B:64:0x012a  */
    /* JADX WARN: Code duplicated, block: B:65:0x012c  */
    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: c */
    public String mo108404c() {
        boolean z2;
        List list;
        Object next;
        UserDto userDto;
        boolean zAfter;
        boolean z3;
        String subscriptionEnd;
        String email;
        boolean z4;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        final Product product = Product.SUBSCRIPTION;
        final EncrDataImpl secretPrefs = getSecretPrefs();
        String str = "email";
        boolean z5 = true;
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$hasMonthSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                Intrinsics.m151744j(purchasesChecker, "<this>");
                return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
            }
        }.invoke(this)).booleanValue()) {
            z2 = true;
        } else {
            Profile profile = getProfile();
            UserDto userDto2 = (UserDto) profile.getUser().getValue();
            if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product.mo108386d())) {
                UserDto userDto3 = (UserDto) profile.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd2 = userDto3.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto4 = (UserDto) profile.getUser().getValue();
                        if (userDto4 == null || (email2 = userDto4.getEmail()) == null) {
                            email2 = "email";
                        }
                        LoggerKt.m108355b(e3, email2);
                        zAfter2 = false;
                    }
                }
                if (zAfter2) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (z4) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!z2) {
            return null;
        }
        final Product product2 = Product.YEAR_SUBSCRIPTION;
        final EncrDataImpl secretPrefs2 = getSecretPrefs();
        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$hasYearSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                Intrinsics.m151744j(purchasesChecker, "<this>");
                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
            }
        }.invoke(this)).booleanValue()) {
            final Product product3 = Product.YEAR_SUBSCRIPTION_1;
            final EncrDataImpl secretPrefs3 = getSecretPrefs();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$special$$inlined$hasYearSubscription$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                }
            }.invoke(this)).booleanValue()) {
                Profile profile2 = getProfile();
                UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                if (Intrinsics.m151739e(userDto5 != null ? userDto5.getSubscription() : null, product2.mo108386d())) {
                    userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e4) {
                            UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                            if (userDto6 != null && (email = userDto6.getEmail()) != null) {
                                str = email;
                            }
                            LoggerKt.m108355b(e4, str);
                            zAfter = false;
                        }
                    }
                    if (zAfter) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                } else {
                    UserDto userDto7 = (UserDto) profile2.getUser().getValue();
                    if (Intrinsics.m151739e(userDto7 != null ? userDto7.getSubscription() : null, product3.mo108386d())) {
                        userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto != null) {
                            zAfter = false;
                        } else {
                            zAfter = false;
                        }
                        if (zAfter) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                    } else {
                        z3 = false;
                    }
                }
                if (!z3) {
                    z5 = false;
                }
            }
        }
        if (z5 || (list = this.purchases) == null) {
            return null;
        }
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.m151739e(BillingManagerKt.m109286a((Purchase) next), Product.SUBSCRIPTION.mo108386d()));
        Purchase purchase = (Purchase) next;
        if (purchase != null) {
            return purchase.getPurchaseToken();
        }
        return null;
    }

    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: d, reason: from getter */
    public boolean getHasFakeOrderId() {
        return this.hasFakeOrderId;
    }

    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: e */
    public Object mo108406e(final Function1 function1, Continuation continuation) {
        MutableStateFlow[] mutableStateFlowArr = {this.premium, this.donation, this.monthlySubscription, this.annualSubscription};
        for (int i3 = 0; i3 < 4; i3++) {
            if (mutableStateFlowArr[i3].getValue() == null) {
                BuildersKt__Builders_commonKt.m158294d(this.applicationScope, null, null, new PurchasesCheckerImpl$updateProductDetails$3(this, null), 3, null);
                final Flow[] flowArr = (Flow[]) CollectionsKt.m151137o1(CollectionsKt.m151045q(FlowKt.m159125z(this.premium), FlowKt.m159125z(this.donation), FlowKt.m159125z(this.monthlySubscription), FlowKt.m159125z(this.annualSubscription))).toArray(new Flow[0]);
                Object objM159109j = FlowKt.m159109j(new Flow<Unit>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$updateProductDetails$$inlined$combine$1

                    /* JADX INFO: renamed from: com.kursx.smartbook.store.PurchasesCheckerImpl$updateProductDetails$$inlined$combine$1$3 */
                    /* JADX INFO: loaded from: classes.dex */
                    @Metadata(m150670d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, m150671d2 = {"<anonymous>", "", "R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/FlowCollector;", "it", "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "com.kursx.smartbook.store.PurchasesCheckerImpl$updateProductDetails$$inlined$combine$1$3", m151441f = "PurchasesCheckerImpl.kt", m151442l = {289, 288}, m151443m = "invokeSuspend")
                    @SourceDebugExtension
                    public static final class C157723 extends SuspendLambda implements Function3<FlowCollector<? super Unit>, ProductDetails[], Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: l */
                        int f119018l;

                        /* JADX INFO: renamed from: m */
                        private /* synthetic */ Object f119019m;

                        /* JADX INFO: renamed from: n */
                        /* synthetic */ Object f119020n;

                        /* JADX INFO: renamed from: o */
                        final /* synthetic */ Function1 f119021o;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C157723(Continuation continuation, Function1 function1) {
                            super(3, continuation);
                            this.f119021o = function1;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
                        public final Object invoke(FlowCollector flowCollector, Object[] objArr, Continuation continuation) {
                            C157723 c157723 = new C157723(continuation, this.f119021o);
                            c157723.f119019m = flowCollector;
                            c157723.f119020n = objArr;
                            return c157723.invokeSuspend(Unit.f175455a);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            FlowCollector flowCollector;
                            Object objF = IntrinsicsKt.m151432f();
                            int i3 = this.f119018l;
                            if (i3 != 0) {
                                if (i3 == 1) {
                                    flowCollector = (FlowCollector) this.f119019m;
                                    ResultKt.m150695b(obj);
                                } else {
                                    if (i3 != 2) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.m150695b(obj);
                                }
                                return Unit.f175455a;
                            }
                            ResultKt.m150695b(obj);
                            flowCollector = (FlowCollector) this.f119019m;
                            Function1 function1 = this.f119021o;
                            this.f119019m = flowCollector;
                            this.f119018l = 1;
                            InlineMarker.m151732c(6);
                            Object objInvoke = function1.invoke(this);
                            InlineMarker.m151732c(7);
                            if (objInvoke == objF) {
                                return objF;
                            }
                            Unit unit = Unit.f175455a;
                            this.f119019m = null;
                            this.f119018l = 2;
                            if (flowCollector.emit(unit, this) == objF) {
                                return objF;
                            }
                            return Unit.f175455a;
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector flowCollector, Continuation continuation2) {
                        final Flow[] flowArr2 = flowArr;
                        Object objM159340a = CombineKt.m159340a(flowCollector, flowArr2, new Function0<ProductDetails[]>() { // from class: com.kursx.smartbook.store.PurchasesCheckerImpl$updateProductDetails$$inlined$combine$1.2
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Object[] invoke() {
                                return new ProductDetails[flowArr2.length];
                            }
                        }, new C157723(null, function1), continuation2);
                        return objM159340a == IntrinsicsKt.m151432f() ? objM159340a : Unit.f175455a;
                    }
                }, continuation);
                return objM159109j == IntrinsicsKt.m151432f() ? objM159109j : Unit.f175455a;
            }
        }
        Object objInvoke = function1.invoke(continuation);
        return objInvoke == IntrinsicsKt.m151432f() ? objInvoke : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: f, reason: from getter */
    public RegionManagerImpl getRegionManager() {
        return this.regionManager;
    }

    @Override // com.kursx.smartbook.shared.PurchasesChecker
    /* JADX INFO: renamed from: g, reason: from getter */
    public MutableStateFlow getPurchasesJson() {
        return this.purchasesJson;
    }

    @Override // com.kursx.smartbook.shared.PurchasesChecker
    public Profile getProfile() {
        return this.profile;
    }

    /* JADX INFO: renamed from: s */
    public final MutableStateFlow m109332s(String id) {
        Intrinsics.m151744j(id, "id");
        if (Intrinsics.m151739e(id, Product.PREMIUM.mo108386d())) {
            return this.premium;
        }
        if (Intrinsics.m151739e(id, Product.REWORD_PREMIUM.mo108386d())) {
            return this.rewordPremium;
        }
        if (Intrinsics.m151739e(id, Product.OXFORD.mo108386d())) {
            return this.oxford;
        }
        if (Intrinsics.m151739e(id, Product.REVERSO.mo108386d())) {
            return this.reverso;
        }
        if (Intrinsics.m151739e(id, Product.PREMIUM_BOOKS.mo108386d())) {
            return this.premiumBooks;
        }
        if (Intrinsics.m151739e(id, Product.ADS.mo108386d())) {
            return this.ads;
        }
        if (Intrinsics.m151739e(id, Product.RECOMMENDATIONS.mo108386d())) {
            return this.recommendations;
        }
        if (Intrinsics.m151739e(id, Product.SUBSCRIPTION.mo108386d())) {
            return this.monthlySubscription;
        }
        if (!Intrinsics.m151739e(id, Product.YEAR_SUBSCRIPTION.mo108386d()) && !Intrinsics.m151739e(id, Product.YEAR_SUBSCRIPTION_1.mo108386d())) {
            if (Intrinsics.m151739e(id, Product.DONATION.mo108386d())) {
                return this.donation;
            }
            return null;
        }
        return this.annualSubscription;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final CoroutineScope getApplicationScope() {
        return this.applicationScope;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final Flow getFirstDayTrialDetails() {
        return this.firstDayTrialDetails;
    }
}
