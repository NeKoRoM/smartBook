package com.fingerprintjs.android.fingerprint.signal_providers.device_state;

import com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.FingerprintSensorInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSource;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/device_state/DeviceStateRawData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/fingerprintjs/android/fingerprint/signal_providers/device_state/DeviceStateRawData;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class DeviceStateSignalGroupProvider$rawData$2 extends Lambda implements Function0<DeviceStateRawData> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ SettingsDataSource f72289g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ DeviceSecurityInfoProvider f72290h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ FingerprintSensorInfoProvider f72291i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ DevicePersonalizationInfoProvider f72292j;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DeviceStateRawData invoke() {
        return new DeviceStateRawData(this.f72289g.mo66309n(), this.f72289g.mo66308m(), this.f72289g.mo66307l(), this.f72289g.mo66303h(), this.f72289g.mo66312q(), this.f72289g.mo66299d(), this.f72289g.mo66302g(), this.f72289g.mo66301f(), this.f72289g.mo66310o(), this.f72289g.mo66300e(), this.f72289g.mo66311p(), this.f72289g.mo66296a(), this.f72289g.mo66306k(), this.f72289g.mo66297b(), this.f72289g.mo66298c(), this.f72289g.mo66305j(), this.f72289g.mo66304i(), this.f72289g.mo66313r(), this.f72290h.mo66247a(), this.f72291i.getStatus().getStringDescription(), this.f72292j.mo66236a(), ArraysKt.m151013y1(this.f72292j.mo66237b()), this.f72292j.mo66238c(), this.f72292j.mo66239d(), this.f72292j.timezone());
    }
}
