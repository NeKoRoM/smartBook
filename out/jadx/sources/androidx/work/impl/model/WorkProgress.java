package androidx.work.impl.model;

import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.room.Entity;
import androidx.work.Data;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Entity
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Landroidx/work/impl/model/WorkProgress;", "", "", "workSpecId", "Landroidx/work/Data;", NotificationCompat.CATEGORY_PROGRESS, "<init>", "(Ljava/lang/String;Landroidx/work/Data;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Landroidx/work/Data;", "()Landroidx/work/Data;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
public final class WorkProgress {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String workSpecId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Data progress;

    public WorkProgress(String workSpecId, Data progress) {
        Intrinsics.m151744j(workSpecId, "workSpecId");
        Intrinsics.m151744j(progress, "progress");
        this.workSpecId = workSpecId;
        this.progress = progress;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Data getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getWorkSpecId() {
        return this.workSpecId;
    }
}
