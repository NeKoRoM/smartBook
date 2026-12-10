package com.kursx.smartbook.shared;

import android.content.Context;
import com.json.C13474fc;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.entities.PagesMode;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.onyx.OnyxApi;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BC\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001a¢\u0006\u0004\b\u001f\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b#\u0010+R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b%\u0010-R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u00102\u001a\u0004\b!\u00103R\u0011\u00106\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b.\u00105R\u0013\u00109\u001a\u0004\u0018\u0001078F¢\u0006\u0006\u001a\u0004\b)\u00108R\u0011\u0010;\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b:\u00105¨\u0006<"}, m150671d2 = {"Lcom/kursx/smartbook/shared/ABTesting;", "", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/onyx/EInkApi;", "eInkApi", "Lcom/kursx/smartbook/onyx/OnyxApi;", "onyxApi", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/onyx/EInkApi;Lcom/kursx/smartbook/onyx/OnyxApi;Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "", C13474fc.c.f100190b, "", "isTranslatable", "Lcom/kursx/smartbook/prefs/KeyValue;", "h", "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/kursx/smartbook/prefs/KeyValue;", "language", "", "j", "(Ljava/lang/String;)I", CampaignEx.JSON_KEY_AD_K, "()I", "a", "Landroid/content/Context;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/PurchasesChecker;", "f", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "e", "Lcom/kursx/smartbook/onyx/EInkApi;", "()Lcom/kursx/smartbook/onyx/EInkApi;", "Lcom/kursx/smartbook/onyx/OnyxApi;", "()Lcom/kursx/smartbook/onyx/OnyxApi;", "g", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Lcom/kursx/smartbook/prefs/KeyValue;", "()Lcom/kursx/smartbook/prefs/KeyValue;", "autoBookmark", "()Z", "translatorsVisible", "Lcom/kursx/smartbook/entities/PagesMode;", "()Lcom/kursx/smartbook/entities/PagesMode;", "pageMode", "i", "isHighlightLearnt", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ABTesting {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final EInkApi eInkApi;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final OnyxApi onyxApi;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final KeyValue autoBookmark;

    public ABTesting(Context context, Preferences prefs, FirebaseRemoteConfig remoteConfig, PurchasesChecker purchasesChecker, EInkApi eInkApi, OnyxApi onyxApi, AnalyticsImpl analytics) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(eInkApi, "eInkApi");
        Intrinsics.m151744j(onyxApi, "onyxApi");
        Intrinsics.m151744j(analytics, "analytics");
        this.context = context;
        this.prefs = prefs;
        this.remoteConfig = remoteConfig;
        this.purchasesChecker = purchasesChecker;
        this.eInkApi = eInkApi;
        this.onyxApi = onyxApi;
        this.analytics = analytics;
        this.autoBookmark = new KeyValue(SBKey.AUTO_BOOKMARK.f112572c, Boolean.valueOf(m108122e() != null || remoteConfig.mo101053c("auto_bookmark")));
    }

    /* JADX INFO: renamed from: a */
    public final int m108118a() {
        double d3;
        int integer = this.context.getResources().getInteger(com.kursx.smartbook.res.R.integer.f114267a);
        if (integer != 2) {
            d3 = integer != 3 ? 1.0d : 1.5d;
        } else {
            d3 = 1.25d;
        }
        return this.prefs.m104944e(SBKey.SETTINGS_BUTTONS_SIZE.f112682c, ((int) (d3 * ((double) this.remoteConfig.mo101052b("buttons_size")))) + 5);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final KeyValue getAutoBookmark() {
        return this.autoBookmark;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EInkApi getEInkApi() {
        return this.eInkApi;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final OnyxApi getOnyxApi() {
        return this.onyxApi;
    }

    /* JADX INFO: renamed from: e */
    public final PagesMode m108122e() {
        String strM104958u = this.prefs.m104958u(SBKey.SETTINGS_PAGER.f112691c);
        Object obj = null;
        if (strM104958u == null) {
            return null;
        }
        for (Object obj2 : PagesMode.m102613c()) {
            if (Intrinsics.m151739e(((PagesMode) obj2).getValue(), strM104958u)) {
                obj = obj2;
                break;
            }
        }
        return (PagesMode) obj;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final PurchasesChecker getPurchasesChecker() {
        return this.purchasesChecker;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m108124g() {
        if (this.remoteConfig.mo101053c("translators_visible")) {
            Preferences preferences = this.prefs;
            SBKey.TRANSLATORS_BUTTON_CLICK translators_button_click = SBKey.TRANSLATORS_BUTTON_CLICK.f112732c;
            DateTime dateTime = DateTime.f117260a;
            if (Intrinsics.m151739e(preferences.m104947h(translators_button_click, dateTime.m108212m()), dateTime.m108212m())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final KeyValue m108125h(String fileName, Boolean isTranslatable) {
        PronunciationPreferences pronunciationPreferences = new PronunciationPreferences(this.prefs, fileName);
        return new KeyValue(SBKey.BOOKMARK_WITH_BACKGROUND.f112580c, Boolean.valueOf(!(pronunciationPreferences.m104973d(isTranslatable) || pronunciationPreferences.m104974e()) || this.onyxApi.mo104685a()));
    }

    /* JADX INFO: renamed from: i */
    public final boolean m108126i() {
        return this.prefs.m104949j(new KeyValue(SBKey.SETTING_HIGHLIGHT_LEARNT.f112717c, Boolean.TRUE));
    }

    /* JADX INFO: renamed from: j */
    public final int m108127j(String language) {
        double d3;
        Intrinsics.m151744j(language, "language");
        int integer = this.context.getResources().getInteger(com.kursx.smartbook.res.R.integer.f114267a);
        if (integer != 2) {
            d3 = integer != 3 ? 1.0d : 1.5d;
        } else {
            d3 = 1.25d;
        }
        int iM104944e = this.prefs.m104944e(SBKey.SETTINGS_TEXT_SIZE.f112702c, (int) (d3 * ((double) this.remoteConfig.mo101052b("text_size"))));
        return ArraysKt.m150978h0(StringUtil.f107087a.m101061d(), language) ? (int) (((double) iM104944e) * 1.4d) : iM104944e;
    }

    /* JADX INFO: renamed from: k */
    public final int m108128k() {
        double d3;
        int integer = this.context.getResources().getInteger(com.kursx.smartbook.res.R.integer.f114267a);
        if (integer != 2) {
            d3 = integer != 3 ? 1.0d : 1.5d;
        } else {
            d3 = 1.25d;
        }
        return this.prefs.m104944e(SBKey.SETTINGS_TRANSLATION_SIZE.f112707c, ((int) (d3 * ((double) this.remoteConfig.mo101052b("text_size")))) - 1);
    }
}
