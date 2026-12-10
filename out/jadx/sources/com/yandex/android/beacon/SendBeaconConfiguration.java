package com.yandex.android.beacon;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.annotations.PublicApi;
import java.util.concurrent.Executor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes13.dex */
@PublicApi
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0012\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u000e\u0010\u0015R\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0003\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/android/beacon/SendBeaconConfiguration;", "", "Ljava/util/concurrent/Executor;", "a", "Ljava/util/concurrent/Executor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/concurrent/Executor;", "executor", "Lcom/yandex/android/beacon/SendBeaconRequestExecutor;", "Lcom/yandex/android/beacon/SendBeaconRequestExecutor;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/yandex/android/beacon/SendBeaconRequestExecutor;", "requestExecutor", "Lcom/yandex/android/beacon/SendBeaconWorkerScheduler;", "c", "Lcom/yandex/android/beacon/SendBeaconWorkerScheduler;", "e", "()Lcom/yandex/android/beacon/SendBeaconWorkerScheduler;", "workerScheduler", "Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "()Lcom/yandex/android/beacon/SendBeaconPerWorkerLogger;", "perWorkerLogger", "", "Ljava/lang/String;", "()Ljava/lang/String;", "databaseName", "beacon_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class SendBeaconConfiguration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Executor executor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SendBeaconRequestExecutor requestExecutor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SendBeaconWorkerScheduler workerScheduler;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final SendBeaconPerWorkerLogger perWorkerLogger;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final String databaseName;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDatabaseName() {
        return this.databaseName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Executor getExecutor() {
        return this.executor;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final SendBeaconPerWorkerLogger getPerWorkerLogger() {
        return this.perWorkerLogger;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final SendBeaconRequestExecutor getRequestExecutor() {
        return this.requestExecutor;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final SendBeaconWorkerScheduler getWorkerScheduler() {
        return this.workerScheduler;
    }
}
