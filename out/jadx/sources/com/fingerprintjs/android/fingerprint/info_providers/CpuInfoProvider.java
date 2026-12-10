package com.fingerprintjs.android.fingerprint.info_providers;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u001b\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfoProvider;", "", "", "", "a", "()Ljava/util/Map;", "Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/fingerprintjs/android/fingerprint/info_providers/CpuInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "", "c", "()I", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public interface CpuInfoProvider {
    /* JADX INFO: renamed from: a */
    Map mo66224a();

    /* JADX INFO: renamed from: b */
    String mo66225b();

    /* JADX INFO: renamed from: c */
    int mo66226c();

    /* JADX INFO: renamed from: d */
    CpuInfo mo66227d();
}
