package com.fingerprintjs.android.fingerprint.signal_providers.os_build;

import com.fingerprintjs.android.fingerprint.info_providers.CodecInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.DeviceSecurityInfoProvider;
import com.fingerprintjs.android.fingerprint.info_providers.OsBuildInfoProvider;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildRawData;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/fingerprintjs/android/fingerprint/signal_providers/os_build/OsBuildRawData;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class OsBuildSignalGroupProvider$rawData$2 extends Lambda implements Function0<OsBuildRawData> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ OsBuildInfoProvider f72349g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ CodecInfoProvider f72350h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ DeviceSecurityInfoProvider f72351i;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final OsBuildRawData invoke() {
        List listN;
        String strMo66277b = this.f72349g.mo66277b();
        String strMo66278c = this.f72349g.mo66278c();
        String strMo66276a = this.f72349g.mo66276a();
        String strMo66281f = this.f72349g.mo66281f();
        CodecInfoProvider codecInfoProvider = this.f72350h;
        if (codecInfoProvider == null || (listN = codecInfoProvider.mo66216a()) == null) {
            listN = CollectionsKt.m151042n();
        }
        return new OsBuildRawData(strMo66277b, strMo66278c, strMo66276a, strMo66281f, listN, this.f72351i.mo66248b(), this.f72351i.mo66249c());
    }
}
