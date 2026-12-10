package io.ktor.utils.p391io.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.ByteBufferChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.atomicfu.AtomicInt;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0005\u001a\u00020\u0002H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0019\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"}, m150671d2 = {"Lio/ktor/utils/io/internal/JoiningState;", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteBufferChannel;", "Lio/ktor/utils/io/ByteBufferChannel;", "e", "()Lio/ktor/utils/io/ByteBufferChannel;", "delegatedTo", "", "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "delegateClose", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/Job;", "c", "Lkotlinx/atomicfu/AtomicRef;", "_closeWaitJob", "Lkotlinx/atomicfu/AtomicInt;", "Lkotlinx/atomicfu/AtomicInt;", "closed", "()Lkotlinx/coroutines/Job;", "closeWaitJob", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class JoiningState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ByteBufferChannel delegatedTo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean delegateClose;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef _closeWaitJob;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final AtomicInt closed;

    /* JADX INFO: renamed from: c */
    private final Job m149055c() {
        CompletableJob completableJobM158541b;
        do {
            Job job = (Job) this._closeWaitJob.getValue();
            if (job != null) {
                return job;
            }
            completableJobM158541b = JobKt__JobKt.m158541b(null, 1, null);
        } while (!this._closeWaitJob.m158237a(null, completableJobM158541b));
        if (this.closed.getValue() == 1) {
            Job.DefaultImpls.m158513a(completableJobM158541b, null, 1, null);
        }
        return completableJobM158541b;
    }

    /* JADX INFO: renamed from: a */
    public final Object m149056a(Continuation continuation) {
        Object objMo148636r0;
        return (this.closed.getValue() != 1 && (objMo148636r0 = m149055c().mo148636r0(continuation)) == IntrinsicsKt.m151432f()) ? objMo148636r0 : Unit.f175455a;
    }

    /* JADX INFO: renamed from: b */
    public final void m149057b() {
        this.closed.m158232h(1);
        Job job = (Job) this._closeWaitJob.m158238b(null);
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getDelegateClose() {
        return this.delegateClose;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final ByteBufferChannel getDelegatedTo() {
        return this.delegatedTo;
    }
}
