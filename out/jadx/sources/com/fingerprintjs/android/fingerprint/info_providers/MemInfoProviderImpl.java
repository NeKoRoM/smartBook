package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.ActivityManager;
import android.os.StatFs;
import com.fingerprintjs.android.fingerprint.tools.ExceptionSafeExecutorKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProviderImpl;", "Lcom/fingerprintjs/android/fingerprint/info_providers/MemInfoProvider;", "Landroid/app/ActivityManager;", "activityManager", "Landroid/os/StatFs;", "internalStorageStats", "externalStorageStats", "<init>", "(Landroid/app/ActivityManager;Landroid/os/StatFs;Landroid/os/StatFs;)V", "", "a", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/app/ActivityManager;", "Landroid/os/StatFs;", "c", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MemInfoProviderImpl implements MemInfoProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ActivityManager activityManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final StatFs internalStorageStats;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final StatFs externalStorageStats;

    public MemInfoProviderImpl(ActivityManager activityManager, StatFs internalStorageStats, StatFs statFs) {
        Intrinsics.m151744j(activityManager, "activityManager");
        Intrinsics.m151744j(internalStorageStats, "internalStorageStats");
        this.activityManager = activityManager;
        this.internalStorageStats = internalStorageStats;
        this.externalStorageStats = statFs;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.MemInfoProvider
    /* JADX INFO: renamed from: a */
    public long mo66268a() {
        return ((Number) ExceptionSafeExecutorKt.m66378a(new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalRAM$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Long invoke() {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                this.f72201g.activityManager.getMemoryInfo(memoryInfo);
                return Long.valueOf(memoryInfo.totalMem);
            }
        }, 0L)).longValue();
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.MemInfoProvider
    /* JADX INFO: renamed from: b */
    public long mo66269b() {
        return ((Number) ExceptionSafeExecutorKt.m66378a(new Function0<Long>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.MemInfoProviderImpl$totalInternalStorageSpace$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Long invoke() {
                return Long.valueOf(this.f72200g.internalStorageStats.getTotalBytes());
            }
        }, 0L)).longValue();
    }
}
