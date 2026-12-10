package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"kotlinx/coroutines/JobKt__FutureKt", "kotlinx/coroutines/JobKt__JobKt"}, m150672k = 4, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class JobKt {
    /* JADX INFO: renamed from: a */
    public static final CompletableJob m158522a(Job job) {
        return JobKt__JobKt.m158540a(job);
    }

    /* JADX INFO: renamed from: c */
    public static final void m158524c(CoroutineContext coroutineContext, CancellationException cancellationException) {
        JobKt__JobKt.m158542c(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: d */
    public static final void m158525d(Job job, String str, Throwable th) {
        JobKt__JobKt.m158543d(job, str, th);
    }

    /* JADX INFO: renamed from: g */
    public static final Object m158528g(Job job, Continuation continuation) {
        return JobKt__JobKt.m158546g(job, continuation);
    }

    /* JADX INFO: renamed from: h */
    public static final void m158529h(CoroutineContext coroutineContext, CancellationException cancellationException) {
        JobKt__JobKt.m158547h(coroutineContext, cancellationException);
    }

    /* JADX INFO: renamed from: j */
    public static final void m158531j(CancellableContinuation cancellableContinuation, Future future) {
        JobKt__FutureKt.m158539a(cancellableContinuation, future);
    }

    /* JADX INFO: renamed from: k */
    public static final DisposableHandle m158532k(Job job, DisposableHandle disposableHandle) {
        return JobKt__JobKt.m158549j(job, disposableHandle);
    }

    /* JADX INFO: renamed from: l */
    public static final void m158533l(CoroutineContext coroutineContext) {
        JobKt__JobKt.m158550k(coroutineContext);
    }

    /* JADX INFO: renamed from: m */
    public static final void m158534m(Job job) {
        JobKt__JobKt.m158551l(job);
    }

    /* JADX INFO: renamed from: n */
    public static final Job m158535n(CoroutineContext coroutineContext) {
        return JobKt__JobKt.m158552m(coroutineContext);
    }

    /* JADX INFO: renamed from: o */
    public static final DisposableHandle m158536o(Job job, boolean z2, JobNode jobNode) {
        return JobKt__JobKt.m158553n(job, z2, jobNode);
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m158538q(CoroutineContext coroutineContext) {
        return JobKt__JobKt.m158555p(coroutineContext);
    }
}
