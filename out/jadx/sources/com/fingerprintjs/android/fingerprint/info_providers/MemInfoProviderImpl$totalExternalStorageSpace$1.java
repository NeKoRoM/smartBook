package com.fingerprintjs.android.fingerprint.info_providers;

import android.os.StatFs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/Long;"}, m150672k = 3, m150673mv = {1, 7, 1})
final class MemInfoProviderImpl$totalExternalStorageSpace$1 extends Lambda implements Function0<Long> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ MemInfoProviderImpl f72199g;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Long invoke() {
        StatFs statFs = this.f72199g.externalStorageStats;
        return Long.valueOf(statFs != null ? statFs.getTotalBytes() : 0L);
    }
}
