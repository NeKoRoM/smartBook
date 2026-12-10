package com.fingerprintjs.android.fingerprint.device_id_signals;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\b\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/device_id_signals/MediaDrmIdSignal;", "Lcom/fingerprintjs/android/fingerprint/device_id_signals/DeviceIdSignal;", "", "value", "<init>", "(Ljava/lang/String;)V", "a", "()Ljava/lang/String;", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MediaDrmIdSignal extends DeviceIdSignal<String> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDrmIdSignal(String value) {
        super(null);
        Intrinsics.m151744j(value, "value");
        this.value = value;
    }

    @Override // com.fingerprintjs.android.fingerprint.device_id_signals.DeviceIdSignal
    /* JADX INFO: renamed from: a */
    public String mo65875a() {
        return getValue();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public String getValue() {
        return this.value;
    }
}
