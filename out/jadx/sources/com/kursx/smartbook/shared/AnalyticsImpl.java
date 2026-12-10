package com.kursx.smartbook.shared;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.core.os.BundleKt;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.json.C14170v8;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BE\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0012H\u0016¢\u0006\u0004\b!\u0010\u001aJG\u0010&\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00122.\u0010%\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010$0#0\"\"\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010$0#H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010+\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u00122\u0006\u0010*\u001a\u00020)¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010-\u001a\u0004\b.\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u0012068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006:"}, m150671d2 = {"Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Lcom/kursx/smartbook/common/Analytics;", "Landroid/content/Context;", "context", "Lkotlinx/coroutines/CoroutineScope;", "applicationScope", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/common/PreferredLanguage;", "preferredLanguage", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "<init>", "(Landroid/content/Context;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/common/PreferredLanguage;Lcom/kursx/smartbook/common/InstalledFrom;)V", "", C14170v8.h.f104159W, "value", "", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "sourceLanguage", "c", "(Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "Landroid/os/Bundle;", "bundle", "f", "(Ljava/lang/String;Landroid/os/Bundle;)V", "screen", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "Lkotlin/Pair;", "", "pairs", "a", "(Ljava/lang/String;[Lkotlin/Pair;)V", C14170v8.i.f104218D, "", "code", "h", "(Ljava/lang/String;I)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "Lcom/google/firebase/analytics/FirebaseAnalytics;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/google/firebase/analytics/FirebaseAnalytics;", "analytics", "", "e", "()Ljava/util/List;", "disabledEvents", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AnalyticsImpl implements Analytics {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final FirebaseAnalytics analytics;

    /* JADX INFO: renamed from: com.kursx.smartbook.shared.AnalyticsImpl$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.shared.AnalyticsImpl$1", m151441f = "AnalyticsImpl.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C156011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f117225l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ PreferredLanguage f117227n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C156011(PreferredLanguage preferredLanguage, Continuation continuation) {
            super(2, continuation);
            this.f117227n = preferredLanguage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AnalyticsImpl.this.new C156011(this.f117227n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C156011) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f117225l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.ResultKt.m150695b(obj);
            try {
                AnalyticsImpl.this.m108163i("language", (String) this.f117227n.invoke());
            } catch (SQLiteException e3) {
                e3.printStackTrace();
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:57:0x019a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0243  */
    public AnalyticsImpl(Context context, CoroutineScope applicationScope, Preferences prefs, FirebaseRemoteConfig remoteConfig, PurchasesChecker purchasesChecker, PreferredLanguage preferredLanguage, InstalledFrom installedFrom) {
        boolean zAfter;
        boolean z2;
        boolean zAfter2;
        boolean z3;
        boolean z4;
        String subscriptionEnd;
        String email;
        String subscriptionEnd2;
        String email2;
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(applicationScope, "applicationScope");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(preferredLanguage, "preferredLanguage");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        this.context = context;
        this.prefs = prefs;
        this.remoteConfig = remoteConfig;
        FirebaseAnalytics firebaseAnalytics = FirebaseAnalytics.getInstance(context);
        Intrinsics.m151743i(firebaseAnalytics, "getInstance(...)");
        this.analytics = firebaseAnalytics;
        m108163i("translation", prefs.m104959v());
        m108163i("store", ((InstalledFrom.Store) installedFrom.invoke()).getValue());
        Profile profile = purchasesChecker.getProfile();
        UserDto userDto = (UserDto) profile.getUser().getValue();
        String str = "email";
        if (userDto == null || (subscriptionEnd2 = userDto.getSubscriptionEnd()) == null) {
            zAfter = false;
        } else {
            try {
                zAfter = DateTime.f117260a.m108210k(subscriptionEnd2).after(new Date());
            } catch (NumberFormatException e3) {
                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                LoggerKt.m108355b(e3, (userDto2 == null || (email2 = userDto2.getEmail()) == null) ? "email" : email2);
                zAfter = false;
            }
        }
        if (zAfter) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.HALF_YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.YEAR_SUBSCRIPTION_1).invoke(purchasesChecker)).booleanValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            m108163i("subscription", "subscription");
        }
        Profile profile2 = purchasesChecker.getProfile();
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
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z3 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.HALF_YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z3 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.YEAR_SUBSCRIPTION).invoke(purchasesChecker)).booleanValue()) {
            z3 = true;
        } else if (((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), Product.YEAR_SUBSCRIPTION_1).invoke(purchasesChecker)).booleanValue()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            Product product = Product.PREMIUM;
            Product product2 = Product.OFFLINE;
            if (!((product == product2 && purchasesChecker.mo108407f().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), product).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getProfile(), product).invoke(purchasesChecker)).booleanValue())) {
                Product product3 = Product.REWORD_PREMIUM;
                z4 = (product3 == product2 && purchasesChecker.mo108407f().m108431m()) || ((Boolean) new EncrDataImplKt$isPurchased$1(purchasesChecker.mo108403b(), product3).invoke(purchasesChecker)).booleanValue() || ((Boolean) purchasesChecker.mo108403b().m108259n(product3).invoke(purchasesChecker)).booleanValue() || ((Boolean) new ProfileKt$isPurchased$1(purchasesChecker.getProfile(), product3).invoke(purchasesChecker)).booleanValue();
            }
        }
        if (z4) {
            m108163i("premium", "premium");
        }
        BuildersKt__Builders_commonKt.m158294d(applicationScope, null, null, new C156011(preferredLanguage, null), 3, null);
    }

    /* JADX INFO: renamed from: e */
    private final List m108161e() {
        return this.remoteConfig.m108299i("disabled_events");
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m108162g(AnalyticsImpl analyticsImpl, String str, Bundle bundle, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            bundle = null;
        }
        analyticsImpl.m108164f(str, bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public final void m108163i(String key, String value) {
        this.analytics.m82349c(key, value);
    }

    @Override // com.kursx.smartbook.common.Analytics
    /* JADX INFO: renamed from: a */
    public void mo101014a(String event, Pair... pairs) {
        Intrinsics.m151744j(event, "event");
        Intrinsics.m151744j(pairs, "pairs");
        if (m108161e().contains(event)) {
            return;
        }
        this.analytics.m82348b(event, BundleKt.m27422b((Pair[]) Arrays.copyOf(pairs, pairs.length)));
    }

    @Override // com.kursx.smartbook.common.Analytics
    /* JADX INFO: renamed from: b */
    public void mo101015b(String screen) {
        Intrinsics.m151744j(screen, "screen");
        this.analytics.m82348b("SCREEN_VIEW", BundleKt.m27422b(TuplesKt.m150704a("name", screen)));
    }

    @Override // com.kursx.smartbook.common.Analytics
    /* JADX INFO: renamed from: c */
    public void mo101016c(String sourceLanguage) {
        Intrinsics.m151744j(sourceLanguage, "sourceLanguage");
        this.analytics.m82349c("translation", this.prefs.m104959v());
        this.analytics.m82349c("language", sourceLanguage);
    }

    /* JADX INFO: renamed from: f */
    public final void m108164f(String event, Bundle bundle) {
        Intrinsics.m151744j(event, "event");
        if (m108161e().contains(event)) {
            return;
        }
        this.analytics.m82348b(event, bundle);
    }

    /* JADX INFO: renamed from: h */
    public final void m108165h(String domain, int code) {
        Intrinsics.m151744j(domain, "domain");
        mo101014a("HTTP_EXCEPTION", TuplesKt.m150704a(C14170v8.i.f104218D, domain), TuplesKt.m150704a("code", String.valueOf(code)));
    }
}
