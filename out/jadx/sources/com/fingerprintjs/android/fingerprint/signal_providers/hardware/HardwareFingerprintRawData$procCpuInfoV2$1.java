package com.fingerprintjs.android.fingerprint.signal_providers.hardware;

import com.fingerprintjs.android.fingerprint.info_providers.CpuInfo;
import com.fingerprintjs.android.fingerprint.signal_providers.IdentificationSignal;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"com/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareFingerprintRawData$procCpuInfoV2$1", "Lcom/fingerprintjs/android/fingerprint/signal_providers/IdentificationSignal;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", "", "toString", "()Ljava/lang/String;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HardwareFingerprintRawData$procCpuInfoV2$1 extends IdentificationSignal<CpuInfo> {
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(((CpuInfo) getValue()).getCommonInfo());
        sb.append(((CpuInfo) getValue()).getPerProcessorInfo());
        return sb.toString();
    }
}
