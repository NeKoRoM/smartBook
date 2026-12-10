package com.fingerprintjs.android.fingerprint.signal_providers.os_build;

import com.fingerprintjs.android.fingerprint.signal_providers.RawData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u0010R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001d\u0010\u0010R)\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000b0\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b\"\u0010!¨\u0006#"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildRawData;", "Lcom/fingerprintjs/android/fingerprint/signal_providers/RawData;", "", "fingerprint", "androidVersion", "sdkVersion", "kernelVersion", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/MediaCodecInfo;", "codecList", "encryptionStatus", "Lkotlin/Pair;", "securityProvidersData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "f", "e", "Ljava/util/List;", "()Ljava/util/List;", "g", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class OsBuildRawData extends RawData {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String fingerprint;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String androidVersion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String sdkVersion;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final String kernelVersion;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final List codecList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String encryptionStatus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final List securityProvidersData;

    public OsBuildRawData(String fingerprint, String androidVersion, String sdkVersion, String kernelVersion, List codecList, String encryptionStatus, List securityProvidersData) {
        Intrinsics.m151744j(fingerprint, "fingerprint");
        Intrinsics.m151744j(androidVersion, "androidVersion");
        Intrinsics.m151744j(sdkVersion, "sdkVersion");
        Intrinsics.m151744j(kernelVersion, "kernelVersion");
        Intrinsics.m151744j(codecList, "codecList");
        Intrinsics.m151744j(encryptionStatus, "encryptionStatus");
        Intrinsics.m151744j(securityProvidersData, "securityProvidersData");
        this.fingerprint = fingerprint;
        this.androidVersion = androidVersion;
        this.sdkVersion = sdkVersion;
        this.kernelVersion = kernelVersion;
        this.codecList = codecList;
        this.encryptionStatus = encryptionStatus;
        this.securityProvidersData = securityProvidersData;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAndroidVersion() {
        return this.androidVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getCodecList() {
        return this.codecList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getEncryptionStatus() {
        return this.encryptionStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFingerprint() {
        return this.fingerprint;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getKernelVersion() {
        return this.kernelVersion;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OsBuildRawData)) {
            return false;
        }
        OsBuildRawData osBuildRawData = (OsBuildRawData) other;
        return Intrinsics.m151739e(this.fingerprint, osBuildRawData.fingerprint) && Intrinsics.m151739e(this.androidVersion, osBuildRawData.androidVersion) && Intrinsics.m151739e(this.sdkVersion, osBuildRawData.sdkVersion) && Intrinsics.m151739e(this.kernelVersion, osBuildRawData.kernelVersion) && Intrinsics.m151739e(this.codecList, osBuildRawData.codecList) && Intrinsics.m151739e(this.encryptionStatus, osBuildRawData.encryptionStatus) && Intrinsics.m151739e(this.securityProvidersData, osBuildRawData.securityProvidersData);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final List getSecurityProvidersData() {
        return this.securityProvidersData;
    }

    public int hashCode() {
        return (((((((((((this.fingerprint.hashCode() * 31) + this.androidVersion.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.kernelVersion.hashCode()) * 31) + this.codecList.hashCode()) * 31) + this.encryptionStatus.hashCode()) * 31) + this.securityProvidersData.hashCode();
    }

    public String toString() {
        return "OsBuildRawData(fingerprint=" + this.fingerprint + ", androidVersion=" + this.androidVersion + ", sdkVersion=" + this.sdkVersion + ", kernelVersion=" + this.kernelVersion + ", codecList=" + this.codecList + ", encryptionStatus=" + this.encryptionStatus + ", securityProvidersData=" + this.securityProvidersData + ')';
    }
}
