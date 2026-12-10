package androidx.work.impl.model;

import androidx.room.Dao;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Dao
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0003"}, m150671d2 = {"Landroidx/work/impl/model/SystemIdInfoDao;", "", "Landroidx/work/impl/model/SystemIdInfo;", "systemIdInfo", "", "c", "(Landroidx/work/impl/model/SystemIdInfo;)V", "", "workSpecId", "", "generation", "a", "(Ljava/lang/String;I)Landroidx/work/impl/model/SystemIdInfo;", "Landroidx/work/impl/model/WorkGenerationalId;", "id", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/model/SystemIdInfo;", "f", "(Ljava/lang/String;I)V", "g", "(Ljava/lang/String;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/work/impl/model/WorkGenerationalId;)V", "", "e", "()Ljava/util/List;", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public interface SystemIdInfoDao {

    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static SystemIdInfo m42320a(SystemIdInfoDao systemIdInfoDao, WorkGenerationalId id) {
            Intrinsics.m151744j(id, "id");
            return AbstractC3689a.m42427a(systemIdInfoDao, id);
        }

        /* JADX INFO: renamed from: b */
        public static void m42321b(SystemIdInfoDao systemIdInfoDao, WorkGenerationalId id) {
            Intrinsics.m151744j(id, "id");
            AbstractC3689a.m42428b(systemIdInfoDao, id);
        }
    }

    /* JADX INFO: renamed from: a */
    SystemIdInfo mo42313a(String workSpecId, int generation);

    /* JADX INFO: renamed from: b */
    void mo42314b(WorkGenerationalId id);

    /* JADX INFO: renamed from: c */
    void mo42315c(SystemIdInfo systemIdInfo);

    /* JADX INFO: renamed from: d */
    SystemIdInfo mo42316d(WorkGenerationalId id);

    /* JADX INFO: renamed from: e */
    List mo42317e();

    /* JADX INFO: renamed from: f */
    void mo42318f(String workSpecId, int generation);

    /* JADX INFO: renamed from: g */
    void mo42319g(String workSpecId);
}
