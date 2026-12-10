package com.russhwolf.settings;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/russhwolf/settings/StringDelegate;", "Lcom/russhwolf/settings/OptionalKeyDelegate;", "", C14170v8.h.f104159W, "c", "(Ljava/lang/String;)Ljava/lang/String;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/russhwolf/settings/Settings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/russhwolf/settings/Settings;", "settings", "Ljava/lang/String;", "defaultValue", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class StringDelegate extends OptionalKeyDelegate<String> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Settings settings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String defaultValue;

    @Override // com.russhwolf.settings.OptionalKeyDelegate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String mo119352a(String key) {
        Intrinsics.m151744j(key, "key");
        return this.settings.getString(key, this.defaultValue);
    }

    @Override // com.russhwolf.settings.OptionalKeyDelegate
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo119353b(String key, String value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        this.settings.putString(key, value);
    }
}
