package com.fingerprintjs.android.fingerprint.signal_providers.hardware;

import com.fingerprintjs.android.fingerprint.signal_providers.IdentificationSignal;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"com/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareFingerprintRawData$procCpuInfo$1", "Lcom/fingerprintjs/android/fingerprint/signal_providers/IdentificationSignal;", "", "", "toString", "()Ljava/lang/String;", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class HardwareFingerprintRawData$procCpuInfo$1 extends IdentificationSignal<Map<String, ? extends String>> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ HardwareFingerprintRawData f72318b;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : this.f72318b.getProcCpuInfo().entrySet()) {
            sb.append((String) entry.getKey());
            sb.append((String) entry.getValue());
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }
}
