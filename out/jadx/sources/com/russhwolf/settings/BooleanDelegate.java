package com.russhwolf.settings;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/russhwolf/settings/BooleanDelegate;", "Lcom/russhwolf/settings/OptionalKeyDelegate;", "", "", C14170v8.h.f104159W, "c", "(Ljava/lang/String;)Ljava/lang/Boolean;", "value", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;Z)V", "Lcom/russhwolf/settings/Settings;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/russhwolf/settings/Settings;", "settings", "Z", "defaultValue", "multiplatform-settings_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
final class BooleanDelegate extends OptionalKeyDelegate<Boolean> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Settings settings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean defaultValue;

    @Override // com.russhwolf.settings.OptionalKeyDelegate
    /* JADX INFO: renamed from: b */
    public /* bridge */ /* synthetic */ void mo119353b(String str, Object obj) {
        m119355d(str, ((Boolean) obj).booleanValue());
    }

    @Override // com.russhwolf.settings.OptionalKeyDelegate
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean mo119352a(String key) {
        Intrinsics.m151744j(key, "key");
        return Boolean.valueOf(this.settings.getBoolean(key, this.defaultValue));
    }

    /* JADX INFO: renamed from: d */
    public void m119355d(String key, boolean value) {
        Intrinsics.m151744j(key, "key");
        this.settings.putBoolean(key, value);
    }
}
