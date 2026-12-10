package com.fingerprintjs.android.fingerprint;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/DeviceIdResult;", "", "", "deviceId", "gsfId", "androidId", "mediaDrmId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "getAndroidId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class DeviceIdResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String deviceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String gsfId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String androidId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String mediaDrmId;

    public DeviceIdResult(String deviceId, String gsfId, String androidId, String mediaDrmId) {
        Intrinsics.m151744j(deviceId, "deviceId");
        Intrinsics.m151744j(gsfId, "gsfId");
        Intrinsics.m151744j(androidId, "androidId");
        Intrinsics.m151744j(mediaDrmId, "mediaDrmId");
        this.deviceId = deviceId;
        this.gsfId = gsfId;
        this.androidId = androidId;
        this.mediaDrmId = mediaDrmId;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGsfId() {
        return this.gsfId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMediaDrmId() {
        return this.mediaDrmId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceIdResult)) {
            return false;
        }
        DeviceIdResult deviceIdResult = (DeviceIdResult) other;
        return Intrinsics.m151739e(this.deviceId, deviceIdResult.deviceId) && Intrinsics.m151739e(this.gsfId, deviceIdResult.gsfId) && Intrinsics.m151739e(this.androidId, deviceIdResult.androidId) && Intrinsics.m151739e(this.mediaDrmId, deviceIdResult.mediaDrmId);
    }

    public int hashCode() {
        return (((((this.deviceId.hashCode() * 31) + this.gsfId.hashCode()) * 31) + this.androidId.hashCode()) * 31) + this.mediaDrmId.hashCode();
    }

    public String toString() {
        return "DeviceIdResult(deviceId=" + this.deviceId + ", gsfId=" + this.gsfId + ", androidId=" + this.androidId + ", mediaDrmId=" + this.mediaDrmId + ')';
    }
}
