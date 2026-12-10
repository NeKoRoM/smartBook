package com.kursx.smartbook.server;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.ads.RequestConfiguration;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.security.C15351G;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u0000 22\u00020\u0001:\u00013B]\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0001\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, m150671d2 = {"Lcom/kursx/smartbook/server/Interceptors;", "Lokhttp3/Interceptor;", "Landroid/content/Context;", "context", "Ljavax/inject/Provider;", "", "ue", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/server/FirebaseToken;", "firebaseToken", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "deviceIds", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "regionManager", "<init>", "(Landroid/content/Context;Ljavax/inject/Provider;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/server/FirebaseToken;Lcom/kursx/smartbook/shared/interfaces/DeviceIds;Lcom/kursx/smartbook/common/InstalledFrom;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "Lokhttp3/Interceptor$Chain;", "chain", "Lokhttp3/Response;", "intercept", "(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljavax/inject/Provider;", "getUe", "()Ljavax/inject/Provider;", "c", "Lcom/kursx/smartbook/prefs/Preferences;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "e", "Lcom/kursx/smartbook/server/FirebaseToken;", "f", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "g", "Lcom/kursx/smartbook/common/InstalledFrom;", "h", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "i", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "j", "Companion", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Interceptors implements Interceptor {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Provider ue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final EncrDataImpl encrData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FirebaseToken firebaseToken;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final DeviceIds deviceIds;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final RegionManagerImpl regionManager;

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\bR\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\bR\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\bR\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\bR\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\bR\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\bR\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\bR\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\bR\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\bR\u0014\u0010\u001d\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\b¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/server/Interceptors$Companion;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "DATE", "Ljava/lang/String;", "TIMEZONE", "LANGUAGE", "TOKEN", "TIME", "SOURCE", "REGION", "BUILD", "CERTIFICATE", "PURCHASES", "EMAIL", "PACKAGE", "BUILD_CONFIG_CODE", "ANDROID_ID", "FINGERPRINT", "PLATFORM", "DAILY_SIGNATURE", "BACKEND_ID", "PURCHASE_COUNT", "VERSION", "DEVICE_FINGERPRINT", "BOOLS", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m106064a() {
            String str = new SimpleDateFormat("HH:mm:ss dd-MM-yyyy", Locale.UK).format(new Date());
            Intrinsics.m151743i(str, "format(...)");
            return str;
        }
    }

    public Interceptors(Context context, Provider ue, Preferences prefs, EncrDataImpl encrData, FirebaseToken firebaseToken, DeviceIds deviceIds, InstalledFrom installedFrom, PurchasesChecker purchasesChecker, RegionManagerImpl regionManager) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(ue, "ue");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(firebaseToken, "firebaseToken");
        Intrinsics.m151744j(deviceIds, "deviceIds");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(regionManager, "regionManager");
        this.context = context;
        this.ue = ue;
        this.prefs = prefs;
        this.encrData = encrData;
        this.firebaseToken = firebaseToken;
        this.deviceIds = deviceIds;
        this.installedFrom = installedFrom;
        this.purchasesChecker = purchasesChecker;
        this.regionManager = regionManager;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:42:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:58:0x022f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0269  */
    /* JADX WARN: Code duplicated, block: B:74:0x026c  */
    /* JADX WARN: Code duplicated, block: B:75:0x026e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0274  */
    /* JADX WARN: Code duplicated, block: B:85:0x0287  */
    /* JADX WARN: Code duplicated, block: B:95:0x02cb  */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        UserDto userDto;
        boolean zAfter;
        boolean z6;
        String subscriptionEnd;
        String email;
        boolean z7;
        boolean zAfter2;
        String subscriptionEnd2;
        String email2;
        Intrinsics.m151744j(chain, "chain");
        Request request = chain.request();
        int iIntValue = ((Number) this.purchasesChecker.mo108402a().getSecond()).intValue();
        Request.Builder builderHeader = request.newBuilder().header("Timezone", TimeZone.getDefault().getID()).header("Date", INSTANCE.m106064a()).header("Region", this.regionManager.mo101050a().getId()).header("Time", String.valueOf(this.prefs.m104944e(SBKey.LAST_READAING_TIME.f112613c, 0))).header("V", ContextExtensionsKt.m101036h(this.context)).header("B", String.valueOf(ContextExtensionsKt.m101035g(this.context))).header("P", "a").header("K", this.context.getPackageName()).header("C", C15351G.f115000a.m106518a(this.context)).header("Source", ((InstalledFrom.Store) this.installedFrom.invoke()).getValue());
        try {
            builderHeader.header("Language", this.prefs.m104959v());
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108355b(e3, this.prefs.m104959v());
            this.prefs.m104937I(SBKey.TO_LANGUAGE_NAME.f112726c);
        }
        Request.Builder builderHeader2 = builderHeader.header("D", String.valueOf(iIntValue));
        String str = (String) this.ue.get();
        if (str == null) {
            str = "";
        }
        Request.Builder builderHeader3 = builderHeader2.header("J", str).header("L", "040f286788fbd917e01262e69e6d780e").header("R", this.encrData.m108254i()).header(RequestConfiguration.MAX_AD_CONTENT_RATING_T, this.prefs.m104947h(SBKey.BACKEND_ID.f112574c, "")).header("W", Build.FINGERPRINT);
        List list = (List) this.purchasesChecker.getPurchasesJson().getValue();
        Request.Builder builderHeader4 = builderHeader3.header("U", String.valueOf(list != null ? Integer.valueOf(list.size()) : null));
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        final Product product = Product.PREMIUM;
        final EncrDataImpl encrDataImplMo108403b = purchasesChecker.getSecretPrefs();
        boolean zBooleanValue = ((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.Interceptors$intercept$lambda$1$$inlined$isPurchased$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue();
        final Product product2 = Product.SUBSCRIPTION;
        final EncrDataImpl encrDataImplMo108403b2 = purchasesChecker.getSecretPrefs();
        String str2 = "email";
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.Interceptors$intercept$lambda$1$$inlined$hasMonthSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else {
            Profile profile = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto2 = (UserDto) profile.getUser().getValue();
            if (Intrinsics.m151739e(userDto2 != null ? userDto2.getSubscription() : null, product2.mo108386d())) {
                UserDto userDto3 = (UserDto) profile.getUser().getValue();
                if (userDto3 == null || (subscriptionEnd2 = userDto3.getSubscriptionEnd()) == null) {
                    zAfter2 = false;
                } else {
                    try {
                        zAfter2 = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
                    } catch (NumberFormatException e4) {
                        UserDto userDto4 = (UserDto) profile.getUser().getValue();
                        if (userDto4 == null || (email2 = userDto4.getEmail()) == null) {
                            email2 = "email";
                        }
                        LoggerKt.m108355b(e4, email2);
                        zAfter2 = false;
                    }
                }
                if (zAfter2) {
                    z7 = true;
                } else {
                    z7 = false;
                }
            } else {
                z7 = false;
            }
            if (z7) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        final Product product3 = Product.YEAR_SUBSCRIPTION;
        final EncrDataImpl encrDataImplMo108403b3 = purchasesChecker.getSecretPrefs();
        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.Interceptors$intercept$lambda$1$$inlined$hasYearSubscription$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                Intrinsics.m151744j(purchasesChecker2, "<this>");
                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
            }
        }.invoke(purchasesChecker)).booleanValue()) {
            z3 = true;
        } else {
            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
            final EncrDataImpl encrDataImplMo108403b4 = purchasesChecker.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.Interceptors$intercept$lambda$1$$inlined$hasYearSubscription$2
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                    Intrinsics.m151744j(purchasesChecker2, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                }
            }.invoke(purchasesChecker)).booleanValue()) {
                z3 = true;
            } else {
                Profile profile2 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                UserDto userDto5 = (UserDto) profile2.getUser().getValue();
                if (Intrinsics.m151739e(userDto5 != null ? userDto5.getSubscription() : null, product3.mo108386d())) {
                    userDto = (UserDto) profile2.getUser().getValue();
                    if (userDto != null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                        zAfter = false;
                    } else {
                        try {
                            zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                        } catch (NumberFormatException e5) {
                            UserDto userDto6 = (UserDto) profile2.getUser().getValue();
                            if (userDto6 != null && (email = userDto6.getEmail()) != null) {
                                str2 = email;
                            }
                            LoggerKt.m108355b(e5, str2);
                            zAfter = false;
                        }
                    }
                    if (zAfter) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                } else {
                    UserDto userDto7 = (UserDto) profile2.getUser().getValue();
                    if (Intrinsics.m151739e(userDto7 != null ? userDto7.getSubscription() : null, product4.mo108386d())) {
                        userDto = (UserDto) profile2.getUser().getValue();
                        if (userDto != null) {
                            zAfter = false;
                        } else {
                            zAfter = false;
                        }
                        if (zAfter) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (!z3) {
            final Product product5 = Product.HALF_YEAR_SUBSCRIPTION;
            if (product5 == Product.OFFLINE && purchasesChecker.getRegionManager().m108431m()) {
                z5 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesChecker.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.Interceptors$intercept$lambda$1$$inlined$hasAccess$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                        Intrinsics.m151744j(purchasesChecker2, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.getSecretPrefs().m108259n(product5).invoke(purchasesChecker)).booleanValue()) {
                    z5 = true;
                } else {
                    final Profile profile3 = purchasesChecker.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.server.Interceptors$intercept$lambda$1$$inlined$hasAccess$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker2) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker2, "<this>");
                            UserDto userDto8 = (UserDto) profile3.getUser().getValue();
                            return Boolean.valueOf((userDto8 == null || (purchases = userDto8.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesChecker)).booleanValue()) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
            }
            z4 = z5;
        }
        String str3 = zBooleanValue + "-" + z2 + "-" + z4;
        boolean zMo108405d = this.purchasesChecker.getHasFakeOrderId();
        PurchasesChecker.Companion companion = PurchasesChecker.INSTANCE;
        Request.Builder builderHeader5 = builderHeader4.header("X", ((Object) str3) + "-" + zMo108405d + "-" + companion.m108409a() + "-" + companion.m108410b() + "-" + this.encrData.m108258m());
        try {
            builderHeader5 = builderHeader5.header(ASCIISecrets.f117213a.m108156y(), Build.VERSION.SDK_INT + " - " + Build.MODEL);
        } catch (IllegalArgumentException e6) {
            e6.printStackTrace();
        }
        String token = this.firebaseToken.getToken();
        if (token != null) {
            builderHeader5.header("Token", token);
        }
        String strMo102981e = this.deviceIds.getFingerprint();
        if (strMo102981e != null) {
            builderHeader5.header("N", strMo102981e);
        }
        String strMo102977a = this.deviceIds.getAndroidId();
        if (strMo102977a != null) {
            builderHeader5.header("M", strMo102977a);
        }
        Response responseProceed = chain.proceed(builderHeader5.build());
        Intrinsics.m151743i(responseProceed, "proceed(...)");
        return responseProceed;
    }
}
