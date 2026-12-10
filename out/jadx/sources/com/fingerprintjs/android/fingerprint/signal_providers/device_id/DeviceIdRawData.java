package com.fingerprintjs.android.fingerprint.signal_providers.device_id;

import com.fingerprintjs.android.fingerprint.signal_providers.RawData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t¨\u0006\f"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/device_id/DeviceIdRawData;", "Lcom/fingerprintjs/android/fingerprint/signal_providers/RawData;", "", "androidId", "gsfId", "mediaDrmId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class DeviceIdRawData extends RawData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String androidId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String gsfId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String mediaDrmId;

    public DeviceIdRawData(String androidId, String str, String str2) {
        Intrinsics.m151744j(androidId, "androidId");
        this.androidId = androidId;
        this.gsfId = str;
        this.mediaDrmId = str2;
    }
}
