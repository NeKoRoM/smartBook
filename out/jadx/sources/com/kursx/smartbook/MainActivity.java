package com.kursx.smartbook;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.view.result.ActivityResultLauncher;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.home.Referrer;
import com.kursx.smartbook.onyx.OnyxApi;
import com.kursx.smartbook.p211db.Hacker;
import com.kursx.smartbook.p211db.OfflineTranslationMigration;
import com.kursx.smartbook.p211db.repository.NotificationsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.User;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlay;
import com.kursx.smartbook.store.RegisterDonate;
import com.kursx.smartbook.store.StoreFragment;
import com.kursx.smartbook.store.YooMoneyContract;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import p500.p501.C28179up;
import p500.p501.iab;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\bR(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001f\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010(\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b!\u0010\"\u0012\u0004\b'\u0010\u0003\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010x\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR#\u0010\u0080\u0001\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0088\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R*\u0010\u0090\u0001\u001a\u00030\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R*\u0010\u0098\u0001\u001a\u00030\u0091\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R*\u0010 \u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R*\u0010¨\u0001\u001a\u00030¡\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001\"\u0006\b¦\u0001\u0010§\u0001R*\u0010°\u0001\u001a\u00030©\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R*\u0010¸\u0001\u001a\u00030±\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001\"\u0006\b¶\u0001\u0010·\u0001R!\u0010¾\u0001\u001a\u00030¹\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R.\u0010Æ\u0001\u001a\u0014\u0012\u000f\u0012\r Á\u0001*\u0005\u0018\u00010À\u00010À\u00010¿\u00018\u0006¢\u0006\u0010\n\u0006\bÂ\u0001\u0010Ã\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0018\u0010Ê\u0001\u001a\u00030Ç\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010É\u0001¨\u0006Ë\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/MainActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "V0", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "m0", "onNewIntent", "Ldagger/Lazy;", "Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "j", "Ldagger/Lazy;", "C0", "()Ldagger/Lazy;", "setDefaultViewModelFactory", "(Ldagger/Lazy;)V", "defaultViewModelFactory", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "N0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lkotlinx/coroutines/CoroutineScope;", "l", "Lkotlinx/coroutines/CoroutineScope;", "A0", "()Lkotlinx/coroutines/CoroutineScope;", "setApplicationScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "getApplicationScope$annotations", "applicationScope", "Lcom/kursx/smartbook/shared/UpdatesManager;", "m", "Lcom/kursx/smartbook/shared/UpdatesManager;", "R0", "()Lcom/kursx/smartbook/shared/UpdatesManager;", "setUpdatesManager", "(Lcom/kursx/smartbook/shared/UpdatesManager;)V", "updatesManager", "Lcom/kursx/smartbook/prefs/Preferences;", C13832nb.f102296q, "Lcom/kursx/smartbook/prefs/Preferences;", "I0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/routing/Router;", "o", "Lcom/kursx/smartbook/shared/routing/Router;", "O0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "z0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/home/Referrer;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/home/Referrer;", "L0", "()Lcom/kursx/smartbook/home/Referrer;", "setReferrer", "(Lcom/kursx/smartbook/home/Referrer;)V", "referrer", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "r", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "s", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "T0", "()Lcom/kursx/smartbook/auth/UserEmailProvider;", "setUserEmailProvider", "(Lcom/kursx/smartbook/auth/UserEmailProvider;)V", "userEmailProvider", "Lcom/kursx/smartbook/shared/NetworkManager;", "t", "Lcom/kursx/smartbook/shared/NetworkManager;", "E0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/db/Hacker;", "u", "Lcom/kursx/smartbook/db/Hacker;", "D0", "()Lcom/kursx/smartbook/db/Hacker;", "setHacker", "(Lcom/kursx/smartbook/db/Hacker;)V", "hacker", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "v", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "K0", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "setRecommendationsRepository", "(Lcom/kursx/smartbook/db/repository/RecommendationsRepository;)V", "recommendationsRepository", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "w", "Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "G0", "()Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;", "setOfflineTranslationDao", "(Lcom/kursx/smartbook/database/dao/OfflineTranslationDao;)V", "offlineTranslationDao", "Lcom/kursx/smartbook/db/repository/NotificationsRepository;", "x", "Lcom/kursx/smartbook/db/repository/NotificationsRepository;", "F0", "()Lcom/kursx/smartbook/db/repository/NotificationsRepository;", "setNotificationsRepository", "(Lcom/kursx/smartbook/db/repository/NotificationsRepository;)V", "notificationsRepository", "Lcom/kursx/smartbook/DeepLinkHandler;", "y", "Lcom/kursx/smartbook/DeepLinkHandler;", "B0", "()Lcom/kursx/smartbook/DeepLinkHandler;", "setDeepLinkHandler", "(Lcom/kursx/smartbook/DeepLinkHandler;)V", "deepLinkHandler", "Lcom/kursx/smartbook/onyx/OnyxApi;", "z", "Lcom/kursx/smartbook/onyx/OnyxApi;", "H0", "()Lcom/kursx/smartbook/onyx/OnyxApi;", "setOnyxApi", "(Lcom/kursx/smartbook/onyx/OnyxApi;)V", "onyxApi", "Lcom/kursx/smartbook/shared/Profile;", "A", "Lcom/kursx/smartbook/shared/Profile;", "J0", "()Lcom/kursx/smartbook/shared/Profile;", "setProfile", "(Lcom/kursx/smartbook/shared/Profile;)V", Scopes.PROFILE, "Lcom/kursx/smartbook/auth/UserDialog;", "B", "Lcom/kursx/smartbook/auth/UserDialog;", "S0", "()Lcom/kursx/smartbook/auth/UserDialog;", "setUserDialog", "(Lcom/kursx/smartbook/auth/UserDialog;)V", "userDialog", "Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "C", "Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "P0", "()Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;", "setSendTimeStatisticsToGooglePlay", "(Lcom/kursx/smartbook/statistics/usecase/SendTimeStatisticsToGooglePlay;)V", "sendTimeStatisticsToGooglePlay", "Lcom/kursx/smartbook/store/RegisterDonate;", "D", "Lcom/kursx/smartbook/store/RegisterDonate;", "M0", "()Lcom/kursx/smartbook/store/RegisterDonate;", "setRegisterDonate", "(Lcom/kursx/smartbook/store/RegisterDonate;)V", "registerDonate", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "E", "Lkotlin/Lazy;", "Q0", "()Lcom/kursx/smartbook/store/vm/StoreViewModel;", "storeViewModel", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "kotlin.jvm.PlatformType", "F", "Landroidx/activity/result/ActivityResultLauncher;", "U0", "()Landroidx/activity/result/ActivityResultLauncher;", "yooMoneyContract", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class MainActivity extends Hilt_MainActivity {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Profile profile;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public UserDialog userDialog;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlay;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public RegisterDonate registerDonate;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy storeViewModel;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final ActivityResultLauncher yooMoneyContract;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public dagger.Lazy defaultViewModelFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public CoroutineScope applicationScope;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public UpdatesManager updatesManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Referrer referrer;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public UserEmailProvider userEmailProvider;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Hacker hacker;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public OfflineTranslationDao offlineTranslationDao;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public NotificationsRepository notificationsRepository;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public DeepLinkHandler deepLinkHandler;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public OnyxApi onyxApi;

    /* JADX INFO: renamed from: com.kursx.smartbook.MainActivity$onCreate$2 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.MainActivity$onCreate$2", m151441f = "MainActivity.kt", m151442l = {177, 178}, m151443m = "invokeSuspend")
    static final class C143902 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f105473l;

        C143902(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m99981i(MainActivity mainActivity) {
            String strM100153a = mainActivity.m99963T0().m100153a();
            if (strM100153a != null) {
                new User().synchronise(strM100153a, mainActivity.m99948E0());
            }
            return Unit.f175455a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MainActivity.this.new C143902(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C143902) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f105473l;
            if (i3 != 0) {
                if (i3 == 1) {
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
            Hacker hackerM99947D0 = MainActivity.this.m99947D0();
            final MainActivity mainActivity = MainActivity.this;
            hackerM99947D0.m101358b(new Function0() { // from class: com.kursx.smartbook.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return MainActivity.C143902.m99981i(mainActivity);
                }
            });
            SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlayM99959P0 = MainActivity.this.m99959P0();
            MainActivity mainActivity2 = MainActivity.this;
            this.f105473l = 1;
            if (sendTimeStatisticsToGooglePlayM99959P0.invoke(mainActivity2, this) == objF) {
                return objF;
            }
            OfflineTranslationMigration offlineTranslationMigration = OfflineTranslationMigration.f107722a;
            OfflineTranslationDao offlineTranslationDaoM99950G0 = MainActivity.this.m99950G0();
            RecommendationsRepository recommendationsRepositoryM99954K0 = MainActivity.this.m99954K0();
            this.f105473l = 2;
            if (offlineTranslationMigration.m101375b(offlineTranslationDaoM99950G0, recommendationsRepositoryM99954K0, this) == objF) {
                return objF;
            }
            return Unit.f175455a;
        }
    }

    public MainActivity() {
        final Function0 function0 = null;
        this.storeViewModel = new ViewModelLazy(Reflection.m151767b(StoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.MainActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.MainActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.MainActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new YooMoneyContract(), StoreFragment.INSTANCE.m109455f(LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.m99932W0(this.f110996b);
            }
        }), LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.m99933X0(this.f111232b);
            }
        }), LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.m99934Y0(this.f111233b);
            }
        }), LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.m99935Z0(this.f111513b);
            }
        }), LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.m99936a1(this.f112223b);
            }
        }), LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MainActivity.m99937b1(this.f112740b);
            }
        })));
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.yooMoneyContract = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: V0 */
    private final void m99931V0(Intent intent) {
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new MainActivity$processIntent$1(this, intent, null), 3, null);
        String stringExtra = intent.getStringExtra("body");
        String stringExtra2 = intent.getStringExtra("push_link");
        if (stringExtra != null) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new MainActivity$processIntent$2(this, stringExtra, stringExtra2, null), 3, null);
        }
        if (stringExtra2 != null) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new MainActivity$processIntent$3(stringExtra2, this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static final MainActivity m99932W0(MainActivity mainActivity) {
        return mainActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final StoreViewModel m99933X0(MainActivity mainActivity) {
        return mainActivity.m99960Q0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final Router m99934Y0(MainActivity mainActivity) {
        return mainActivity.m99958O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final FirebaseRemoteConfig m99935Z0(MainActivity mainActivity) {
        return mainActivity.m99957N0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final String m99936a1(MainActivity mainActivity) {
        UserDto userDto = (UserDto) mainActivity.m99953J0().getUser().getValue();
        if (userDto != null) {
            return userDto.getEmail();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static final PurchasesChecker m99937b1(MainActivity mainActivity) {
        return mainActivity.m99965d();
    }

    /* JADX INFO: renamed from: A0 */
    public final CoroutineScope m99944A0() {
        CoroutineScope coroutineScope = this.applicationScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.m151734B("applicationScope");
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    public final DeepLinkHandler m99945B0() {
        DeepLinkHandler deepLinkHandler = this.deepLinkHandler;
        if (deepLinkHandler != null) {
            return deepLinkHandler;
        }
        Intrinsics.m151734B("deepLinkHandler");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final dagger.Lazy m99946C0() {
        dagger.Lazy lazy = this.defaultViewModelFactory;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("defaultViewModelFactory");
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public final Hacker m99947D0() {
        Hacker hacker = this.hacker;
        if (hacker != null) {
            return hacker;
        }
        Intrinsics.m151734B("hacker");
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final NetworkManager m99948E0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final NotificationsRepository m99949F0() {
        NotificationsRepository notificationsRepository = this.notificationsRepository;
        if (notificationsRepository != null) {
            return notificationsRepository;
        }
        Intrinsics.m151734B("notificationsRepository");
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public final OfflineTranslationDao m99950G0() {
        OfflineTranslationDao offlineTranslationDao = this.offlineTranslationDao;
        if (offlineTranslationDao != null) {
            return offlineTranslationDao;
        }
        Intrinsics.m151734B("offlineTranslationDao");
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public final OnyxApi m99951H0() {
        OnyxApi onyxApi = this.onyxApi;
        if (onyxApi != null) {
            return onyxApi;
        }
        Intrinsics.m151734B("onyxApi");
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final Preferences m99952I0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public final Profile m99953J0() {
        Profile profile = this.profile;
        if (profile != null) {
            return profile;
        }
        Intrinsics.m151734B(Scopes.PROFILE);
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final RecommendationsRepository m99954K0() {
        RecommendationsRepository recommendationsRepository = this.recommendationsRepository;
        if (recommendationsRepository != null) {
            return recommendationsRepository;
        }
        Intrinsics.m151734B("recommendationsRepository");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final Referrer m99955L0() {
        Referrer referrer = this.referrer;
        if (referrer != null) {
            return referrer;
        }
        Intrinsics.m151734B("referrer");
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public final RegisterDonate m99956M0() {
        RegisterDonate registerDonate = this.registerDonate;
        if (registerDonate != null) {
            return registerDonate;
        }
        Intrinsics.m151734B("registerDonate");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final FirebaseRemoteConfig m99957N0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final Router m99958O0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final SendTimeStatisticsToGooglePlay m99959P0() {
        SendTimeStatisticsToGooglePlay sendTimeStatisticsToGooglePlay = this.sendTimeStatisticsToGooglePlay;
        if (sendTimeStatisticsToGooglePlay != null) {
            return sendTimeStatisticsToGooglePlay;
        }
        Intrinsics.m151734B("sendTimeStatisticsToGooglePlay");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final StoreViewModel m99960Q0() {
        return (StoreViewModel) this.storeViewModel.getValue();
    }

    /* JADX INFO: renamed from: R0 */
    public final UpdatesManager m99961R0() {
        UpdatesManager updatesManager = this.updatesManager;
        if (updatesManager != null) {
            return updatesManager;
        }
        Intrinsics.m151734B("updatesManager");
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final UserDialog m99962S0() {
        UserDialog userDialog = this.userDialog;
        if (userDialog != null) {
            return userDialog;
        }
        Intrinsics.m151734B("userDialog");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final UserEmailProvider m99963T0() {
        UserEmailProvider userEmailProvider = this.userEmailProvider;
        if (userEmailProvider != null) {
            return userEmailProvider;
        }
        Intrinsics.m151734B("userEmailProvider");
        return null;
    }

    /* JADX INFO: renamed from: U0, reason: from getter */
    public final ActivityResultLauncher getYooMoneyContract() {
        return this.yooMoneyContract;
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m99965d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    @Override // com.kursx.smartbook.Hilt_MainActivity, androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return ((InjectingSavedStateViewModelFactory) m99946C0().get()).m108307c(this, getIntent().getExtras());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity
    /* JADX INFO: renamed from: m0 */
    public void mo99966m0() {
    }

    /* JADX WARN: Code duplicated, block: B:36:0x014f  */
    /* JADX WARN: Code duplicated, block: B:65:0x0205  */
    /* JADX WARN: Code duplicated, block: B:71:0x0218  */
    /* JADX WARN: Code duplicated, block: B:85:0x026a  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b1  */
    @Override // com.kursx.smartbook.Hilt_MainActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        boolean zAfter;
        boolean z2;
        boolean zAfter2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        String subscriptionEnd2;
        String email2;
        C28179up.process(this);
        iab.m168084b(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f105586a);
        m99952I0().m104931C(SBKey.LAST_LAUNCH.f112611c, ExtensionsKt.m108731c(new Date()));
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            Intrinsics.m151743i(intent, "getIntent(...)");
            m99931V0(intent);
            if (m99952I0().m104958u(SBKey.PREFERRED_LANGUAGES.f112642c) == null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    requestPermissions(new String[]{"kurs.englishteacher.READ_WRITE"}, 0);
                }
                Router.DefaultImpls.m108936e(m99958O0(), Router.DestinationFragment.Onboarding, null, 2, null);
            } else {
                Router.DefaultImpls.m108936e(m99958O0(), Router.DestinationFragment.MainHost, null, 2, null);
            }
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), EmptyCoroutineContext.f175698b, null, new MainActivity$onCreate$$inlined$launchAndCollect$default$1(m99960Q0().getEffects(), null, this), 2, null);
        BuildersKt__Builders_commonKt.m158294d(m99944A0(), null, null, new C143902(null), 3, null);
        m99955L0().m103073j();
        Bundle bundleM27422b = BundleKt.m27422b(TuplesKt.m150704a("api", String.valueOf(Build.VERSION.SDK_INT)));
        PurchasesChecker purchasesCheckerM99965d = m99965d();
        Profile profile = purchasesCheckerM99965d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        String str = "email";
        if (userDto == null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                if (userDto2 == null || (email2 = userDto2.getEmail()) == null) {
                    email2 = "email";
                }
                LoggerKt.m108355b(e3, email2);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl secretPrefs = purchasesCheckerM99965d.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isSubscribed$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM99965d)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl secretPrefs2 = purchasesCheckerM99965d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isSubscribed$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM99965d)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs3 = purchasesCheckerM99965d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isSubscribed$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM99965d)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl secretPrefs4 = purchasesCheckerM99965d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isSubscribed$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM99965d)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (z2) {
            m99967z0().m108164f(ASCIISecrets.f117213a.m108152u(), bundleM27422b);
        } else {
            PurchasesChecker purchasesCheckerM99965d2 = m99965d();
            Profile profile2 = purchasesCheckerM99965d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
            if (userDto3 == null || (subscriptionEnd = userDto3.getSubscriptionEnd()) == null) {
                zAfter2 = false;
            } else {
                try {
                    zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e4) {
                    UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                    if (userDto4 != null && (email = userDto4.getEmail()) != null) {
                        str = email;
                    }
                    LoggerKt.m108355b(e4, str);
                    zAfter2 = false;
                }
            }
            if (zAfter2) {
                z3 = true;
            } else {
                final Product product5 = Product.SUBSCRIPTION;
                final EncrDataImpl secretPrefs5 = purchasesCheckerM99965d2.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM99965d2)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product6 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl secretPrefs6 = purchasesCheckerM99965d2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product6.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM99965d2)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product7 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs7 = purchasesCheckerM99965d2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs7.getPreferences().m119168p(product7.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM99965d2)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product8 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl secretPrefs8 = purchasesCheckerM99965d2.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(secretPrefs8.getPreferences().m119168p(product8.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM99965d2)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (z3) {
                z4 = true;
            } else {
                final Product product9 = Product.PREMIUM;
                Product product10 = Product.OFFLINE;
                if (product9 == product10 && purchasesCheckerM99965d2.getRegionManager().m108431m()) {
                    z5 = true;
                } else {
                    final EncrDataImpl secretPrefs9 = purchasesCheckerM99965d2.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(secretPrefs9.getPreferences().m119168p(product9.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM99965d2)).booleanValue() || ((Boolean) purchasesCheckerM99965d2.getSecretPrefs().m108259n(product9).invoke(purchasesCheckerM99965d2)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Profile profile3 = purchasesCheckerM99965d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto5 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product9.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM99965d2)).booleanValue()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                }
                if (z5) {
                    z4 = true;
                } else {
                    final Product product11 = Product.REWORD_PREMIUM;
                    if (product11 == product10 && purchasesCheckerM99965d2.getRegionManager().m108431m()) {
                        z6 = true;
                    } else {
                        final EncrDataImpl secretPrefs10 = purchasesCheckerM99965d2.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(secretPrefs10.getPreferences().m119168p(product11.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM99965d2)).booleanValue() || ((Boolean) purchasesCheckerM99965d2.getSecretPrefs().m108259n(product11).invoke(purchasesCheckerM99965d2)).booleanValue()) {
                            z6 = true;
                        } else {
                            final Profile profile4 = purchasesCheckerM99965d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.MainActivity$onCreate$$inlined$isPremium$8
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    UserDto userDto5 = (UserDto) profile4.getUser().getValue();
                                    return Boolean.valueOf((userDto5 == null || (purchases = userDto5.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product11.mo108386d()));
                                }
                            }.invoke(purchasesCheckerM99965d2)).booleanValue()) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                    }
                    if (z6) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (z4) {
                m99967z0().m108164f(ASCIISecrets.f117213a.m108149r(), bundleM27422b);
            }
        }
        if (m99951H0().mo104685a()) {
            m99967z0().m108164f("ONYX", BundleKt.m27422b(TuplesKt.m150704a("name", Build.MODEL)));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        super.onNewIntent(intent);
        m99931V0(intent);
    }

    /* JADX INFO: renamed from: z0 */
    public final AnalyticsImpl m99967z0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }
}
