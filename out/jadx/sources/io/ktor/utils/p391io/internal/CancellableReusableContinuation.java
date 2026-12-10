package io.ktor.utils.p391io.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.atomicfu.AtomicFU;
import kotlinx.atomicfu.AtomicRef;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001(B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0010\u0010\f\u001a\f0\u000bR\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001c\u001a\u00020\u00012\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ \u0010 \u001a\u00020\b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH\u0016ø\u0001\u0000¢\u0006\u0004\b \u0010\u0017R\u001c\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010%\u001a\u0014\u0012\u0010\u0012\u000e\u0018\u00010\u000bR\b\u0012\u0004\u0012\u00028\u00000\u00000!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, m150671d2 = {"Lio/ktor/utils/io/internal/CancellableReusableContinuation;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/coroutines/Continuation;", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "g", "(Lkotlin/coroutines/CoroutineContext;)V", "Lio/ktor/utils/io/internal/CancellableReusableContinuation$JobRelation;", "relation", "f", "(Lio/ktor/utils/io/internal/CancellableReusableContinuation$JobRelation;)V", "Lkotlinx/coroutines/Job;", "job", "", "exception", "h", "(Lkotlinx/coroutines/Job;Ljava/lang/Throwable;)V", "value", "c", "(Ljava/lang/Object;)V", "cause", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Throwable;)V", "actual", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Result;", "result", "resumeWith", "Lkotlinx/atomicfu/AtomicRef;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/atomicfu/AtomicRef;", "state", "jobCancellationHandler", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "JobRelation", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class CancellableReusableContinuation<T> implements Continuation<T> {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicRef state = AtomicFU.m158223g(null);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final AtomicRef jobCancellationHandler = AtomicFU.m158223g(null);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002#\u0012\u0015\u0012\u0013\u0018\u00010\u0002¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u00020\u00060\u0001j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\f\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Lio/ktor/utils/io/internal/CancellableReusableContinuation$JobRelation;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "Lkotlinx/coroutines/Job;", "job", "<init>", "(Lio/ktor/utils/io/internal/CancellableReusableContinuation;Lkotlinx/coroutines/Job;)V", "f", "(Ljava/lang/Throwable;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "Lkotlinx/coroutines/Job;", "c", "()Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/DisposableHandle;", "handler", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    private final class JobRelation implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Job job;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private DisposableHandle handler;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ CancellableReusableContinuation f170182d;

        public JobRelation(CancellableReusableContinuation cancellableReusableContinuation, Job job) {
            Intrinsics.m151744j(job, "job");
            this.f170182d = cancellableReusableContinuation;
            this.job = job;
            DisposableHandle disposableHandleM158516d = Job.DefaultImpls.m158516d(job, true, false, this, 2, null);
            if (job.isActive()) {
                this.handler = disposableHandleM158516d;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m149047b() {
            DisposableHandle disposableHandle = this.handler;
            if (disposableHandle != null) {
                this.handler = null;
                disposableHandle.dispose();
            }
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Job getJob() {
            return this.job;
        }

        /* JADX INFO: renamed from: f */
        public void m149049f(Throwable cause) {
            this.f170182d.m149041f(this);
            m149047b();
            if (cause != null) {
                this.f170182d.m149043h(this.job, cause);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m149049f((Throwable) obj);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final void m149041f(JobRelation relation) {
        this.jobCancellationHandler.m158237a(relation, null);
    }

    /* JADX INFO: renamed from: g */
    private final void m149042g(CoroutineContext context) {
        Object value;
        JobRelation jobRelation;
        Job job = (Job) context.get(Job.INSTANCE);
        JobRelation jobRelation2 = (JobRelation) this.jobCancellationHandler.getValue();
        if ((jobRelation2 != null ? jobRelation2.getJob() : null) == job) {
            return;
        }
        if (job == null) {
            JobRelation jobRelation3 = (JobRelation) this.jobCancellationHandler.m158238b(null);
            if (jobRelation3 != null) {
                jobRelation3.m149047b();
                return;
            }
            return;
        }
        JobRelation jobRelation4 = new JobRelation(this, job);
        AtomicRef atomicRef = this.jobCancellationHandler;
        do {
            value = atomicRef.getValue();
            jobRelation = (JobRelation) value;
            if (jobRelation != null && jobRelation.getJob() == job) {
                jobRelation4.m149047b();
                return;
            }
        } while (!atomicRef.m158237a(value, jobRelation4));
        if (jobRelation != null) {
            jobRelation.m149047b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m149043h(Job job, Throwable exception) {
        Object value;
        Continuation continuation;
        AtomicRef atomicRef = this.state;
        do {
            value = atomicRef.getValue();
            if (!(value instanceof Continuation)) {
                return;
            }
            continuation = (Continuation) value;
            if (continuation.getContext().get(Job.INSTANCE) != job) {
                return;
            }
        } while (!atomicRef.m158237a(value, null));
        Intrinsics.m151742h(value, "null cannot be cast to non-null type kotlin.coroutines.Continuation<T of io.ktor.utils.io.internal.CancellableReusableContinuation>");
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m150685b(ResultKt.m150694a(exception)));
    }

    /* JADX INFO: renamed from: c */
    public final void m149044c(Object value) {
        Intrinsics.m151744j(value, "value");
        resumeWith(Result.m150685b(value));
        JobRelation jobRelation = (JobRelation) this.jobCancellationHandler.m158238b(null);
        if (jobRelation != null) {
            jobRelation.m149047b();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m149045d(Throwable cause) {
        Intrinsics.m151744j(cause, "cause");
        Result.Companion companion = Result.INSTANCE;
        resumeWith(Result.m150685b(ResultKt.m150694a(cause)));
        JobRelation jobRelation = (JobRelation) this.jobCancellationHandler.m158238b(null);
        if (jobRelation != null) {
            jobRelation.m149047b();
        }
    }

    /* JADX INFO: renamed from: e */
    public final Object m149046e(Continuation actual) {
        Intrinsics.m151744j(actual, "actual");
        while (true) {
            Object value = this.state.getValue();
            if (value == null) {
                if (this.state.m158237a(null, actual)) {
                    m149042g(actual.getContext());
                    return IntrinsicsKt.m151432f();
                }
            } else if (this.state.m158237a(value, null)) {
                if (value instanceof Throwable) {
                    throw ((Throwable) value);
                }
                Intrinsics.m151742h(value, "null cannot be cast to non-null type T of io.ktor.utils.io.internal.CancellableReusableContinuation");
                return value;
            }
        }
    }

    @Override // kotlin.coroutines.Continuation
    public CoroutineContext getContext() {
        CoroutineContext context;
        Object value = this.state.getValue();
        Continuation continuation = value instanceof Continuation ? (Continuation) value : null;
        return (continuation == null || (context = continuation.getContext()) == null) ? EmptyCoroutineContext.f175698b : context;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object result) {
        Object value;
        Object objM150688e;
        AtomicRef atomicRef = this.state;
        do {
            value = atomicRef.getValue();
            if (value == null) {
                objM150688e = Result.m150688e(result);
                if (objM150688e == null) {
                    ResultKt.m150695b(result);
                    objM150688e = result;
                }
            } else if (!(value instanceof Continuation)) {
                return;
            } else {
                objM150688e = null;
            }
        } while (!atomicRef.m158237a(value, objM150688e));
        if (value instanceof Continuation) {
            ((Continuation) value).resumeWith(result);
        }
    }
}
