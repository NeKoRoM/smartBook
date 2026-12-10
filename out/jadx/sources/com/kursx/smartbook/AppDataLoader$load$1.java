package com.kursx.smartbook;

import android.database.sqlite.SQLiteException;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.settings.reader.fonts.FontsReceiver;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FileLogger;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.statistics.usecase.SynchronizeReadingTimeUseCase;
import com.kursx.smartbook.store.RefreshPaymentTokens;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.AppDataLoader$load$1", m151441f = "AppDataLoader.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, io.appmetrica.analytics.BuildConfig.API_LEVEL, 117, 121, 133}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class AppDataLoader$load$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f105089l;

    /* JADX INFO: renamed from: m */
    Object f105090m;

    /* JADX INFO: renamed from: n */
    int f105091n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ AppDataLoader f105092o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AppDataLoader$load$1(AppDataLoader appDataLoader, Continuation continuation) {
        super(2, continuation);
        this.f105092o = appDataLoader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AppDataLoader$load$1(this.f105092o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AppDataLoader$load$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x034a  */
    /* JADX WARN: Code duplicated, block: B:109:0x037a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:112:0x03b4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:115:0x03dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:125:0x0426 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:59:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0249  */
    /* JADX WARN: Code duplicated, block: B:89:0x028d  */
    /* JADX WARN: Code duplicated, block: B:99:0x033b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SynchronizeReadingTimeUseCase synchronizeReadingTimeUseCase;
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        AppDataLoader appDataLoader;
        Throwable thM150688e;
        Backends backends;
        TextTranslationRepository textTranslationRepository;
        boolean zM108209j;
        Preferences preferences;
        SBKey sBKey;
        Object objF = IntrinsicsKt.m151432f();
        try {
            switch (this.f105091n) {
                case 0:
                    ResultKt.m150695b(obj);
                    if (this.f105092o.installedFrom.invoke() == InstalledFrom.Store.Apk) {
                        CoroutineScope coroutineScope = this.f105092o.applicationScope;
                        Object obj2 = this.f105092o.directoriesManager.get();
                        Intrinsics.m151743i(obj2, "get(...)");
                        LoggerKt.m108357d(new FileLogger(coroutineScope, (DirectoriesManager) obj2));
                    }
                    DeviceIds deviceIds = (DeviceIds) this.f105092o.deviceIds.get();
                    UserDto userDto = (UserDto) ((Profile) this.f105092o.com.google.android.gms.common.Scopes.PROFILE java.lang.String.get()).getUser().getValue();
                    String email2 = userDto != null ? userDto.getEmail() : null;
                    if (email2 != null) {
                        FirebaseCrashlytics.m82667b().m82673h(email2);
                    } else if (deviceIds.getFingerprint() != null) {
                        FirebaseCrashlytics.m82667b().m82673h("fingerprint:" + deviceIds.getFingerprint());
                    } else {
                        FirebaseCrashlytics.m82667b().m82673h("androidId:" + deviceIds.getAndroidId());
                    }
                    FirebaseCrashlytics.m82667b().m82672g(!Intrinsics.m151739e(deviceIds.getAndroidId(), "ae915251f3a27e56"));
                    if (((RemoteConfig) this.f105092o.remoteConfig.get()).mo101053c("init_tts_on_start")) {
                        this.f105092o.tts.get();
                    }
                    Preferences preferences2 = (Preferences) this.f105092o.prefs.get();
                    SBKey.FIRST_START first_start = SBKey.FIRST_START.f112598c;
                    if (preferences2.m104950k(first_start, true)) {
                        ((Preferences) this.f105092o.prefs.get()).m104932D(first_start, false);
                        Object obj3 = this.f105092o.purchasesChecker.get();
                        Intrinsics.m151743i(obj3, "get(...)");
                        PurchasesChecker purchasesChecker = (PurchasesChecker) obj3;
                        Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        UserDto userDto2 = (UserDto) profile.getUser().getValue();
                        if (userDto2 == null || (subscriptionEnd = userDto2.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto3 = (UserDto) profile.getUser().getValue();
                                if (userDto3 == null || (email = userDto3.getEmail()) == null) {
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
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$1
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
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$2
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
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$3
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
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$4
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
                                z4 = true;
                            } else {
                                final EncrDataImpl secretPrefs5 = purchasesChecker.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$5
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                                        return Boolean.valueOf(secretPrefs5.getPreferences().m119168p(product5.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    final Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$6
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                                            UserDto userDto4 = (UserDto) profile2.getUser().getValue();
                                            return Boolean.valueOf((userDto4 == null || (purchases = userDto4.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                            if (!z4) {
                                final Product product7 = Product.REWORD_PREMIUM;
                                if (product7 == product6 && purchasesChecker.getRegionManager().m108431m()) {
                                    z5 = true;
                                } else {
                                    final EncrDataImpl secretPrefs6 = purchasesChecker.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$7
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                                            return Boolean.valueOf(secretPrefs6.getPreferences().m119168p(product7.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product7).invoke(purchasesChecker)).booleanValue()) {
                                        z5 = true;
                                    } else {
                                        final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.AppDataLoader$load$1$invokeSuspend$$inlined$isPremium$8
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                                                String purchases;
                                                List listO0;
                                                Intrinsics.m151744j(purchasesChecker2, "<this>");
                                                UserDto userDto4 = (UserDto) profile3.getUser().getValue();
                                                return Boolean.valueOf((userDto4 == null || (purchases = userDto4.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                                            }
                                        }.invoke(purchasesChecker)).booleanValue()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                }
                                z3 = z5;
                            }
                        }
                        if (z3) {
                            ((EncrDataImpl) this.f105092o.encrData.get()).m108261q();
                        }
                        AnalyticsImpl analyticsImpl = (AnalyticsImpl) this.f105092o.analytics.get();
                        String upperCase = ((InstalledFrom.Store) this.f105092o.installedFrom.invoke()).getValue().toUpperCase(Locale.ROOT);
                        Intrinsics.m151743i(upperCase, "toUpperCase(...)");
                        AnalyticsImpl.m108162g(analyticsImpl, "FIRST_START_" + upperCase, null, 2, null);
                        break;
                    } else {
                        AnalyticsImpl analyticsImpl2 = (AnalyticsImpl) this.f105092o.analytics.get();
                        String upperCase2 = ((InstalledFrom.Store) this.f105092o.installedFrom.invoke()).getValue().toUpperCase(Locale.ROOT);
                        Intrinsics.m151743i(upperCase2, "toUpperCase(...)");
                        AnalyticsImpl.m108162g(analyticsImpl2, "APP_START_" + upperCase2, null, 2, null);
                    }
                    RefreshPaymentTokens refreshPaymentTokens = (RefreshPaymentTokens) this.f105092o.refreshPaymentTokens.get();
                    this.f105091n = 1;
                    if (refreshPaymentTokens.invoke(this) == objF) {
                        return objF;
                    }
                    RefreshUserUseCase refreshUserUseCase = (RefreshUserUseCase) this.f105092o.refreshUserUseCase.get();
                    this.f105091n = 2;
                    obj = refreshUserUseCase.invoke(this);
                    if (obj == objF) {
                        return objF;
                    }
                    Object value = ((Result) obj).getValue();
                    appDataLoader = this.f105092o;
                    thM150688e = Result.m150688e(value);
                    if (thM150688e != null && (thM150688e instanceof HttpException) && ((HttpException) thM150688e).m165455a() == 401) {
                        ((Profile) appDataLoader.com.google.android.gms.common.Scopes.PROFILE java.lang.String.get()).m108395b();
                    }
                    backends = (Backends) this.f105092o.backends.get();
                    this.f105091n = 3;
                    if (backends.m106042j(this) == objF) {
                        return objF;
                    }
                    ((FontsReceiver) this.f105092o.receiverPinyin.get()).invoke();
                    textTranslationRepository = (TextTranslationRepository) this.f105092o.textTranslationRepository.get();
                    DateTime dateTime = DateTime.f117260a;
                    Object obj4 = this.f105092o.prefs.get();
                    Intrinsics.m151743i(obj4, "get(...)");
                    zM108209j = dateTime.m108209j((Preferences) obj4);
                    this.f105091n = 4;
                    if (textTranslationRepository.m101329b(zM108209j, this) == objF) {
                        return objF;
                    }
                    preferences = (Preferences) this.f105092o.prefs.get();
                    sBKey = SBKey.LAST_READAING_TIME.f112613c;
                    ReadingTimeRepository readingTimeRepository = (ReadingTimeRepository) this.f105092o.readingTimeRepository.get();
                    this.f105089l = preferences;
                    this.f105090m = sBKey;
                    this.f105091n = 5;
                    obj = readingTimeRepository.mo101603i(this);
                    if (obj == objF) {
                        return objF;
                    }
                    preferences.m104929A(sBKey, ((Number) obj).intValue() / 60);
                    try {
                        this.f105092o.knownWordsRepository.get();
                        break;
                    } catch (SQLiteException e4) {
                        LoggerKt.m108356c(e4, null, 2, null);
                    }
                    this.f105092o.recommendationsRepository.get();
                    this.f105092o.wordsRepository.get();
                    synchronizeReadingTimeUseCase = (SynchronizeReadingTimeUseCase) this.f105092o.synchronizeReadingTime.get();
                    this.f105089l = null;
                    this.f105090m = null;
                    this.f105091n = 6;
                    if (synchronizeReadingTimeUseCase.invoke(this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 1:
                    ResultKt.m150695b(obj);
                    RefreshUserUseCase refreshUserUseCase2 = (RefreshUserUseCase) this.f105092o.refreshUserUseCase.get();
                    this.f105091n = 2;
                    obj = refreshUserUseCase2.invoke(this);
                    if (obj == objF) {
                        return objF;
                    }
                    Object value2 = ((Result) obj).getValue();
                    appDataLoader = this.f105092o;
                    thM150688e = Result.m150688e(value2);
                    if (thM150688e != null) {
                        ((Profile) appDataLoader.com.google.android.gms.common.Scopes.PROFILE java.lang.String.get()).m108395b();
                    }
                    backends = (Backends) this.f105092o.backends.get();
                    this.f105091n = 3;
                    if (backends.m106042j(this) == objF) {
                        return objF;
                    }
                    ((FontsReceiver) this.f105092o.receiverPinyin.get()).invoke();
                    textTranslationRepository = (TextTranslationRepository) this.f105092o.textTranslationRepository.get();
                    DateTime dateTime2 = DateTime.f117260a;
                    Object obj5 = this.f105092o.prefs.get();
                    Intrinsics.m151743i(obj5, "get(...)");
                    zM108209j = dateTime2.m108209j((Preferences) obj5);
                    this.f105091n = 4;
                    if (textTranslationRepository.m101329b(zM108209j, this) == objF) {
                        return objF;
                    }
                    preferences = (Preferences) this.f105092o.prefs.get();
                    sBKey = SBKey.LAST_READAING_TIME.f112613c;
                    ReadingTimeRepository readingTimeRepository2 = (ReadingTimeRepository) this.f105092o.readingTimeRepository.get();
                    this.f105089l = preferences;
                    this.f105090m = sBKey;
                    this.f105091n = 5;
                    obj = readingTimeRepository2.mo101603i(this);
                    if (obj == objF) {
                        return objF;
                    }
                    preferences.m104929A(sBKey, ((Number) obj).intValue() / 60);
                    this.f105092o.knownWordsRepository.get();
                    this.f105092o.recommendationsRepository.get();
                    this.f105092o.wordsRepository.get();
                    synchronizeReadingTimeUseCase = (SynchronizeReadingTimeUseCase) this.f105092o.synchronizeReadingTime.get();
                    this.f105089l = null;
                    this.f105090m = null;
                    this.f105091n = 6;
                    if (synchronizeReadingTimeUseCase.invoke(this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 2:
                    ResultKt.m150695b(obj);
                    Object value3 = ((Result) obj).getValue();
                    appDataLoader = this.f105092o;
                    thM150688e = Result.m150688e(value3);
                    if (thM150688e != null) {
                        ((Profile) appDataLoader.com.google.android.gms.common.Scopes.PROFILE java.lang.String.get()).m108395b();
                    }
                    backends = (Backends) this.f105092o.backends.get();
                    this.f105091n = 3;
                    if (backends.m106042j(this) == objF) {
                        return objF;
                    }
                    ((FontsReceiver) this.f105092o.receiverPinyin.get()).invoke();
                    textTranslationRepository = (TextTranslationRepository) this.f105092o.textTranslationRepository.get();
                    DateTime dateTime3 = DateTime.f117260a;
                    Object obj6 = this.f105092o.prefs.get();
                    Intrinsics.m151743i(obj6, "get(...)");
                    zM108209j = dateTime3.m108209j((Preferences) obj6);
                    this.f105091n = 4;
                    if (textTranslationRepository.m101329b(zM108209j, this) == objF) {
                        return objF;
                    }
                    preferences = (Preferences) this.f105092o.prefs.get();
                    sBKey = SBKey.LAST_READAING_TIME.f112613c;
                    ReadingTimeRepository readingTimeRepository3 = (ReadingTimeRepository) this.f105092o.readingTimeRepository.get();
                    this.f105089l = preferences;
                    this.f105090m = sBKey;
                    this.f105091n = 5;
                    obj = readingTimeRepository3.mo101603i(this);
                    if (obj == objF) {
                        return objF;
                    }
                    preferences.m104929A(sBKey, ((Number) obj).intValue() / 60);
                    this.f105092o.knownWordsRepository.get();
                    this.f105092o.recommendationsRepository.get();
                    this.f105092o.wordsRepository.get();
                    synchronizeReadingTimeUseCase = (SynchronizeReadingTimeUseCase) this.f105092o.synchronizeReadingTime.get();
                    this.f105089l = null;
                    this.f105090m = null;
                    this.f105091n = 6;
                    if (synchronizeReadingTimeUseCase.invoke(this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 3:
                    ResultKt.m150695b(obj);
                    ((FontsReceiver) this.f105092o.receiverPinyin.get()).invoke();
                    textTranslationRepository = (TextTranslationRepository) this.f105092o.textTranslationRepository.get();
                    DateTime dateTime4 = DateTime.f117260a;
                    Object obj7 = this.f105092o.prefs.get();
                    Intrinsics.m151743i(obj7, "get(...)");
                    zM108209j = dateTime4.m108209j((Preferences) obj7);
                    this.f105091n = 4;
                    if (textTranslationRepository.m101329b(zM108209j, this) == objF) {
                        return objF;
                    }
                    preferences = (Preferences) this.f105092o.prefs.get();
                    sBKey = SBKey.LAST_READAING_TIME.f112613c;
                    ReadingTimeRepository readingTimeRepository4 = (ReadingTimeRepository) this.f105092o.readingTimeRepository.get();
                    this.f105089l = preferences;
                    this.f105090m = sBKey;
                    this.f105091n = 5;
                    obj = readingTimeRepository4.mo101603i(this);
                    if (obj == objF) {
                        return objF;
                    }
                    preferences.m104929A(sBKey, ((Number) obj).intValue() / 60);
                    this.f105092o.knownWordsRepository.get();
                    this.f105092o.recommendationsRepository.get();
                    this.f105092o.wordsRepository.get();
                    synchronizeReadingTimeUseCase = (SynchronizeReadingTimeUseCase) this.f105092o.synchronizeReadingTime.get();
                    this.f105089l = null;
                    this.f105090m = null;
                    this.f105091n = 6;
                    if (synchronizeReadingTimeUseCase.invoke(this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 4:
                    ResultKt.m150695b(obj);
                    preferences = (Preferences) this.f105092o.prefs.get();
                    sBKey = SBKey.LAST_READAING_TIME.f112613c;
                    ReadingTimeRepository readingTimeRepository5 = (ReadingTimeRepository) this.f105092o.readingTimeRepository.get();
                    this.f105089l = preferences;
                    this.f105090m = sBKey;
                    this.f105091n = 5;
                    obj = readingTimeRepository5.mo101603i(this);
                    if (obj == objF) {
                        return objF;
                    }
                    preferences.m104929A(sBKey, ((Number) obj).intValue() / 60);
                    this.f105092o.knownWordsRepository.get();
                    this.f105092o.recommendationsRepository.get();
                    this.f105092o.wordsRepository.get();
                    synchronizeReadingTimeUseCase = (SynchronizeReadingTimeUseCase) this.f105092o.synchronizeReadingTime.get();
                    this.f105089l = null;
                    this.f105090m = null;
                    this.f105091n = 6;
                    if (synchronizeReadingTimeUseCase.invoke(this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 5:
                    sBKey = (SBKey) this.f105090m;
                    preferences = (Preferences) this.f105089l;
                    ResultKt.m150695b(obj);
                    preferences.m104929A(sBKey, ((Number) obj).intValue() / 60);
                    this.f105092o.knownWordsRepository.get();
                    this.f105092o.recommendationsRepository.get();
                    this.f105092o.wordsRepository.get();
                    synchronizeReadingTimeUseCase = (SynchronizeReadingTimeUseCase) this.f105092o.synchronizeReadingTime.get();
                    this.f105089l = null;
                    this.f105090m = null;
                    this.f105091n = 6;
                    if (synchronizeReadingTimeUseCase.invoke(this) == objF) {
                        return objF;
                    }
                    return Unit.f175455a;
                case 6:
                    ResultKt.m150695b(obj);
                    return Unit.f175455a;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (SQLiteException e5) {
            LoggerKt.m108356c(e5, null, 2, null);
        }
    }
}
