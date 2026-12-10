package com.fingerprintjs.android.fingerprint.signal_providers.hardware;

import com.fingerprintjs.android.fingerprint.info_providers.CpuInfo;
import com.fingerprintjs.android.fingerprint.signal_providers.RawData;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p012b.AbstractC3742q;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0001?B\u0095\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b(\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b.\u0010,R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b&\u00107\u001a\u0004\b8\u00109R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\f8\u0006¢\u0006\f\n\u0004\b(\u00107\u001a\u0004\b:\u00109R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010%\u001a\u0004\b)\u0010\u001cR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u0010%\u001a\u0004\b'\u0010\u001cR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\f8\u0006¢\u0006\f\n\u0004\b.\u00107\u001a\u0004\b-\u00109R\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b3\u0010\u001cR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010%\u001a\u0004\b$\u0010\u001cR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b/\u0010\u001e¨\u0006@"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareFingerprintRawData;", "Lcom/fingerprintjs/android/fingerprint/signal_providers/RawData;", "", "manufacturerName", "modelName", "", "totalRAM", "totalInternalStorageSpace", "", "procCpuInfo", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "procCpuInfoV2", "", "Lcom/fingerprintjs/android/fingerprint/info_providers/SensorData;", "sensors", "Lcom/fingerprintjs/android/fingerprint/info_providers/InputDeviceData;", "inputDevices", "batteryHealth", "batteryFullCapacity", "Lcom/fingerprintjs/android/fingerprint/info_providers/CameraInfo;", "cameraList", "glesVersion", "abiType", "", "coresCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/util/Map;Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "h", "c", "J", "l", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_K, "e", "Ljava/util/Map;", "i", "()Ljava/util/Map;", "f", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "getProcCpuInfoV2", "()Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "Ljava/util/List;", "j", "()Ljava/util/List;", "getInputDevices", "m", C13832nb.f102296q, "I", "o", "Companion", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class HardwareFingerprintRawData extends RawData {

    /* JADX INFO: renamed from: o */
    private static final Companion f72293o = new Companion(null);

    /* JADX INFO: renamed from: p */
    private static final Set f72294p = SetsKt.m151241d("processor");

    /* JADX INFO: renamed from: q */
    private static final Set f72295q = SetsKt.m151246i("bogomips", "cpu mhz");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String manufacturerName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String modelName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long totalRAM;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long totalInternalStorageSpace;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final Map procCpuInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final CpuInfo procCpuInfoV2;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final List sensors;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private final List inputDevices;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final String batteryHealth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    private final String batteryFullCapacity;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final List cameraList;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final String glesVersion;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    private final String abiType;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    private final int coresCount;

    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareFingerprintRawData$Companion;", "", "()V", "CPUINFO_IGNORED_COMMON_PROPS", "", "", "CPUINFO_IGNORED_PER_PROC_PROPS", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public HardwareFingerprintRawData(String manufacturerName, String modelName, long j3, long j4, Map procCpuInfo, CpuInfo procCpuInfoV2, List sensors, List inputDevices, String batteryHealth, String batteryFullCapacity, List cameraList, String glesVersion, String abiType, int i3) {
        Intrinsics.m151744j(manufacturerName, "manufacturerName");
        Intrinsics.m151744j(modelName, "modelName");
        Intrinsics.m151744j(procCpuInfo, "procCpuInfo");
        Intrinsics.m151744j(procCpuInfoV2, "procCpuInfoV2");
        Intrinsics.m151744j(sensors, "sensors");
        Intrinsics.m151744j(inputDevices, "inputDevices");
        Intrinsics.m151744j(batteryHealth, "batteryHealth");
        Intrinsics.m151744j(batteryFullCapacity, "batteryFullCapacity");
        Intrinsics.m151744j(cameraList, "cameraList");
        Intrinsics.m151744j(glesVersion, "glesVersion");
        Intrinsics.m151744j(abiType, "abiType");
        this.manufacturerName = manufacturerName;
        this.modelName = modelName;
        this.totalRAM = j3;
        this.totalInternalStorageSpace = j4;
        this.procCpuInfo = procCpuInfo;
        this.procCpuInfoV2 = procCpuInfoV2;
        this.sensors = sensors;
        this.inputDevices = inputDevices;
        this.batteryHealth = batteryHealth;
        this.batteryFullCapacity = batteryFullCapacity;
        this.cameraList = cameraList;
        this.glesVersion = glesVersion;
        this.abiType = abiType;
        this.coresCount = i3;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAbiType() {
        return this.abiType;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBatteryFullCapacity() {
        return this.batteryFullCapacity;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBatteryHealth() {
        return this.batteryHealth;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final List getCameraList() {
        return this.cameraList;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getCoresCount() {
        return this.coresCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HardwareFingerprintRawData)) {
            return false;
        }
        HardwareFingerprintRawData hardwareFingerprintRawData = (HardwareFingerprintRawData) other;
        return Intrinsics.m151739e(this.manufacturerName, hardwareFingerprintRawData.manufacturerName) && Intrinsics.m151739e(this.modelName, hardwareFingerprintRawData.modelName) && this.totalRAM == hardwareFingerprintRawData.totalRAM && this.totalInternalStorageSpace == hardwareFingerprintRawData.totalInternalStorageSpace && Intrinsics.m151739e(this.procCpuInfo, hardwareFingerprintRawData.procCpuInfo) && Intrinsics.m151739e(this.procCpuInfoV2, hardwareFingerprintRawData.procCpuInfoV2) && Intrinsics.m151739e(this.sensors, hardwareFingerprintRawData.sensors) && Intrinsics.m151739e(this.inputDevices, hardwareFingerprintRawData.inputDevices) && Intrinsics.m151739e(this.batteryHealth, hardwareFingerprintRawData.batteryHealth) && Intrinsics.m151739e(this.batteryFullCapacity, hardwareFingerprintRawData.batteryFullCapacity) && Intrinsics.m151739e(this.cameraList, hardwareFingerprintRawData.cameraList) && Intrinsics.m151739e(this.glesVersion, hardwareFingerprintRawData.glesVersion) && Intrinsics.m151739e(this.abiType, hardwareFingerprintRawData.abiType) && this.coresCount == hardwareFingerprintRawData.coresCount;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getGlesVersion() {
        return this.glesVersion;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getManufacturerName() {
        return this.manufacturerName;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getModelName() {
        return this.modelName;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.manufacturerName.hashCode() * 31) + this.modelName.hashCode()) * 31) + AbstractC3742q.m42684a(this.totalRAM)) * 31) + AbstractC3742q.m42684a(this.totalInternalStorageSpace)) * 31) + this.procCpuInfo.hashCode()) * 31) + this.procCpuInfoV2.hashCode()) * 31) + this.sensors.hashCode()) * 31) + this.inputDevices.hashCode()) * 31) + this.batteryHealth.hashCode()) * 31) + this.batteryFullCapacity.hashCode()) * 31) + this.cameraList.hashCode()) * 31) + this.glesVersion.hashCode()) * 31) + this.abiType.hashCode()) * 31) + this.coresCount;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Map getProcCpuInfo() {
        return this.procCpuInfo;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final List getSensors() {
        return this.sensors;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final long getTotalInternalStorageSpace() {
        return this.totalInternalStorageSpace;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final long getTotalRAM() {
        return this.totalRAM;
    }

    public String toString() {
        return "HardwareFingerprintRawData(manufacturerName=" + this.manufacturerName + ", modelName=" + this.modelName + ", totalRAM=" + this.totalRAM + ", totalInternalStorageSpace=" + this.totalInternalStorageSpace + ", procCpuInfo=" + this.procCpuInfo + ", procCpuInfoV2=" + this.procCpuInfoV2 + ", sensors=" + this.sensors + ", inputDevices=" + this.inputDevices + ", batteryHealth=" + this.batteryHealth + ", batteryFullCapacity=" + this.batteryFullCapacity + ", cameraList=" + this.cameraList + ", glesVersion=" + this.glesVersion + ", abiType=" + this.abiType + ", coresCount=" + this.coresCount + ')';
    }
}
