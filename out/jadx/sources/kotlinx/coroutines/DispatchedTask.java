package kotlinx.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuation;
import kotlinx.coroutines.internal.ThreadContextKt;
import kotlinx.coroutines.scheduling.Task;
import kotlinx.coroutines.scheduling.TaskContext;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\u00060\u0002j\u0002`\u0003B\u0011\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH ¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\fH\u0010¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0010¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001a\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8 X \u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, m150671d2 = {"Lkotlinx/coroutines/DispatchedTask;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/SchedulerTask;", "", "resumeMode", "<init>", "(I)V", "", "g", "()Ljava/lang/Object;", "takenState", "", "cause", "", "a", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "state", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Object;)Ljava/lang/Throwable;", "run", "()V", "exception", "finallyException", "f", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "I", "Lkotlin/coroutines/Continuation;", "c", "()Lkotlin/coroutines/Continuation;", "delegate", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class DispatchedTask<T> extends Task {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int resumeMode;

    public DispatchedTask(int i3) {
        this.resumeMode = i3;
    }

    /* JADX INFO: renamed from: a */
    public void mo158335a(Object takenState, Throwable cause) {
    }

    /* JADX INFO: renamed from: c */
    public abstract Continuation getDelegate();

    /* JADX INFO: renamed from: d */
    public Throwable mo158338d(Object state) {
        CompletedExceptionally completedExceptionally = state instanceof CompletedExceptionally ? (CompletedExceptionally) state : null;
        if (completedExceptionally != null) {
            return completedExceptionally.cause;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object mo158339e(Object state) {
        return state;
    }

    /* JADX INFO: renamed from: f */
    public final void m158447f(Throwable exception, Throwable finallyException) {
        if (exception == null && finallyException == null) {
            return;
        }
        if (exception != null && finallyException != null) {
            kotlin.ExceptionsKt.m150662a(exception, finallyException);
        }
        if (exception == null) {
            exception = finallyException;
        }
        Intrinsics.m151741g(exception);
        CoroutineExceptionHandlerKt.m158401a(getDelegate().getContext(), new CoroutinesInternalError("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", exception));
    }

    /* JADX INFO: renamed from: g */
    public abstract Object mo158340g();

    @Override // java.lang.Runnable
    public final void run() {
        Object objM150685b;
        Object objM150685b2;
        TaskContext taskContextM158645a = SchedulerTaskKt.m158645a(this);
        try {
            Continuation continuationMo158337c = getDelegate();
            Intrinsics.m151742h(continuationMo158337c, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuationMo158337c;
            Continuation continuation = dispatchedContinuation.continuation;
            Object obj = dispatchedContinuation.countOrElement;
            CoroutineContext context = continuation.getContext();
            Object objM159536i = ThreadContextKt.m159536i(context, obj);
            UndispatchedCoroutine undispatchedCoroutineM158390m = objM159536i != ThreadContextKt.f182282a ? CoroutineContextKt.m158390m(continuation, context, objM159536i) : null;
            try {
                CoroutineContext context2 = continuation.getContext();
                Object objMo158340g = mo158340g();
                Throwable thMo158338d = mo158338d(objMo158340g);
                Job job = (thMo158338d == null && DispatchedTaskKt.m158449b(this.resumeMode)) ? (Job) context2.get(Job.INSTANCE) : null;
                if (job != null && !job.isActive()) {
                    CancellationException cancellationExceptionMo148633i0 = job.mo148633i0();
                    mo158335a(objMo158340g, cancellationExceptionMo148633i0);
                    Result.Companion companion = Result.INSTANCE;
                    continuation.resumeWith(Result.m150685b(ResultKt.m150694a(cancellationExceptionMo148633i0)));
                } else if (thMo158338d != null) {
                    Result.Companion companion2 = Result.INSTANCE;
                    continuation.resumeWith(Result.m150685b(ResultKt.m150694a(thMo158338d)));
                } else {
                    Result.Companion companion3 = Result.INSTANCE;
                    continuation.resumeWith(Result.m150685b(mo158339e(objMo158340g)));
                }
                Unit unit = Unit.f175455a;
                if (undispatchedCoroutineM158390m == null || undispatchedCoroutineM158390m.m158664C1()) {
                    ThreadContextKt.m159533f(context, objM159536i);
                }
                try {
                    taskContextM158645a.mo159611l();
                    objM150685b2 = Result.m150685b(Unit.f175455a);
                } catch (Throwable th) {
                    Result.Companion companion4 = Result.INSTANCE;
                    objM150685b2 = Result.m150685b(ResultKt.m150694a(th));
                }
                m158447f(null, Result.m150688e(objM150685b2));
            } catch (Throwable th2) {
                if (undispatchedCoroutineM158390m == null || undispatchedCoroutineM158390m.m158664C1()) {
                    ThreadContextKt.m159533f(context, objM159536i);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                Result.Companion companion5 = Result.INSTANCE;
                taskContextM158645a.mo159611l();
                objM150685b = Result.m150685b(Unit.f175455a);
            } catch (Throwable th4) {
                Result.Companion companion6 = Result.INSTANCE;
                objM150685b = Result.m150685b(ResultKt.m150694a(th4));
            }
            m158447f(th3, Result.m150688e(objM150685b));
        }
    }
}
