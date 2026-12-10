package com.russhwolf.settings;

import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u0001J3\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\r\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u000f\u0010\u0010J3\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00112\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00142\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00172\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u001c\u0010\u001bJ-\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u001d\u0010\u001bJ-\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u001e\u0010\u001bJ-\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b\u001f\u0010\u001bJ-\u0010 \u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0017\u0012\u0004\u0012\u00020\u00070\u0006H&¢\u0006\u0004\b \u0010\u001b¨\u0006!"}, m150671d2 = {"Lcom/russhwolf/settings/ObservableSettings;", "Lcom/russhwolf/settings/Settings;", "", C14170v8.h.f104159W, "", "defaultValue", "Lkotlin/Function1;", "", "callback", "Lcom/russhwolf/settings/SettingsListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;JLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "i", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", "j", "(Ljava/lang/String;FLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", "t", "(Ljava/lang/String;DLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", "", "r", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", CampaignEx.JSON_KEY_AD_Q, "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/russhwolf/settings/SettingsListener;", TtmlNode.TAG_P, C13832nb.f102296q, "s", "h", "u", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ObservableSettings extends Settings {
    /* JADX INFO: renamed from: d */
    SettingsListener mo119376d(String key, int defaultValue, Function1 callback);

    /* JADX INFO: renamed from: h */
    SettingsListener mo119377h(String key, Function1 callback);

    /* JADX INFO: renamed from: i */
    SettingsListener mo119378i(String key, String defaultValue, Function1 callback);

    /* JADX INFO: renamed from: j */
    SettingsListener mo119379j(String key, float defaultValue, Function1 callback);

    /* JADX INFO: renamed from: k */
    SettingsListener mo119380k(String key, long defaultValue, Function1 callback);

    /* JADX INFO: renamed from: n */
    SettingsListener mo119381n(String key, Function1 callback);

    /* JADX INFO: renamed from: p */
    SettingsListener mo119382p(String key, Function1 callback);

    /* JADX INFO: renamed from: q */
    SettingsListener mo119383q(String key, Function1 callback);

    /* JADX INFO: renamed from: r */
    SettingsListener mo119384r(String key, boolean defaultValue, Function1 callback);

    /* JADX INFO: renamed from: s */
    SettingsListener mo119385s(String key, Function1 callback);

    /* JADX INFO: renamed from: t */
    SettingsListener mo119386t(String key, double defaultValue, Function1 callback);

    /* JADX INFO: renamed from: u */
    SettingsListener mo119387u(String key, Function1 callback);
}
