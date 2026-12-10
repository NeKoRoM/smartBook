package com.fingerprintjs.android.fingerprint.info_providers;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfo;", "", "", "cameraName", "cameraType", "cameraOrientation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class CameraInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String cameraName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String cameraType;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String cameraOrientation;

    public CameraInfo(String cameraName, String cameraType, String cameraOrientation) {
        Intrinsics.m151744j(cameraName, "cameraName");
        Intrinsics.m151744j(cameraType, "cameraType");
        Intrinsics.m151744j(cameraOrientation, "cameraOrientation");
        this.cameraName = cameraName;
        this.cameraType = cameraType;
        this.cameraOrientation = cameraOrientation;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCameraName() {
        return this.cameraName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCameraOrientation() {
        return this.cameraOrientation;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCameraType() {
        return this.cameraType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameraInfo)) {
            return false;
        }
        CameraInfo cameraInfo = (CameraInfo) other;
        return Intrinsics.m151739e(this.cameraName, cameraInfo.cameraName) && Intrinsics.m151739e(this.cameraType, cameraInfo.cameraType) && Intrinsics.m151739e(this.cameraOrientation, cameraInfo.cameraOrientation);
    }

    public int hashCode() {
        return (((this.cameraName.hashCode() * 31) + this.cameraType.hashCode()) * 31) + this.cameraOrientation.hashCode();
    }

    public String toString() {
        return "CameraInfo(cameraName=" + this.cameraName + ", cameraType=" + this.cameraType + ", cameraOrientation=" + this.cameraOrientation + ')';
    }
}
