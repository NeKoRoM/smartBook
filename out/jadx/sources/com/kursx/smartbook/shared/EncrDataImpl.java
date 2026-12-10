package com.kursx.smartbook.shared;

import android.content.Context;
import android.os.Build;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.EncrData;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.pddstudio.preferences.encrypted.EncryptedPreferences;
import java.util.ArrayList;
import java.util.Date;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Singleton
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 22\u00020\u0001:\u0001CB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\r0\rH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u001d\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u001a\u0010\u0014J&\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0002\b\u001d2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\r¢\u0006\u0004\b!\u0010\u0017J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\bJ\u000f\u0010#\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b#\u0010\u000fJ\u0017\u0010%\u001a\u00020\u00062\b\u0010$\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b%\u0010\u0017J\u000f\u0010&\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b&\u0010\u000fJ\u0015\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020\u00062\u0006\u0010$\u001a\u00020\r¢\u0006\u0004\b-\u0010\u0017J\u0017\u0010/\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b/\u0010\u0017J\u0017\u00100\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b0\u0010\u0017J\u0017\u00101\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b1\u0010\u0017J\u0017\u00102\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b2\u0010\u0017J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010\u000fJ\u000f\u00104\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b4\u0010\u000fJ\u000f\u00105\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b5\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u00106\u001a\u0004\b7\u00108R\u001f\u0010=\u001a\n \u0018*\u0004\u0018\u000109098\u0006¢\u0006\f\n\u0004\b\u0016\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010B\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010A¨\u0006D"}, m150671d2 = {"Lcom/kursx/smartbook/shared/EncrDataImpl;", "Lcom/kursx/smartbook/common/EncrData;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "B", "()V", CampaignEx.JSON_KEY_AD_Q, "", "m", "()Z", "", "i", "()Ljava/lang/String;", "Lcom/kursx/smartbook/shared/Product;", AppLovinEventTypes.USER_VIEWED_PRODUCT, "value", "v", "(Lcom/kursx/smartbook/shared/Product;Z)V", "date", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "kotlin.jvm.PlatformType", "a", "w", "Lkotlin/Function1;", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "Lkotlin/ExtensionFunctionType;", C13832nb.f102296q, "(Lcom/kursx/smartbook/shared/Product;)Lkotlin/jvm/functions/Function1;", "user", "y", "t", "l", C14170v8.h.f104159W, "x", "z", "", "code", "u", "(I)V", "r", "(Ljava/lang/String;Ljava/lang/String;)V", "s", "translator", "g", "f", "h", "e", "A", TtmlNode.TAG_P, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/content/Context;", "j", "()Landroid/content/Context;", "Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;", "Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;", CampaignEx.JSON_KEY_AD_K, "()Lcom/pddstudio/preferences/encrypted/EncryptedPreferences;", "preferences", "c", "Z", "firstStart", "Ljava/lang/String;", "subscriptionType", "Companion", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class EncrDataImpl implements EncrData {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final EncryptedPreferences preferences;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean firstStart;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String subscriptionType;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/shared/EncrDataImpl$Companion;", "", "<init>", "()V", "", "", "chars", "", "a", "([I)Ljava/lang/String;", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m108271a(int... chars) {
            Intrinsics.m151744j(chars, "chars");
            ArrayList arrayList = new ArrayList(chars.length);
            for (int i3 : chars) {
                arrayList.add(Character.valueOf((char) i3));
            }
            return new String(CollectionsKt.m151127j1(arrayList));
        }
    }

    public EncrDataImpl(Context context) {
        Intrinsics.m151744j(context, "context");
        this.context = context;
        EncryptedPreferences.Builder builder = new EncryptedPreferences.Builder(context);
        Companion companion = INSTANCE;
        EncryptedPreferences encryptedPreferencesM119177f = builder.m119178g(companion.m108271a(80, 69, 82, 83, 79, 78, 65, 76, 95, 68, 65, 84, 65)).m119177f();
        this.preferences = encryptedPreferencesM119177f;
        this.firstStart = encryptedPreferencesM119177f.m119167o(false).isEmpty();
        this.subscriptionType = companion.m108271a(83, 85, 66, 83, 67, 82, 73, 80, 84, 73, 79, 78, 95, 84, 89, 80, 69);
        try {
            String strM108766e = StringExtensionsKt.m108766e(ExtensionsKt.m108731c(new Date()));
            encryptedPreferencesM119177f.m119166l().m119186g(ASCIISecrets.f117213a.m108136e(), strM108766e + StringExtensionsKt.m108766e(strM108766e + ReflectionKt.m108417b(Build.VERSION.SDK_INT, context))).m119183a();
        } catch (Throwable th) {
            LoggerKt.m108356c(th, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final boolean m108246o(EncrDataImpl encrDataImpl, Product product, PurchasesChecker purchasesChecker) {
        Intrinsics.m151744j(purchasesChecker, "<this>");
        return encrDataImpl.preferences.m119168p("SHARING_" + product.mo108387e(), false);
    }

    /* JADX INFO: renamed from: A */
    public final String m108247A() {
        String strM119170r = this.preferences.m119170r(ASCIISecrets.f117213a.m108153v(), "text");
        Intrinsics.m151743i(strM119170r, "getString(...)");
        return strM119170r;
    }

    /* JADX INFO: renamed from: B */
    public final void m108248B() {
        this.preferences.m119166l().m119185f(ASCIISecrets.f117213a.m108155x(), ContextExtensionsKt.m101035g(this.context)).m119183a();
    }

    @Override // com.kursx.smartbook.common.EncrData
    /* JADX INFO: renamed from: a */
    public String mo101037a() {
        return this.preferences.m119170r("INSTALL_DATE", "");
    }

    @Override // com.kursx.smartbook.common.EncrData
    /* JADX INFO: renamed from: b */
    public void mo101038b(String date) {
        Intrinsics.m151744j(date, "date");
        this.preferences.m119166l().m119186g("INSTALL_DATE", date).m119183a();
    }

    /* JADX INFO: renamed from: d */
    public final String m108249d() {
        return this.preferences.m119170r(ASCIISecrets.f117213a.m108134c(), null);
    }

    /* JADX INFO: renamed from: e */
    public final void m108250e(String translator) {
        if (translator == null) {
            m108263s(ASCIISecrets.f117213a.m108134c());
        } else {
            this.preferences.m119166l().m119186g(ASCIISecrets.f117213a.m108134c(), translator).m119183a();
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m108251f(String translator) {
        if (translator == null) {
            m108263s(ASCIISecrets.f117213a.m108148q());
        } else {
            this.preferences.m119166l().m119186g(ASCIISecrets.f117213a.m108148q(), translator).m119183a();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m108252g(String translator) {
        if (translator == null) {
            m108263s(ASCIISecrets.f117213a.m108153v());
        } else {
            this.preferences.m119166l().m119186g(ASCIISecrets.f117213a.m108153v(), translator).m119183a();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m108253h(String translator) {
        if (translator == null) {
            m108263s(ASCIISecrets.f117213a.m108157z());
        } else {
            this.preferences.m119166l().m119186g(ASCIISecrets.f117213a.m108157z(), translator).m119183a();
        }
    }

    /* JADX INFO: renamed from: i */
    public final String m108254i() {
        String strM119170r = this.preferences.m119170r(ASCIISecrets.f117213a.m108136e(), "");
        Intrinsics.m151743i(strM119170r, "getString(...)");
        return strM119170r;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final EncryptedPreferences getPreferences() {
        return this.preferences;
    }

    /* JADX INFO: renamed from: l */
    public final String m108257l() {
        return this.preferences.m119170r(INSTANCE.m108271a(117, io.appmetrica.analytics.BuildConfig.API_LEVEL, 101, IronSourceConstants.FIRST_INSTANCE_RESULT), null);
    }

    /* JADX INFO: renamed from: m */
    public final boolean m108258m() {
        return this.preferences.m119168p(ASCIISecrets.f117213a.m108143l(), false);
    }

    /* JADX INFO: renamed from: n */
    public final Function1 m108259n(final Product product) {
        Intrinsics.m151744j(product, "product");
        return new Function1() { // from class: com.kursx.smartbook.shared.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(EncrDataImpl.m108246o(this.f118264b, product, (PurchasesChecker) obj));
            }
        };
    }

    /* JADX INFO: renamed from: p */
    public final String m108260p() {
        return this.preferences.m119170r(ASCIISecrets.f117213a.m108148q(), null);
    }

    /* JADX INFO: renamed from: q */
    public final void m108261q() {
        if (this.firstStart) {
            this.preferences.m119166l().m119184e(ASCIISecrets.f117213a.m108143l(), true).m119183a();
        }
    }

    /* JADX INFO: renamed from: r */
    public final void m108262r(String key, String value) {
        Intrinsics.m151744j(key, "key");
        if (value == null) {
            m108263s(key);
        } else {
            this.preferences.m119166l().m119186g(key, value).m119183a();
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m108263s(String key) {
        Intrinsics.m151744j(key, "key");
        this.preferences.m119166l().m119187i(key).m119183a();
    }

    /* JADX INFO: renamed from: t */
    public final void m108264t() {
        this.preferences.m119166l().m119187i(INSTANCE.m108271a(117, io.appmetrica.analytics.BuildConfig.API_LEVEL, 101, IronSourceConstants.FIRST_INSTANCE_RESULT)).m119183a();
    }

    /* JADX INFO: renamed from: u */
    public final void m108265u(int code) {
        this.preferences.m119166l().m119185f("code_" + code, code).m119183a();
    }

    /* JADX INFO: renamed from: v */
    public final void m108266v(Product product, boolean value) {
        Intrinsics.m151744j(product, "product");
        this.preferences.m119166l().m119184e(product.mo108387e(), value).m119183a();
    }

    /* JADX INFO: renamed from: w */
    public final void m108267w(Product product, boolean value) {
        Intrinsics.m151744j(product, "product");
        this.preferences.m119166l().m119184e("SHARING_" + product.mo108387e(), value).m119183a();
    }

    /* JADX INFO: renamed from: x */
    public final void m108268x(String key) {
        if (key == null) {
            this.preferences.m119166l().m119187i(this.subscriptionType).m119183a();
        } else {
            this.preferences.m119166l().m119186g(this.subscriptionType, key).m119183a();
        }
    }

    /* JADX INFO: renamed from: y */
    public final void m108269y(String user) {
        Intrinsics.m151744j(user, "user");
        this.preferences.m119166l().m119186g(INSTANCE.m108271a(117, io.appmetrica.analytics.BuildConfig.API_LEVEL, 101, IronSourceConstants.FIRST_INSTANCE_RESULT), user).m119183a();
    }

    /* JADX INFO: renamed from: z */
    public final String m108270z() {
        return this.preferences.m119170r(this.subscriptionType, null);
    }
}
