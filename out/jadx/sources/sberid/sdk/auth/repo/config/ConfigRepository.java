package sberid.sdk.auth.repo.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import sberid.sdk.auth.analytics.SberIDAnalyticsPlugin;
import sberid.sdk.auth.analytics.SberIDBlockReason;
import sberid.sdk.auth.model.StandName;
import sberid.sdk.auth.model.VersionSDKMessage;
import sberid.sdk.auth.model.response.AndroidVersionSdkData;
import sberid.sdk.auth.model.response.ConfigModel;
import sberid.sdk.auth.model.response.SberIDServerException;
import sberid.sdk.auth.model.response.Toggles;
import sberid.sdk.auth.remote.ConfigApiMapper;
import sberid.sdk.auth.repo.BuildConfigWrapper;
import sberid.sdk.auth.utils.CollectionUtilsKt;
import sberid.sdk.auth.utils.DataUtilsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 '2\u00020\u0001:\u00016J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u0007¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b¢\u0006\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0014\u00102\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u00101R\u0014\u00105\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00104¨\u00067"}, m150671d2 = {"Lsberid/sdk/auth/repo/config/ConfigRepository;", "", "", "clientId", "", "currentTime", "currentSDKVersion", "", "c", "(Ljava/lang/String;JLjava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "blackList", "g", "(Ljava/util/Set;Ljava/lang/String;)Z", "Lsberid/sdk/auth/model/response/AndroidVersionSdkData;", "versionData", "Lsberid/sdk/auth/model/VersionSDKMessage;", CampaignEx.JSON_KEY_AD_K, "(Lsberid/sdk/auth/model/response/AndroidVersionSdkData;Ljava/lang/String;)Lsberid/sdk/auth/model/VersionSDKMessage;", "messageType", "currentVersion", "i", "(Lsberid/sdk/auth/model/VersionSDKMessage;Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/SharedPreferences$Editor;", "editor", "Lsberid/sdk/auth/model/response/ConfigModel;", "configModel", "", "j", "(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Lsberid/sdk/auth/model/response/ConfigModel;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Z", "h", "()Z", "Lsberid/sdk/auth/model/StandName;", "standName", "f", "(Lsberid/sdk/auth/model/StandName;)Ljava/lang/String;", "e", "()Ljava/util/Set;", "Lsberid/sdk/auth/analytics/SberIDAnalyticsPlugin;", "a", "Lsberid/sdk/auth/analytics/SberIDAnalyticsPlugin;", "analyticsPlugin", "Lsberid/sdk/auth/remote/ConfigApiMapper;", "Lsberid/sdk/auth/remote/ConfigApiMapper;", "configApiMapper", "Landroid/content/SharedPreferences;", "Landroid/content/SharedPreferences;", "cacheData", "Landroid/content/Context;", "Landroid/content/Context;", "appContext", "Companion", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class ConfigRepository {

    /* JADX INFO: renamed from: e */
    private static final Companion f194641e = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SberIDAnalyticsPlugin analyticsPlugin;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ConfigApiMapper configApiMapper;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SharedPreferences cacheData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Context appContext;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150669bv = {1, 0, 3}, m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m150671d2 = {"Lsberid/sdk/auth/repo/config/ConfigRepository$Companion;", "", "()V", "CACHE_BLACKLIST_KEY", "", "CACHE_HOST_WHITE_LIST_HOST_KEY", "CACHE_OIDC_2_APP_ENABLED_KEY", "CACHE_OIDC_WEB_URL_KEY", "CACHE_TIME_KEY", "CACHE_VERSION_CURRENT_KEY", "CACHE_VERSION_ERROR_KEY", "CACHE_VERSION_WARNING_KEY", "CACHE_WEB_VIEW_ENABLED_KEY", "TAG", "SberIdSDK_release"}, m150672k = 1, m150673mv = {1, 4, 0})
    static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: b */
    private final boolean m167397b(String clientId, long currentTime, String currentSDKVersion) {
        try {
            String string = this.cacheData.getString("sber_id_current_version_sdk_key", null);
            Intrinsics.m151741g(string);
            Intrinsics.m151743i(string, "cacheData.getString(CACH…SION_CURRENT_KEY, null)!!");
            String string2 = this.cacheData.getString("sber_id_warning_version_sdk_key", null);
            Intrinsics.m151741g(string2);
            Intrinsics.m151743i(string2, "cacheData.getString(CACH…SION_WARNING_KEY, null)!!");
            Set<String> stringSet = this.cacheData.getStringSet("sber_id_error_version_sdk_key", null);
            Intrinsics.m151741g(stringSet);
            Intrinsics.m151743i(stringSet, "cacheData.getStringSet(C…ERSION_ERROR_KEY, null)!!");
            VersionSDKMessage versionSDKMessageM167402k = m167402k(new AndroidVersionSdkData(string, string2, stringSet), currentSDKVersion);
            Set<String> stringSet2 = this.cacheData.getStringSet("sber_id_blacklist_cache_data_key", null);
            Intrinsics.m151741g(stringSet2);
            Intrinsics.m151743i(stringSet2, "cacheData.getStringSet(C…HE_BLACKLIST_KEY, null)!!");
            return m167399g(stringSet2, clientId) || versionSDKMessageM167402k == VersionSDKMessage.ERROR;
        } catch (NullPointerException unused) {
            return m167398c(clientId, currentTime, currentSDKVersion);
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m167398c(String clientId, long currentTime, String currentSDKVersion) {
        try {
            ConfigModel configModelM167390a = this.configApiMapper.m167390a();
            SharedPreferences.Editor editorEdit = this.cacheData.edit();
            editorEdit.putLong("sber_id_config_cache_time_key", currentTime);
            editorEdit.putStringSet("sber_id_blacklist_cache_data_key", configModelM167390a.getBlackList());
            editorEdit.putStringSet("sber_id_host_white_list_cache_data_key", configModelM167390a.getHostWhiteList());
            AndroidVersionSdkData androidCheck = configModelM167390a.getVersionData().getAndroidCheck();
            editorEdit.putStringSet("sber_id_error_version_sdk_key", androidCheck.getErrorSet());
            editorEdit.putString("sber_id_warning_version_sdk_key", androidCheck.getWarningVersion());
            editorEdit.putString("sber_id_current_version_sdk_key", androidCheck.getCurrentVersion());
            Intrinsics.m151743i(editorEdit, "this");
            m167401j(editorEdit, clientId, configModelM167390a);
            Toggles toggles = configModelM167390a.getToggles();
            editorEdit.putBoolean("sber_id_web_view_enabled_key", toggles != null ? toggles.getSberIDWebViewEnabled() : false);
            Toggles toggles2 = configModelM167390a.getToggles();
            editorEdit.putBoolean("sber_id_oidc_2_app_enabled_key", toggles2 != null ? toggles2.getSberIDOIDC2AppEnabled() : true).apply();
            return m167399g(configModelM167390a.getBlackList(), clientId) || m167402k(configModelM167390a.getVersionData().getAndroidCheck(), currentSDKVersion) == VersionSDKMessage.ERROR;
        } catch (SberIDServerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    private final boolean m167399g(Set blackList, String clientId) {
        boolean zContains = CollectionUtilsKt.m167412b(blackList).contains(clientId);
        if (zContains) {
            this.analyticsPlugin.m167315n(SberIDBlockReason.BLACKLIST);
        }
        return zContains;
    }

    /* JADX INFO: renamed from: i */
    private final String m167400i(VersionSDKMessage messageType, String currentVersion) {
        String string = this.appContext.getString(messageType.getLogMessageRes(), currentVersion);
        Intrinsics.m151743i(string, "appContext.getString(mes…ssageRes, currentVersion)");
        return string;
    }

    /* JADX INFO: renamed from: j */
    private final void m167401j(SharedPreferences.Editor editor, String clientId, ConfigModel configModel) {
        String sberIDOidcWebUrl;
        Map oidcUrlMap = configModel.getOidcUrlMap();
        if (oidcUrlMap == null || (sberIDOidcWebUrl = CollectionUtilsKt.m167411a(oidcUrlMap, clientId)) == null) {
            sberIDOidcWebUrl = configModel.getSberIDOidcWebUrl();
        }
        if (URLUtil.isValidUrl(sberIDOidcWebUrl)) {
            editor.putString("sber_id_oidc_web_url_key", sberIDOidcWebUrl);
        }
    }

    /* JADX INFO: renamed from: k */
    private final VersionSDKMessage m167402k(AndroidVersionSdkData versionData, String currentSDKVersion) {
        if (versionData.getErrorSet().contains(currentSDKVersion)) {
            this.analyticsPlugin.m167315n(SberIDBlockReason.SDK_VERSION);
            VersionSDKMessage versionSDKMessage = VersionSDKMessage.ERROR;
            Log.e("ConfigRepository", m167400i(versionSDKMessage, versionData.getCurrentVersion()));
            return versionSDKMessage;
        }
        if (currentSDKVersion.compareTo(versionData.getWarningVersion()) <= 0) {
            VersionSDKMessage versionSDKMessage2 = VersionSDKMessage.WARNING;
            Log.w("ConfigRepository", m167400i(versionSDKMessage2, versionData.getCurrentVersion()));
            return versionSDKMessage2;
        }
        if (currentSDKVersion.compareTo(versionData.getCurrentVersion()) >= 0) {
            return VersionSDKMessage.CURRENT;
        }
        VersionSDKMessage versionSDKMessage3 = VersionSDKMessage.INFO;
        Log.i("ConfigRepository", m167400i(versionSDKMessage3, versionData.getCurrentVersion()));
        return versionSDKMessage3;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m167403d(String clientId) {
        Intrinsics.m151744j(clientId, "clientId");
        Locale locale = Locale.getDefault();
        Intrinsics.m151743i(locale, "Locale.getDefault()");
        String lowerCase = clientId.toLowerCase(locale);
        Intrinsics.m151743i(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
        Calendar calendar = Calendar.getInstance();
        Intrinsics.m151743i(calendar, "Calendar.getInstance()");
        long timeInMillis = calendar.getTimeInMillis();
        long j3 = this.cacheData.getLong("sber_id_config_cache_time_key", 0L);
        if (j3 == 0) {
            Log.d("ConfigRepository", "Start loading config from network no cache");
            return m167398c(lowerCase, timeInMillis, BuildConfigWrapper.f194637a.m167391a());
        }
        if (Intrinsics.m151739e(DataUtilsKt.m167414b(timeInMillis), DataUtilsKt.m167414b(j3))) {
            Log.d("ConfigRepository", "Start check by config from cache");
            return m167397b(lowerCase, timeInMillis, BuildConfigWrapper.f194637a.m167391a());
        }
        Log.d("ConfigRepository", "Start loading config from network expired cache");
        return m167398c(lowerCase, timeInMillis, BuildConfigWrapper.f194637a.m167391a());
    }

    /* JADX INFO: renamed from: e */
    public final Set m167404e() {
        return this.cacheData.getStringSet("sber_id_host_white_list_cache_data_key", null);
    }

    /* JADX INFO: renamed from: f */
    public final String m167405f(StandName standName) {
        Intrinsics.m151744j(standName, "standName");
        StandName standName2 = StandName.PROM;
        if (standName != standName2) {
            return standName.getUrl();
        }
        String string = this.cacheData.getString("sber_id_oidc_web_url_key", standName2.getUrl());
        if (string == null) {
            string = standName2.getUrl();
        }
        Intrinsics.m151743i(string, "cacheData.getString(CACH…EY, PROM.url) ?: PROM.url");
        return string;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m167406h() {
        return this.cacheData.getBoolean("sber_id_web_view_enabled_key", false);
    }
}
