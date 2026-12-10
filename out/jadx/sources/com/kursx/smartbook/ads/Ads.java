package com.kursx.smartbook.ads;

import android.content.Context;
import com.google.android.gms.common.Scopes;
import com.json.adqualitysdk.sdk.ISAdQualityConfig;
import com.json.adqualitysdk.sdk.IronSourceAdQuality;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.integration.IntegrationHelper;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001.B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0012J\r\u0010\u0017\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0015J\r\u0010\u0018\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\"\u0010$\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\"\u0010#R\"\u0010(\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0012\"\u0004\b'\u0010#R\"\u0010,\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010#¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/ads/Ads;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/onyx/EInkApi;", "eInkApi", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/onyx/EInkApi;Lcom/kursx/smartbook/shared/Profile;)V", "", "f", "()Z", "", "c", "()V", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "Landroid/content/Context;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/kursx/smartbook/onyx/EInkApi;", "Lcom/kursx/smartbook/shared/Profile;", "g", "Z", "setIronSourceInitialised", "(Z)V", "ironSourceInitialised", "h", "getIronSourceBannerInitialised", "setIronSourceBannerInitialised", "ironSourceBannerInitialised", "i", "getYandexInitialised", "setYandexInitialised", "yandexInitialised", "j", "Companion", "ads_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Ads {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final EInkApi eInkApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean ironSourceInitialised;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean ironSourceBannerInitialised;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean yandexInitialised;

    public Ads(Context context, Preferences prefs, PurchasesChecker purchasesChecker, FirebaseRemoteConfig remoteConfig, EInkApi eInkApi, Profile profile) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(eInkApi, "eInkApi");
        Intrinsics.m151744j(profile, "profile");
        this.context = context;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.remoteConfig = remoteConfig;
        this.eInkApi = eInkApi;
        this.profile = profile;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIronSourceInitialised() {
        return this.ironSourceInitialised;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m100069b() {
        String advertiserId;
        Integer id;
        if (m100072e()) {
            this.ironSourceInitialised = false;
            return;
        }
        if (this.ironSourceInitialised) {
            return;
        }
        UserDto userDto = (UserDto) this.profile.getUser().getValue();
        if (userDto == null || (id = userDto.getId()) == null || (advertiserId = id.toString()) == null) {
            advertiserId = IronSource.getAdvertiserId(this.context);
        }
        IronSourceAdQuality.getInstance().initialize(this.context, "18613de05", new ISAdQualityConfig.Builder().setUserId(advertiserId).build());
        IntegrationHelper.validateIntegration(this.context);
        this.ironSourceInitialised = true;
    }

    /* JADX INFO: renamed from: c */
    public final void m100070c() {
        if (this.ironSourceBannerInitialised) {
            return;
        }
        IronSource.init(this.context, "18613de05", IronSource.AD_UNIT.BANNER);
    }

    /* JADX INFO: renamed from: d */
    public final void m100071d() {
        if (this.yandexInitialised || m100072e()) {
            return;
        }
        this.yandexInitialised = true;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x0133  */
    /* JADX WARN: Code duplicated, block: B:63:0x0185  */
    /* JADX WARN: Code duplicated, block: B:75:0x01cc  */
    /* JADX INFO: renamed from: e */
    public final boolean m100072e() {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        if (this.prefs.m104947h(SBKey.ADS_DISABLED_TO.f112567c, ExtensionsKt.m108732d(new Date())).compareTo(ExtensionsKt.m108732d(new Date())) > 0 || this.eInkApi.mo104684a()) {
            return true;
        }
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        final Product product = Product.ADS;
        if (product == Product.OFFLINE && purchasesChecker.mo108407f().m108431m()) {
            return true;
        }
        final EncrDataImpl encrDataImplMo108403b = purchasesChecker.mo108403b();
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$hasAccess$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product).invoke(purchasesChecker)).booleanValue()) {
            return true;
        }
        final Profile profile = purchasesChecker.getProfile();
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$hasAccess$2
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
            return true;
        }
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
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$1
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
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$2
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$3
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$4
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
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$5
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$6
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
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$7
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
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.ads.Ads$isAdsDisabled$$inlined$isPremium$8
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
        return z3 || DateTime.f117260a.m108208h(this.prefs, this.remoteConfig);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m100073f() {
        return !m100072e();
    }
}
