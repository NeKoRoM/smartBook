package com.fingerprintjs.android.fingerprint.signal_providers.hardware;

import com.fingerprintjs.android.fingerprint.info_providers.BatteryInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.CameraInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.CpuInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.GpuInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.InputDeviceDataSource;
import com.fingerprintjs.android.fingerprint.info_providers.MemInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.SensorDataSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareFingerprintRawData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/fingerprintjs/android/fingerprint/signal_providers/hardware/HardwareFingerprintRawData;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class HardwareSignalGroupProvider$rawData$2 extends Lambda implements Function0<HardwareFingerprintRawData> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ OsBuildInfoProvider f72322g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ MemInfoProvider f72323h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ CpuInfoProvider f72324i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ SensorDataSource f72325j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ InputDeviceDataSource f72326k;

    /* JADX INFO: renamed from: l */
    final /* synthetic */ BatteryInfoProvider f72327l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ CameraInfoProvider f72328m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ GpuInfoProvider f72329n;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final HardwareFingerprintRawData invoke() {
        return new HardwareFingerprintRawData(this.f72322g.mo66279d(), this.f72322g.mo66280e(), this.f72323h.mo66268a(), this.f72323h.mo66269b(), this.f72324i.mo66224a(), this.f72324i.mo66227d(), this.f72325j.mo66294a(), this.f72326k.mo66264a(), this.f72327l.mo66204b(), this.f72327l.mo66203a(), this.f72328m.mo66211a(), this.f72329n.mo66259a(), this.f72324i.mo66225b(), this.f72324i.mo66226c());
    }
}
