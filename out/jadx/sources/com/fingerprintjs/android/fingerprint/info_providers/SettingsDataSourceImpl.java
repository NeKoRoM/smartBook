package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.ContentResolver;
import android.os.Build;
import android.provider.Settings;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\rJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\rJ\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001f¨\u0006 "}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSourceImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/SettingsDataSource;", "Landroid/content/ContentResolver;", "contentResolver", "<init>", "(Landroid/content/ContentResolver;)V", "", C14170v8.h.f104159W, "t", "(Ljava/lang/String;)Ljava/lang/String;", "u", "v", C13832nb.f102296q, "()Ljava/lang/String;", "m", "l", "h", CampaignEx.JSON_KEY_AD_Q, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "g", "f", "o", "e", TtmlNode.TAG_P, "a", CampaignEx.JSON_KEY_AD_K, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "j", "i", "r", "Landroid/content/ContentResolver;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class SettingsDataSourceImpl implements SettingsDataSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ContentResolver contentResolver;

    public SettingsDataSourceImpl(ContentResolver contentResolver) {
        Intrinsics.m151744j(contentResolver, "contentResolver");
        this.contentResolver = contentResolver;
    }

    /* JADX INFO: renamed from: t */
    private final String m66315t(final String key) {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractGlobalSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String string = Settings.Global.getString(this.f72217g.contentResolver, key);
                Intrinsics.m151743i(string, "getString(contentResolver, key)");
                return string;
            }
        }, "");
    }

    /* JADX INFO: renamed from: u */
    private final String m66316u(final String key) {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractSecureSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String string = Settings.Secure.getString(this.f72219g.contentResolver, key);
                Intrinsics.m151743i(string, "getString(contentResolver, key)");
                return string;
            }
        }, "");
    }

    /* JADX INFO: renamed from: v */
    private final String m66317v(final String key) {
        return (String) ExceptionSafeExecutorKt.m66378a(new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractSystemSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                String string = Settings.System.getString(this.f72221g.contentResolver, key);
                Intrinsics.m151743i(string, "getString(contentResolver, key)");
                return string;
            }
        }, "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: a */
    public String mo66296a() {
        return m66317v("date_format");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: b */
    public String mo66297b() {
        return m66317v("font_scale");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: c */
    public String mo66298c() {
        return m66317v("screen_off_timeout");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: d */
    public String mo66299d() {
        return m66315t("data_roaming");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: e */
    public String mo66300e() {
        return m66316u("touch_exploration_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: f */
    public String mo66301f() {
        return m66316u("default_input_method");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: g */
    public String mo66302g() {
        return m66316u("accessibility_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: h */
    public String mo66303h() {
        return m66315t("transition_animation_scale");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: i */
    public String mo66304i() {
        return m66317v("auto_punctuate");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: j */
    public String mo66305j() {
        return m66317v("auto_replace");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: k */
    public String mo66306k() {
        return m66317v("end_button_behavior");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: l */
    public String mo66307l() {
        return m66315t("http_proxy");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: m */
    public String mo66308m() {
        return m66315t("development_settings_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: n */
    public String mo66309n() {
        return m66315t("adb_enabled");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: o */
    public String mo66310o() {
        return Build.VERSION.SDK_INT >= 28 ? m66316u("rtt_calling_mode") : "";
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: p */
    public String mo66311p() {
        return m66317v("alarm_alert");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: q */
    public String mo66312q() {
        return m66315t("window_animation_scale");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource
    /* JADX INFO: renamed from: r */
    public String mo66313r() {
        return m66317v("time_12_24");
    }
}
