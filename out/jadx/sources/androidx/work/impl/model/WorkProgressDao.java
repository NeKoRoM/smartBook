package androidx.work.impl.model;

import androidx.annotation.RestrictTo;
import androidx.core.app.NotificationCompat;
import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, m150671d2 = {"Landroidx/work/impl/model/WorkProgressDao;", "", "Landroidx/work/impl/model/WorkProgress;", NotificationCompat.CATEGORY_PROGRESS, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/work/impl/model/WorkProgress;)V", "", "workSpecId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)V", "c", "()V", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
public interface WorkProgressDao {
    /* JADX INFO: renamed from: b */
    void mo42335b(String workSpecId);

    /* JADX INFO: renamed from: c */
    void mo42336c();

    /* JADX INFO: renamed from: d */
    void mo42337d(WorkProgress progress);
}
