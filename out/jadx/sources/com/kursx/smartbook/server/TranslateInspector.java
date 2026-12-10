package com.kursx.smartbook.server;

import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import dagger.hilt.android.scopes.ActivityScoped;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes5.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\"R\u0014\u0010%\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m150671d2 = {"Lcom/kursx/smartbook/server/TranslateInspector;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/routing/Router;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()I", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "text", "Lcom/kursx/smartbook/entities/Direction;", "direction", "c", "(Ljava/lang/String;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "a", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Lcom/kursx/smartbook/shared/routing/Router;", "f", "I", "readTimeMinutes", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslateInspector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int readTimeMinutes;

    public TranslateInspector(Preferences prefs, PurchasesChecker purchasesChecker, FirebaseRemoteConfig remoteConfig, AnalyticsImpl analytics, Router router) {
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(router, "router");
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.remoteConfig = remoteConfig;
        this.analytics = analytics;
        this.router = router;
        this.readTimeMinutes = prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0);
    }

    /* JADX INFO: renamed from: d */
    private final int m106123d() {
        int iMo101052b = this.remoteConfig.mo101052b("translation_limit");
        if (DateTime.f117260a.m108208h(this.prefs, this.remoteConfig)) {
            return iMo101052b * 2;
        }
        int i3 = this.readTimeMinutes;
        if (i3 > 5000) {
            return iMo101052b / 10;
        }
        if (i3 > 3000) {
            return iMo101052b / 5;
        }
        if (i3 > 1200) {
            return iMo101052b / 4;
        }
        if (i3 > 600) {
            return iMo101052b / 3;
        }
        return i3 > 300 ? iMo101052b / 2 : iMo101052b;
    }

    /* JADX INFO: renamed from: e */
    private final Object m106124e(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158455c(), new TranslateInspector$showTranslationLimitDialog$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0107  */
    /* JADX WARN: Code duplicated, block: B:48:0x011a  */
    /* JADX WARN: Code duplicated, block: B:62:0x016c  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b3  */
    /* JADX INFO: renamed from: b */
    public final boolean m106125b() {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        int iM104944e = this.prefs.m104944e(SBKey.TRANSLATE_INSPECTOR_COUNT.f112728c, 0);
        if (iM104944e > m106123d()) {
            return false;
        }
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        final Product product = Product.TRANSLATION;
        if (product != Product.OFFLINE || !purchasesChecker.mo108407f().m108431m()) {
            final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
            if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$hasAccess$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue() && !((Boolean) purchasesChecker.mo108403b().m108259n(product).invoke(purchasesChecker)).booleanValue()) {
                final Profile profile = purchasesChecker.getProfile();
                if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$hasAccess$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        String purchases;
                        List listO0;
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        UserDto userDto = (UserDto) profile.getUser().getValue();
                        return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                    }
                }.invoke(purchasesChecker)).booleanValue()) {
                    PurchasesChecker purchasesChecker2 = this.purchasesChecker;
                    Profile profile2 = purchasesChecker2.getProfile();
                    UserDto userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e3) {
                            UserDto userDto2 = (UserDto) profile2.getUser().getValue();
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
                        final Product product2 = Product.SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker2.mo108403b();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$1
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                            }
                        }.invoke(purchasesChecker2)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product3 = Product.HALF_YEAR_SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker2.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$2
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product4 = Product.YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker2.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$3
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    final Product product5 = Product.YEAR_SUBSCRIPTION_1;
                                    final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker2.mo108403b();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$4
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker2)).booleanValue()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                }
                            }
                        }
                    }
                    if (z2) {
                        z3 = true;
                    } else {
                        final Product product6 = Product.PREMIUM;
                        Product product7 = Product.OFFLINE;
                        if (product6 == product7 && purchasesChecker2.mo108407f().m108431m()) {
                            z4 = true;
                        } else {
                            final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker2.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$5
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.mo108403b().m108259n(product6).invoke(purchasesChecker2)).booleanValue()) {
                                z4 = true;
                            } else {
                                final Profile profile3 = purchasesChecker2.getProfile();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$6
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        String purchases;
                                        List listO0;
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                        return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product6.mo108386d()));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                            }
                        }
                        if (z4) {
                            z3 = true;
                        } else {
                            final Product product8 = Product.REWORD_PREMIUM;
                            if (product8 == product7 && purchasesChecker2.mo108407f().m108431m()) {
                                z5 = true;
                            } else {
                                final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$7
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.mo108403b().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                                    z5 = true;
                                } else {
                                    final Profile profile4 = purchasesChecker2.getProfile();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$checkLimit$$inlined$isPremium$8
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                                            UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                                        }
                                    }.invoke(purchasesChecker2)).booleanValue()) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                }
                            }
                            if (z5) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                    if (!z3 && iM104944e > m106123d()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x012c  */
    /* JADX WARN: Code duplicated, block: B:57:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code duplicated, block: B:83:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206  */
    /* JADX INFO: renamed from: c */
    public final Object m106126c(String str, Direction direction, Continuation continuation) throws TextTranslationInspectionException {
        TranslateInspector$inspect$1 translateInspector$inspect$1;
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean zM106125b;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        if (continuation instanceof TranslateInspector$inspect$1) {
            translateInspector$inspect$1 = (TranslateInspector$inspect$1) continuation;
            int i3 = translateInspector$inspect$1.f114627n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translateInspector$inspect$1.f114627n = i3 - Integer.MIN_VALUE;
            } else {
                translateInspector$inspect$1 = new TranslateInspector$inspect$1(this, continuation);
            }
        } else {
            translateInspector$inspect$1 = new TranslateInspector$inspect$1(this, continuation);
        }
        Object obj = translateInspector$inspect$1.f114625l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translateInspector$inspect$1.f114627n;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            PurchasesChecker purchasesChecker = this.purchasesChecker;
            final Product product = Product.TRANSLATION;
            if (product == Product.OFFLINE && purchasesChecker.mo108407f().m108431m()) {
                zM106125b = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product).invoke(purchasesChecker)).booleanValue()) {
                    zM106125b = true;
                } else {
                    final Profile profile = purchasesChecker.getProfile();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto = (UserDto) profile.getUser().getValue();
                            return Boolean.valueOf((userDto == null || (purchases = userDto.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        zM106125b = true;
                    } else {
                        PurchasesChecker purchasesChecker2 = this.purchasesChecker;
                        Profile profile2 = purchasesChecker2.getProfile();
                        UserDto userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto2 = (UserDto) profile2.getUser().getValue();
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
                            final Product product2 = Product.SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker2.mo108403b();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$1
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                    Intrinsics.m151744j(purchasesChecker3, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                }
                            }.invoke(purchasesChecker2)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product3 = Product.HALF_YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker2.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$2
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    final Product product4 = Product.YEAR_SUBSCRIPTION;
                                    final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker2.mo108403b();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$3
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker2)).booleanValue()) {
                                        z2 = true;
                                    } else {
                                        final Product product5 = Product.YEAR_SUBSCRIPTION_1;
                                        final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker2.mo108403b();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$4
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                                return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                                            }
                                        }.invoke(purchasesChecker2)).booleanValue()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                        }
                        if (z2) {
                            z3 = true;
                        } else {
                            final Product product6 = Product.PREMIUM;
                            Product product7 = Product.OFFLINE;
                            if (product6 == product7 && purchasesChecker2.mo108407f().m108431m()) {
                                z4 = true;
                            } else {
                                final EncrDataImpl encrDataImplMo108403b6 = purchasesChecker2.mo108403b();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$5
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                        Intrinsics.m151744j(purchasesChecker3, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product6.mo108387e(), false));
                                    }
                                }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.mo108403b().m108259n(product6).invoke(purchasesChecker2)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    final Profile profile3 = purchasesChecker2.getProfile();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$6
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                                            UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product6.mo108386d()));
                                        }
                                    }.invoke(purchasesChecker2)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                            if (z4) {
                                z3 = true;
                            } else {
                                final Product product8 = Product.REWORD_PREMIUM;
                                if (product8 == product7 && purchasesChecker2.mo108407f().m108431m()) {
                                    z5 = true;
                                } else {
                                    final EncrDataImpl encrDataImplMo108403b7 = purchasesChecker2.mo108403b();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$7
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                            Intrinsics.m151744j(purchasesChecker3, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                                        }
                                    }.invoke(purchasesChecker2)).booleanValue() || ((Boolean) purchasesChecker2.mo108403b().m108259n(product8).invoke(purchasesChecker2)).booleanValue()) {
                                        z5 = true;
                                    } else {
                                        final Profile profile4 = purchasesChecker2.getProfile();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.TranslateInspector$inspect$$inlined$isPremium$8
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker3) {
                                                String purchases;
                                                List listO0;
                                                Intrinsics.m151744j(purchasesChecker3, "<this>");
                                                UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                                            }
                                        }.invoke(purchasesChecker2)).booleanValue()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                }
                                if (z5) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        }
                        if (z3) {
                            zM106125b = true;
                        } else {
                            String strM108731c = com.kursx.smartbook.shared.extensions.ExtensionsKt.m108731c(new Date());
                            Preferences preferences = this.prefs;
                            SBKey.TRANSLATE_INSPECTOR_DATE translate_inspector_date = SBKey.TRANSLATE_INSPECTOR_DATE.f112729c;
                            if (Intrinsics.m151739e(preferences.m104946g(new KeyValue(translate_inspector_date, "")), strM108731c)) {
                                zM106125b = m106125b();
                            } else {
                                this.prefs.m104931C(translate_inspector_date, strM108731c);
                                this.prefs.m104929A(SBKey.TRANSLATE_INSPECTOR_COUNT.f112728c, 0);
                                zM106125b = true;
                            }
                        }
                    }
                }
            }
            if (zM106125b) {
                Preferences preferences2 = this.prefs;
                SBKey.TRANSLATE_INSPECTOR_COUNT translate_inspector_count = SBKey.TRANSLATE_INSPECTOR_COUNT.f112728c;
                this.prefs.m104929A(translate_inspector_count, preferences2.m104943d(new KeyValue(translate_inspector_count, Boxing.m151437e(0))) + str.length());
                return Unit.f175455a;
            }
            this.analytics.mo101014a("TRANSLATION_LIMIT", TuplesKt.m150704a("direction", direction.getValue()));
            translateInspector$inspect$1.f114627n = 1;
            if (m106124e(translateInspector$inspect$1) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        throw TextTranslationInspectionException.f114578b;
    }
}
