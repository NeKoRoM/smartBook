package com.kursx.smartbook.p214di;

import android.content.SharedPreferences;
import androidx.compose.runtime.internal.StabilityInferred;
import com.google.android.gms.common.Scopes;
import com.json.C13832nb;
import com.kursx.smartbook.SmartBook;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonPurchaseChecker;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.ProfileConnector;
import com.kursx.smartbook.common.QuestionLinks;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.database.p210di.DatabaseModuleKt;
import com.kursx.smartbook.entities.ActivateTrialUseCase;
import com.kursx.smartbook.home.onboarding.OnboardingViewModel;
import com.kursx.smartbook.navigation.BottomSheetManagerImpl;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PreferencesImplKt;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.routing.BottomSheetManager;
import com.kursx.smartbook.strings.LanguageString;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.Lazy;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.koin.android.ext.koin.KoinExtKt;
import org.koin.core.KoinApplication;
import org.koin.core.context.DefaultContextExtKt;
import org.koin.core.definition.BeanDefinition;
import org.koin.core.definition.Kind;
import org.koin.core.definition.KoinDefinition;
import org.koin.core.instance.FactoryInstanceFactory;
import org.koin.core.instance.InstanceFactory;
import org.koin.core.instance.SingleInstanceFactory;
import org.koin.core.module.Module;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.StringQualifier;
import org.koin.core.registry.ScopeRegistry;
import org.koin.core.scope.Scope;
import org.koin.dsl.ModuleDSLKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001Bß\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0006\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0006\u0012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0006\u0012\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0006\u0012\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u0006\u0012\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u0006¢\u0006\u0004\b#\u0010$J\u0015\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010/R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010/R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010/R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010/R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010/R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010/R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010/R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010/R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010/R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010/R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010/R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010/¨\u0006="}, m150671d2 = {"Lcom/kursx/smartbook/di/KoinInitializer;", "", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Ldagger/Lazy;", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "questionLinks", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/auth/usecase/ActivateTrialUseCaseImpl;", "activateTrialUseCase", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "newsPrefs", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "Lcom/kursx/smartbook/onyx/EInkApi;", "eInkApi", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "deviceIds", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/api/Api;", "api", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/shared/EncrDataImpl;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;Ldagger/Lazy;)V", "Lcom/kursx/smartbook/SmartBook;", "smartBook", "", "D", "(Lcom/kursx/smartbook/SmartBook;)V", "a", "Lkotlinx/coroutines/CoroutineScope;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "c", "Ldagger/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "f", "g", "h", "i", "j", CampaignEx.JSON_KEY_AD_K, "l", "m", C13832nb.f102296q, "o", TtmlNode.TAG_P, "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KoinInitializer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineScope applicationScope;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy installedFrom;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy questionLinks;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy profile;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy activateTrialUseCase;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy prefs;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy newsPrefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Lazy regionManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy eInkApi;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy languageStorage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy deviceIds;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy analytics;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Lazy purchasesChecker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy remoteConfig;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy api;

    public KoinInitializer(CoroutineScope applicationScope, EncrDataImpl encrData, Lazy installedFrom, Lazy questionLinks, Lazy profile, Lazy activateTrialUseCase, Lazy prefs, Lazy newsPrefs, Lazy regionManager, Lazy eInkApi, Lazy languageStorage, Lazy deviceIds, Lazy analytics, Lazy purchasesChecker, Lazy remoteConfig, Lazy api) {
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(questionLinks, "questionLinks");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(activateTrialUseCase, "activateTrialUseCase");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(newsPrefs, "newsPrefs");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(eInkApi, "eInkApi");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(deviceIds, "deviceIds");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(api, "api");
        this.applicationScope = applicationScope;
        this.encrData = encrData;
        this.installedFrom = installedFrom;
        this.questionLinks = questionLinks;
        this.profile = profile;
        this.activateTrialUseCase = activateTrialUseCase;
        this.prefs = prefs;
        this.newsPrefs = newsPrefs;
        this.regionManager = regionManager;
        this.eInkApi = eInkApi;
        this.languageStorage = languageStorage;
        this.deviceIds = deviceIds;
        this.analytics = analytics;
        this.purchasesChecker = purchasesChecker;
        this.remoteConfig = remoteConfig;
        this.api = api;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final Unit m101795E(final SmartBook smartBook, final KoinInitializer koinInitializer, KoinApplication startKoin) {
        Intrinsics.m151744j(startKoin, "$this$startKoin");
        KoinExtKt.m164804a(startKoin, smartBook);
        startKoin.m164994f(ModuleDSLKt.m165203b(false, new Function1() { // from class: com.kursx.smartbook.di.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KoinInitializer.m101796F(smartBook, koinInitializer, (Module) obj);
            }
        }, 1, null));
        startKoin.m164994f(DatabaseModuleKt.m101262N());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Unit m101796F(final SmartBook smartBook, final KoinInitializer koinInitializer, Module module) {
        Intrinsics.m151744j(module, "$this$module");
        Function2 function2 = new Function2() { // from class: com.kursx.smartbook.di.j
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101804N(smartBook, koinInitializer, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        ScopeRegistry.Companion companion = ScopeRegistry.INSTANCE;
        StringQualifier stringQualifierM165179a = companion.m165179a();
        Kind kind = Kind.Singleton;
        SingleInstanceFactory singleInstanceFactory = new SingleInstanceFactory(new BeanDefinition(stringQualifierM165179a, Reflection.m151767b(Preferences.class), null, function2, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory);
        }
        new KoinDefinition(module, singleInstanceFactory);
        Function2 function3 = new Function2() { // from class: com.kursx.smartbook.di.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101805O(this.f108449b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        StringQualifier stringQualifierM165179a2 = companion.m165179a();
        Kind kind2 = Kind.Factory;
        InstanceFactory factoryInstanceFactory = new FactoryInstanceFactory(new BeanDefinition(stringQualifierM165179a2, Reflection.m151767b(CoroutineScope.class), null, function3, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory);
        new KoinDefinition(module, factoryInstanceFactory);
        Function2 function4 = new Function2() { // from class: com.kursx.smartbook.di.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101806P(this.f108450b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory2 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(EInkApi.class), null, function4, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory2);
        new KoinDefinition(module, factoryInstanceFactory2);
        Function2 function5 = new Function2() { // from class: com.kursx.smartbook.di.b
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101807Q(this.f108350b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory3 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(LanguageString.class), null, function5, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory3);
        new KoinDefinition(module, factoryInstanceFactory3);
        Function2 function6 = new Function2() { // from class: com.kursx.smartbook.di.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101808R(this.f108351b, smartBook, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory2 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(CommonRouter.class), null, function6, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory2);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory2);
        }
        new KoinDefinition(module, singleInstanceFactory2);
        Function2 function7 = new Function2() { // from class: com.kursx.smartbook.di.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101809S(this.f108353b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory3 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(CommonPurchaseChecker.class), null, function7, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory3);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory3);
        }
        new KoinDefinition(module, singleInstanceFactory3);
        Function2 function8 = new Function2() { // from class: com.kursx.smartbook.di.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101810T((Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory4 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(BottomSheetManager.class), null, function8, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory4);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory4);
        }
        new KoinDefinition(module, singleInstanceFactory4);
        Function2 function9 = new Function2() { // from class: com.kursx.smartbook.di.f
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101811U(this.f108354b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory4 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(RemoteConfig.class), null, function9, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory4);
        new KoinDefinition(module, factoryInstanceFactory4);
        Function2 function10 = new Function2() { // from class: com.kursx.smartbook.di.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101797G(this.f108355b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        SingleInstanceFactory singleInstanceFactory5 = new SingleInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(ColorPreferences.class), null, function10, kind, CollectionsKt.m151042n()));
        module.m165052f(singleInstanceFactory5);
        if (module.get_createdAtStart()) {
            module.m165053g(singleInstanceFactory5);
        }
        new KoinDefinition(module, singleInstanceFactory5);
        Function2 function11 = new Function2() { // from class: com.kursx.smartbook.di.h
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101798H(this.f108356b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory5 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(RegionManager.class), null, function11, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory5);
        new KoinDefinition(module, factoryInstanceFactory5);
        Function2 function12 = new Function2() { // from class: com.kursx.smartbook.di.k
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101799I(this.f108361b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory6 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(Analytics.class), null, function12, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory6);
        new KoinDefinition(module, factoryInstanceFactory6);
        Function2 function13 = new Function2() { // from class: com.kursx.smartbook.di.l
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101800J(this.f108362b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory7 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(ProfileConnector.class), null, function13, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory7);
        new KoinDefinition(module, factoryInstanceFactory7);
        Function2 function14 = new Function2() { // from class: com.kursx.smartbook.di.m
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101801K(this.f108363b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory8 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(ActivateTrialUseCase.class), null, function14, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory8);
        new KoinDefinition(module, factoryInstanceFactory8);
        Function2 function15 = new Function2() { // from class: com.kursx.smartbook.di.n
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101802L(this.f108447b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory9 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(InstalledFrom.class), null, function15, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory9);
        new KoinDefinition(module, factoryInstanceFactory9);
        Function2 function16 = new Function2() { // from class: com.kursx.smartbook.di.o
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return KoinInitializer.m101803M(this.f108448b, (Scope) obj, (ParametersHolder) obj2);
            }
        };
        InstanceFactory factoryInstanceFactory10 = new FactoryInstanceFactory(new BeanDefinition(companion.m165179a(), Reflection.m151767b(QuestionLinks.class), null, function16, kind2, CollectionsKt.m151042n()));
        module.m165052f(factoryInstanceFactory10);
        new KoinDefinition(module, factoryInstanceFactory10);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final ColorPreferences m101797G(KoinInitializer koinInitializer, Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.prefs.get();
        Intrinsics.m151743i(obj, "get(...)");
        return new ColorPreferences((Preferences) obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final RegionManager m101798H(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.regionManager.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (RegionManager) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Analytics m101799I(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.analytics.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (Analytics) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final ProfileConnector m101800J(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.profile.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (ProfileConnector) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final ActivateTrialUseCase m101801K(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.activateTrialUseCase.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (ActivateTrialUseCase) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final InstalledFrom m101802L(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.installedFrom.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (InstalledFrom) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final QuestionLinks m101803M(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.questionLinks.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (QuestionLinks) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final Preferences m101804N(SmartBook smartBook, KoinInitializer koinInitializer, Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        String string = smartBook.getString(R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        Preferences preferencesM104966a = PreferencesImplKt.m104966a(single, string);
        File file = new File(smartBook.getApplicationInfo().dataDir, "shared_prefs/PERSONAL_DATA.xml");
        File file2 = new File(smartBook.getApplicationInfo().dataDir, "shared_prefs/PERSONAL_DATA_COPY.xml");
        SBKey.INSTALL_DATE install_date = SBKey.INSTALL_DATE.f112606c;
        if (preferencesM104966a.mo104940a(install_date)) {
            BuildersKt__Builders_commonKt.m158294d(koinInitializer.applicationScope, Dispatchers.m158454b(), null, new KoinInitializer$init$1$1$1$1$1(file, file2, null), 2, null);
        } else if (file2.exists()) {
            SharedPreferences sharedPreferences = smartBook.getSharedPreferences("PERSONAL_DATA_COPY", 0);
            String strMo101037a = koinInitializer.encrData.mo101037a();
            String string2 = sharedPreferences.getString(install_date.m104991a(), "");
            LoggerKt.m108355b(new OnboardingViewModel.PreferencesClearedException(), strMo101037a + " -> " + string2 + " [" + CollectionsKt.m151091E0(preferencesM104966a.mo104960w(), StringUtils.COMMA, null, null, 0, null, null, 62, null) + "] (" + sharedPreferences.getAll().keySet().size() + ")");
            Iterator<T> it2 = sharedPreferences.getAll().entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Object value = entry.getValue();
                if (value instanceof String) {
                    Object key = entry.getKey();
                    Intrinsics.m151743i(key, "<get-key>(...)");
                    preferencesM104966a.mo104935G((String) key, (String) value);
                } else if (value instanceof Integer) {
                    Object key2 = entry.getKey();
                    Intrinsics.m151743i(key2, "<get-key>(...)");
                    preferencesM104966a.mo104933E((String) key2, ((Number) value).intValue());
                } else if (value instanceof Boolean) {
                    Object key3 = entry.getKey();
                    Intrinsics.m151743i(key3, "<get-key>(...)");
                    preferencesM104966a.mo104936H((String) key3, ((Boolean) value).booleanValue());
                } else if (value instanceof Long) {
                    Object key4 = entry.getKey();
                    Intrinsics.m151743i(key4, "<get-key>(...)");
                    preferencesM104966a.mo104934F((String) key4, ((Number) value).longValue());
                }
            }
        }
        return preferencesM104966a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final CoroutineScope m101805O(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        return koinInitializer.applicationScope;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final EInkApi m101806P(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.eInkApi.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (EInkApi) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final LanguageString m101807Q(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.languageStorage.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (LanguageString) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final CommonRouter m101808R(KoinInitializer koinInitializer, SmartBook smartBook, Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new KoinInitializer$init$1$1$5$1(koinInitializer, smartBook);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static final CommonPurchaseChecker m101809S(final KoinInitializer koinInitializer, Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new CommonPurchaseChecker() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1
            /* JADX WARN: Code duplicated, block: B:28:0x00b3  */
            /* JADX WARN: Code duplicated, block: B:34:0x00c6  */
            /* JADX WARN: Code duplicated, block: B:48:0x0118  */
            @Override // com.kursx.smartbook.common.CommonPurchaseChecker
            /* JADX INFO: renamed from: a */
            public boolean mo101017a() {
                boolean zAfter;
                boolean z2;
                boolean z3;
                boolean z4;
                String subscriptionEnd;
                String email;
                Object obj = this.f108315a.purchasesChecker.get();
                Intrinsics.m151743i(obj, "get(...)");
                PurchasesChecker purchasesChecker = (PurchasesChecker) obj;
                Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto = (UserDto) profile.getUser().getValue();
                if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                    zAfter = false;
                } else {
                    try {
                        zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                    } catch (NumberFormatException e3) {
                        UserDto userDto2 = (UserDto) profile.getUser().getValue();
                        if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                            email = "email";
                        }
                        LoggerKt.m108355b(e3, email);
                        zAfter = false;
                    }
                }
                if (zAfter) {
                    z2 = true;
                } else {
                    final Product product = Product.SUBSCRIPTION;
                    final EncrDataImpl secretPrefs = purchasesChecker.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            return Boolean.valueOf(secretPrefs.getPreferences().m119168p(product.mo108387e(), false));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                        final EncrDataImpl secretPrefs2 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product3 = Product.YEAR_SUBSCRIPTION;
                            final EncrDataImpl secretPrefs3 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$3
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                final EncrDataImpl secretPrefs4 = purchasesChecker.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$4
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(secretPrefs4.getPreferences().m119168p(product4.mo108387e(), false));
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
                if (!z2) {
                    final Product product5 = Product.PREMIUM;
                    Product product6 = Product.OFFLINE;
                    if (product5 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                        z3 = true;
                    } else {
                        final EncrDataImpl secretPrefs5 = purchasesChecker.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$5
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$6
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                                    return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                                }
                            }.invoke(purchasesChecker)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (!z3) {
                        final Product product7 = Product.REWORD_PREMIUM;
                        if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                            z4 = true;
                        } else {
                            final EncrDataImpl secretPrefs6 = purchasesChecker.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$7
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                                    return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                                z4 = true;
                            } else {
                                final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$6$1$isPremium$$inlined$isPremium$8
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                                    }
                                }.invoke(purchasesChecker)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                        }
                        if (!z4) {
                            return false;
                        }
                    }
                }
                return true;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final BottomSheetManager m101810T(Scope single, ParametersHolder it) {
        Intrinsics.m151744j(single, "$this$single");
        Intrinsics.m151744j(it, "it");
        return new BottomSheetManagerImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public static final RemoteConfig m101811U(KoinInitializer koinInitializer, Scope factory, ParametersHolder it) {
        Intrinsics.m151744j(factory, "$this$factory");
        Intrinsics.m151744j(it, "it");
        Object obj = koinInitializer.remoteConfig.get();
        Intrinsics.m151743i(obj, "get(...)");
        return (RemoteConfig) obj;
    }

    /* JADX INFO: renamed from: D */
    public final void m101838D(final SmartBook smartBook) {
        Intrinsics.m151744j(smartBook, "smartBook");
        DefaultContextExtKt.m165005a(new Function1() { // from class: com.kursx.smartbook.di.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KoinInitializer.m101795E(smartBook, this, (KoinApplication) obj);
            }
        });
    }
}
