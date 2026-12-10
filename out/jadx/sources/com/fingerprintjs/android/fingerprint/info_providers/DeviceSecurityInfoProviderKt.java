package com.fingerprintjs.android.fingerprint.info_providers;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"", "status", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Integer;)Ljava/lang/String;", "fingerprint_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DeviceSecurityInfoProviderKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final String m66254b(Integer num) {
        if (num != null && num.intValue() == 0) {
            return "unsupported";
        }
        if (num != null && num.intValue() == 1) {
            return "inactive";
        }
        if (num != null && num.intValue() == 2) {
            return "activating";
        }
        if (num != null && num.intValue() == 3) {
            return AppMeasurementSdk.ConditionalUserProperty.ACTIVE;
        }
        return (num != null && num.intValue() == 5) ? "active_per_user" : "";
    }
}
