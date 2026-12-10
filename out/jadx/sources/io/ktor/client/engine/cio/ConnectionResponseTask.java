package io.ktor.client.engine.cio;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.util.date.GMTDate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m150671d2 = {"Lio/ktor/client/engine/cio/ConnectionResponseTask;", "", "Lio/ktor/util/date/GMTDate;", "requestTime", "Lio/ktor/client/engine/cio/RequestTask;", "task", "<init>", "(Lio/ktor/util/date/GMTDate;Lio/ktor/client/engine/cio/RequestTask;)V", "a", "()Lio/ktor/util/date/GMTDate;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lio/ktor/client/engine/cio/RequestTask;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lio/ktor/util/date/GMTDate;", "getRequestTime", "Lio/ktor/client/engine/cio/RequestTask;", "getTask", "ktor-client-cio"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final /* data */ class ConnectionResponseTask {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final GMTDate requestTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final RequestTask task;

    public ConnectionResponseTask(GMTDate requestTime, RequestTask task) {
        Intrinsics.m151744j(requestTime, "requestTime");
        Intrinsics.m151744j(task, "task");
        this.requestTime = requestTime;
        this.task = task;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final GMTDate getRequestTime() {
        return this.requestTime;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final RequestTask getTask() {
        return this.task;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectionResponseTask)) {
            return false;
        }
        ConnectionResponseTask connectionResponseTask = (ConnectionResponseTask) other;
        return Intrinsics.m151739e(this.requestTime, connectionResponseTask.requestTime) && Intrinsics.m151739e(this.task, connectionResponseTask.task);
    }

    public int hashCode() {
        return (this.requestTime.hashCode() * 31) + this.task.hashCode();
    }

    public String toString() {
        return "ConnectionResponseTask(requestTime=" + this.requestTime + ", task=" + this.task + ')';
    }
}
