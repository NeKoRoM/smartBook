package com.fingerprintjs.android.fingerprint.signal_providers.installed_apps;

import com.fingerprintjs.android.fingerprint.info_providers.PackageManagerDataSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsRawData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/fingerprintjs/android/fingerprint/signal_providers/installed_apps/InstalledAppsRawData;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class InstalledAppsSignalGroupProvider$rawData$2 extends Lambda implements Function0<InstalledAppsRawData> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ PackageManagerDataSource f72334g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final InstalledAppsRawData invoke() {
        return new InstalledAppsRawData(this.f72334g.mo66289a(), this.f72334g.mo66290b());
    }
}
