package kotlinx.coroutines;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\n\b\u0011\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u00078\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\tR\u0014\u0010\u0014\u001a\u00020\u00078PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\t¨\u0006\u0015"}, m150671d2 = {"Lkotlinx/coroutines/JobImpl;", "Lkotlinx/coroutines/JobSupport;", "Lkotlinx/coroutines/CompletableJob;", "Lkotlinx/coroutines/Job;", "parent", "<init>", "(Lkotlinx/coroutines/Job;)V", "", "y1", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "exception", "e", "(Ljava/lang/Throwable;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "H0", "handlesException", "J0", "onCancelComplete", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@PublishedApi
public class JobImpl extends JobSupport implements CompletableJob {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final boolean handlesException;

    public JobImpl(Job job) {
        super(true);
        m158602S0(job);
        this.handlesException = m158520y1();
    }

    /* JADX INFO: renamed from: y1 */
    private final boolean m158520y1() {
        JobSupport jobSupportM158557t;
        ChildHandle childHandleM158599M0 = m158599M0();
        ChildHandleNode childHandleNode = childHandleM158599M0 instanceof ChildHandleNode ? (ChildHandleNode) childHandleM158599M0 : null;
        if (childHandleNode != null && (jobSupportM158557t = childHandleNode.m158557t()) != null) {
            while (!jobSupportM158557t.getHandlesException()) {
                ChildHandle childHandleM158599M1 = jobSupportM158557t.m158599M0();
                ChildHandleNode childHandleNode2 = childHandleM158599M1 instanceof ChildHandleNode ? (ChildHandleNode) childHandleM158599M1 : null;
                if (childHandleNode2 == null || (jobSupportM158557t = childHandleNode2.m158557t()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: H0, reason: from getter */
    public boolean getHandlesException() {
        return this.handlesException;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: J0 */
    public boolean mo158356J0() {
        return true;
    }

    @Override // kotlinx.coroutines.CompletableJob
    /* JADX INFO: renamed from: b */
    public boolean mo158363b() {
        return m158604Y0(Unit.f175455a);
    }

    @Override // kotlinx.coroutines.CompletableJob
    /* JADX INFO: renamed from: e */
    public boolean mo158364e(Throwable exception) {
        return m158604Y0(new CompletedExceptionally(exception, false, 2, null));
    }
}
