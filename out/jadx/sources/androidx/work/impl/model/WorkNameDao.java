package androidx.work.impl.model;

import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Dao
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, m150671d2 = {"Landroidx/work/impl/model/WorkNameDao;", "", "Landroidx/work/impl/model/WorkName;", "workName", "", "a", "(Landroidx/work/impl/model/WorkName;)V", "", "workSpecId", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Ljava/util/List;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface WorkNameDao {
    /* JADX INFO: renamed from: a */
    void mo42329a(WorkName workName);

    /* JADX INFO: renamed from: b */
    List mo42330b(String workSpecId);
}
