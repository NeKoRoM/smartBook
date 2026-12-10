package com.fingerprintjs.android.fingerprint.signal_providers.device_state;

import com.fingerprintjs.android.fingerprint.signal_providers.RawData;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001BÕ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00152\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010!R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010*\u001a\u0004\b,\u0010!R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010!R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010!R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b3\u0010*\u001a\u0004\b1\u0010!R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b)\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010*\u001a\u0004\b4\u0010!R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b6\u0010!R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u0010!R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010*\u001a\u0004\b-\u0010!R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b3\u0010!R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b7\u0010!R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010*\u001a\u0004\b:\u0010!R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b<\u0010*\u001a\u0004\b=\u0010!R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010*\u001a\u0004\b>\u0010!R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b?\u0010!R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010*\u001a\u0004\b@\u0010!R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b>\u0010A\u001a\u0004\bB\u0010CR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b@\u0010*\u001a\u0004\b9\u0010!R\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010*\u001a\u0004\b<\u0010!R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u00198\u0006¢\u0006\f\n\u0004\b8\u0010E\u001a\u0004\b/\u0010FR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b;\u0010!R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010*\u001a\u0004\b5\u0010!R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010*\u001a\u0004\bD\u0010!¨\u0006G"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/device_state/DeviceStateRawData;", "Lcom/fingerprintjs/android/fingerprint/signal_providers/RawData;", "", "adbEnabled", "developmentSettingsEnabled", "httpProxy", "transitionAnimationScale", "windowAnimationScale", "dataRoamingEnabled", "accessibilityEnabled", "defaultInputMethod", "rttCallingMode", "touchExplorationEnabled", "alarmAlertPath", "dateFormat", "endButtonBehaviour", "fontScale", "screenOffTimeout", "textAutoReplaceEnable", "textAutoPunctuate", "time12Or24", "", "isPinSecurityEnabled", "fingerprintSensorStatus", "ringtoneSource", "", "availableLocales", "regionCountry", "defaultLanguage", "timezone", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "c", "m", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "w", "e", "x", "f", "g", "h", TtmlNode.TAG_P, "j", "v", CampaignEx.JSON_KEY_AD_K, "l", C13832nb.f102296q, "o", CampaignEx.JSON_KEY_AD_Q, "s", "r", "t", "Z", "y", "()Z", "u", "Ljava/util/List;", "()Ljava/util/List;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class DeviceStateRawData extends RawData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String adbEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String developmentSettingsEnabled;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String httpProxy;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String transitionAnimationScale;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String windowAnimationScale;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String dataRoamingEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final String accessibilityEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final String defaultInputMethod;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String rttCallingMode;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String touchExplorationEnabled;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final String alarmAlertPath;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final String dateFormat;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final String endButtonBehaviour;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final String fontScale;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    private final String screenOffTimeout;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    private final String textAutoReplaceEnable;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    private final String textAutoPunctuate;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    private final String time12Or24;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    private final boolean isPinSecurityEnabled;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata and from toString */
    private final String fingerprintSensorStatus;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata and from toString */
    private final String ringtoneSource;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata and from toString */
    private final List availableLocales;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata and from toString */
    private final String regionCountry;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata and from toString */
    private final String defaultLanguage;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata and from toString */
    private final String timezone;

    public DeviceStateRawData(String adbEnabled, String developmentSettingsEnabled, String httpProxy, String transitionAnimationScale, String windowAnimationScale, String dataRoamingEnabled, String accessibilityEnabled, String defaultInputMethod, String rttCallingMode, String touchExplorationEnabled, String alarmAlertPath, String dateFormat, String endButtonBehaviour, String fontScale, String screenOffTimeout, String textAutoReplaceEnable, String textAutoPunctuate, String time12Or24, boolean z2, String fingerprintSensorStatus, String ringtoneSource, List availableLocales, String regionCountry, String defaultLanguage, String timezone) {
        Intrinsics.m151744j(adbEnabled, "adbEnabled");
        Intrinsics.m151744j(developmentSettingsEnabled, "developmentSettingsEnabled");
        Intrinsics.m151744j(httpProxy, "httpProxy");
        Intrinsics.m151744j(transitionAnimationScale, "transitionAnimationScale");
        Intrinsics.m151744j(windowAnimationScale, "windowAnimationScale");
        Intrinsics.m151744j(dataRoamingEnabled, "dataRoamingEnabled");
        Intrinsics.m151744j(accessibilityEnabled, "accessibilityEnabled");
        Intrinsics.m151744j(defaultInputMethod, "defaultInputMethod");
        Intrinsics.m151744j(rttCallingMode, "rttCallingMode");
        Intrinsics.m151744j(touchExplorationEnabled, "touchExplorationEnabled");
        Intrinsics.m151744j(alarmAlertPath, "alarmAlertPath");
        Intrinsics.m151744j(dateFormat, "dateFormat");
        Intrinsics.m151744j(endButtonBehaviour, "endButtonBehaviour");
        Intrinsics.m151744j(fontScale, "fontScale");
        Intrinsics.m151744j(screenOffTimeout, "screenOffTimeout");
        Intrinsics.m151744j(textAutoReplaceEnable, "textAutoReplaceEnable");
        Intrinsics.m151744j(textAutoPunctuate, "textAutoPunctuate");
        Intrinsics.m151744j(time12Or24, "time12Or24");
        Intrinsics.m151744j(fingerprintSensorStatus, "fingerprintSensorStatus");
        Intrinsics.m151744j(ringtoneSource, "ringtoneSource");
        Intrinsics.m151744j(availableLocales, "availableLocales");
        Intrinsics.m151744j(regionCountry, "regionCountry");
        Intrinsics.m151744j(defaultLanguage, "defaultLanguage");
        Intrinsics.m151744j(timezone, "timezone");
        this.adbEnabled = adbEnabled;
        this.developmentSettingsEnabled = developmentSettingsEnabled;
        this.httpProxy = httpProxy;
        this.transitionAnimationScale = transitionAnimationScale;
        this.windowAnimationScale = windowAnimationScale;
        this.dataRoamingEnabled = dataRoamingEnabled;
        this.accessibilityEnabled = accessibilityEnabled;
        this.defaultInputMethod = defaultInputMethod;
        this.rttCallingMode = rttCallingMode;
        this.touchExplorationEnabled = touchExplorationEnabled;
        this.alarmAlertPath = alarmAlertPath;
        this.dateFormat = dateFormat;
        this.endButtonBehaviour = endButtonBehaviour;
        this.fontScale = fontScale;
        this.screenOffTimeout = screenOffTimeout;
        this.textAutoReplaceEnable = textAutoReplaceEnable;
        this.textAutoPunctuate = textAutoPunctuate;
        this.time12Or24 = time12Or24;
        this.isPinSecurityEnabled = z2;
        this.fingerprintSensorStatus = fingerprintSensorStatus;
        this.ringtoneSource = ringtoneSource;
        this.availableLocales = availableLocales;
        this.regionCountry = regionCountry;
        this.defaultLanguage = defaultLanguage;
        this.timezone = timezone;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAccessibilityEnabled() {
        return this.accessibilityEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAdbEnabled() {
        return this.adbEnabled;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getAlarmAlertPath() {
        return this.alarmAlertPath;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getAvailableLocales() {
        return this.availableLocales;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDataRoamingEnabled() {
        return this.dataRoamingEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceStateRawData)) {
            return false;
        }
        DeviceStateRawData deviceStateRawData = (DeviceStateRawData) other;
        return Intrinsics.m151739e(this.adbEnabled, deviceStateRawData.adbEnabled) && Intrinsics.m151739e(this.developmentSettingsEnabled, deviceStateRawData.developmentSettingsEnabled) && Intrinsics.m151739e(this.httpProxy, deviceStateRawData.httpProxy) && Intrinsics.m151739e(this.transitionAnimationScale, deviceStateRawData.transitionAnimationScale) && Intrinsics.m151739e(this.windowAnimationScale, deviceStateRawData.windowAnimationScale) && Intrinsics.m151739e(this.dataRoamingEnabled, deviceStateRawData.dataRoamingEnabled) && Intrinsics.m151739e(this.accessibilityEnabled, deviceStateRawData.accessibilityEnabled) && Intrinsics.m151739e(this.defaultInputMethod, deviceStateRawData.defaultInputMethod) && Intrinsics.m151739e(this.rttCallingMode, deviceStateRawData.rttCallingMode) && Intrinsics.m151739e(this.touchExplorationEnabled, deviceStateRawData.touchExplorationEnabled) && Intrinsics.m151739e(this.alarmAlertPath, deviceStateRawData.alarmAlertPath) && Intrinsics.m151739e(this.dateFormat, deviceStateRawData.dateFormat) && Intrinsics.m151739e(this.endButtonBehaviour, deviceStateRawData.endButtonBehaviour) && Intrinsics.m151739e(this.fontScale, deviceStateRawData.fontScale) && Intrinsics.m151739e(this.screenOffTimeout, deviceStateRawData.screenOffTimeout) && Intrinsics.m151739e(this.textAutoReplaceEnable, deviceStateRawData.textAutoReplaceEnable) && Intrinsics.m151739e(this.textAutoPunctuate, deviceStateRawData.textAutoPunctuate) && Intrinsics.m151739e(this.time12Or24, deviceStateRawData.time12Or24) && this.isPinSecurityEnabled == deviceStateRawData.isPinSecurityEnabled && Intrinsics.m151739e(this.fingerprintSensorStatus, deviceStateRawData.fingerprintSensorStatus) && Intrinsics.m151739e(this.ringtoneSource, deviceStateRawData.ringtoneSource) && Intrinsics.m151739e(this.availableLocales, deviceStateRawData.availableLocales) && Intrinsics.m151739e(this.regionCountry, deviceStateRawData.regionCountry) && Intrinsics.m151739e(this.defaultLanguage, deviceStateRawData.defaultLanguage) && Intrinsics.m151739e(this.timezone, deviceStateRawData.timezone);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getDefaultInputMethod() {
        return this.defaultInputMethod;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getDefaultLanguage() {
        return this.defaultLanguage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    /* JADX WARN: Type inference failed for: r1v35, types: [int] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((this.adbEnabled.hashCode() * 31) + this.developmentSettingsEnabled.hashCode()) * 31) + this.httpProxy.hashCode()) * 31) + this.transitionAnimationScale.hashCode()) * 31) + this.windowAnimationScale.hashCode()) * 31) + this.dataRoamingEnabled.hashCode()) * 31) + this.accessibilityEnabled.hashCode()) * 31) + this.defaultInputMethod.hashCode()) * 31) + this.rttCallingMode.hashCode()) * 31) + this.touchExplorationEnabled.hashCode()) * 31) + this.alarmAlertPath.hashCode()) * 31) + this.dateFormat.hashCode()) * 31) + this.endButtonBehaviour.hashCode()) * 31) + this.fontScale.hashCode()) * 31) + this.screenOffTimeout.hashCode()) * 31) + this.textAutoReplaceEnable.hashCode()) * 31) + this.textAutoPunctuate.hashCode()) * 31) + this.time12Or24.hashCode()) * 31;
        boolean z2 = this.isPinSecurityEnabled;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        return ((((((((((((iHashCode + r2) * 31) + this.fingerprintSensorStatus.hashCode()) * 31) + this.ringtoneSource.hashCode()) * 31) + this.availableLocales.hashCode()) * 31) + this.regionCountry.hashCode()) * 31) + this.defaultLanguage.hashCode()) * 31) + this.timezone.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDevelopmentSettingsEnabled() {
        return this.developmentSettingsEnabled;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getEndButtonBehaviour() {
        return this.endButtonBehaviour;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getFingerprintSensorStatus() {
        return this.fingerprintSensorStatus;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getFontScale() {
        return this.fontScale;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getHttpProxy() {
        return this.httpProxy;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getRegionCountry() {
        return this.regionCountry;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getRingtoneSource() {
        return this.ringtoneSource;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getRttCallingMode() {
        return this.rttCallingMode;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getScreenOffTimeout() {
        return this.screenOffTimeout;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getTextAutoPunctuate() {
        return this.textAutoPunctuate;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final String getTextAutoReplaceEnable() {
        return this.textAutoReplaceEnable;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getTime12Or24() {
        return this.time12Or24;
    }

    public String toString() {
        return "DeviceStateRawData(adbEnabled=" + this.adbEnabled + ", developmentSettingsEnabled=" + this.developmentSettingsEnabled + ", httpProxy=" + this.httpProxy + ", transitionAnimationScale=" + this.transitionAnimationScale + ", windowAnimationScale=" + this.windowAnimationScale + ", dataRoamingEnabled=" + this.dataRoamingEnabled + ", accessibilityEnabled=" + this.accessibilityEnabled + ", defaultInputMethod=" + this.defaultInputMethod + ", rttCallingMode=" + this.rttCallingMode + ", touchExplorationEnabled=" + this.touchExplorationEnabled + ", alarmAlertPath=" + this.alarmAlertPath + ", dateFormat=" + this.dateFormat + ", endButtonBehaviour=" + this.endButtonBehaviour + ", fontScale=" + this.fontScale + ", screenOffTimeout=" + this.screenOffTimeout + ", textAutoReplaceEnable=" + this.textAutoReplaceEnable + ", textAutoPunctuate=" + this.textAutoPunctuate + ", time12Or24=" + this.time12Or24 + ", isPinSecurityEnabled=" + this.isPinSecurityEnabled + ", fingerprintSensorStatus=" + this.fingerprintSensorStatus + ", ringtoneSource=" + this.ringtoneSource + ", availableLocales=" + this.availableLocales + ", regionCountry=" + this.regionCountry + ", defaultLanguage=" + this.defaultLanguage + ", timezone=" + this.timezone + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final String getTimezone() {
        return this.timezone;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final String getTouchExplorationEnabled() {
        return this.touchExplorationEnabled;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getTransitionAnimationScale() {
        return this.transitionAnimationScale;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final String getWindowAnimationScale() {
        return this.windowAnimationScale;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final boolean getIsPinSecurityEnabled() {
        return this.isPinSecurityEnabled;
    }
}
