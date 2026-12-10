package com.fingerprintjs.android.fingerprint.signal_providers.device_id;

import com.fingerprintjs.android.fingerprint.device_id_providers.AndroidIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_providers.GsfIdProvider;
import com.fingerprintjs.android.fingerprint.device_id_providers.MediaDrmIdProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/device_id/DeviceIdRawData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/fingerprintjs/android/fingerprint/signal_providers/device_id/DeviceIdRawData;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class DeviceIdProvider$rawData$2 extends Lambda implements Function0<DeviceIdRawData> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ AndroidIdProvider f72230g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ GsfIdProvider f72231h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ MediaDrmIdProvider f72232i;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final DeviceIdRawData invoke() {
        return new DeviceIdRawData(this.f72230g.m65861b(), this.f72231h.m65865b(), this.f72232i.m65870b());
    }
}
