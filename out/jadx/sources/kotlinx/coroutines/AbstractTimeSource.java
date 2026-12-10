package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00060\u0005j\u0002`\u00062\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH&¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH&¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0002H&¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Lkotlinx/coroutines/AbstractTimeSource;", "", "", "a", "()J", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "h", "(Ljava/lang/Runnable;)Ljava/lang/Runnable;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()V", "e", "c", "g", "blocker", "nanos", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/Object;J)V", "Ljava/lang/Thread;", "thread", "f", "(Ljava/lang/Thread;)V", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class AbstractTimeSource {
    /* JADX INFO: renamed from: a */
    public abstract long m158252a();

    /* JADX INFO: renamed from: b */
    public abstract void m158253b(Object blocker, long nanos);

    /* JADX INFO: renamed from: c */
    public abstract void m158254c();

    /* JADX INFO: renamed from: d */
    public abstract void m158255d();

    /* JADX INFO: renamed from: e */
    public abstract void m158256e();

    /* JADX INFO: renamed from: f */
    public abstract void m158257f(Thread thread);

    /* JADX INFO: renamed from: g */
    public abstract void m158258g();

    /* JADX INFO: renamed from: h */
    public abstract Runnable m158259h(Runnable block);
}
