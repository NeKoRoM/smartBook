package kotlinx.coroutines.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletionStateKt;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.EventLoop;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.ThreadLocalEventLoop;
import kotlinx.coroutines.UndispatchedCoroutine;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aT\u0010\u000b\u001a\u00020\t\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022%\b\u0002\u0010\n\u001a\u001f\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\t0\rH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00118\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013¨\u0006\u0016"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "result", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "onCancellation", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/internal/DispatchedContinuation;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/internal/DispatchedContinuation;)Z", "Lkotlinx/coroutines/internal/Symbol;", "a", "Lkotlinx/coroutines/internal/Symbol;", "UNDEFINED", "REUSABLE_CLAIMED", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DispatchedContinuationKt {

    /* JADX INFO: renamed from: a */
    private static final Symbol f182231a = new Symbol("UNDEFINED");

    /* JADX INFO: renamed from: b */
    public static final Symbol f182232b = new Symbol("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: b */
    public static final void m159406b(Continuation continuation, Object obj, Function1 function1) {
        if (!(continuation instanceof DispatchedContinuation)) {
            continuation.resumeWith(obj);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Object objM158373b = CompletionStateKt.m158373b(obj, function1);
        if (dispatchedContinuation.dispatcher.mo31394s0(dispatchedContinuation.getContext())) {
            dispatchedContinuation._state = objM158373b;
            dispatchedContinuation.resumeMode = 1;
            dispatchedContinuation.dispatcher.mo21117Q(dispatchedContinuation.getContext(), dispatchedContinuation);
            return;
        }
        EventLoop eventLoopM158652b = ThreadLocalEventLoop.f180811a.m158652b();
        if (eventLoopM158652b.m158465U0()) {
            dispatchedContinuation._state = objM158373b;
            dispatchedContinuation.resumeMode = 1;
            eventLoopM158652b.m158462H0(dispatchedContinuation);
            return;
        }
        eventLoopM158652b.m158464L0(true);
        try {
            Job job = (Job) dispatchedContinuation.getContext().get(Job.INSTANCE);
            if (job == null || job.isActive()) {
                Continuation continuation2 = dispatchedContinuation.continuation;
                Object obj2 = dispatchedContinuation.countOrElement;
                CoroutineContext context = continuation2.getContext();
                Object objM159536i = ThreadContextKt.m159536i(context, obj2);
                UndispatchedCoroutine undispatchedCoroutineM158390m = objM159536i != ThreadContextKt.f182282a ? CoroutineContextKt.m158390m(continuation2, context, objM159536i) : null;
                try {
                    dispatchedContinuation.continuation.resumeWith(obj);
                    Unit unit = Unit.f175455a;
                    if (undispatchedCoroutineM158390m == null || undispatchedCoroutineM158390m.m158664C1()) {
                        ThreadContextKt.m159533f(context, objM159536i);
                    }
                } catch (Throwable th) {
                    if (undispatchedCoroutineM158390m == null || undispatchedCoroutineM158390m.m158664C1()) {
                        ThreadContextKt.m159533f(context, objM159536i);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionMo148633i0 = job.mo148633i0();
                dispatchedContinuation.mo158335a(objM158373b, cancellationExceptionMo148633i0);
                Result.Companion companion = Result.INSTANCE;
                dispatchedContinuation.resumeWith(Result.m150685b(ResultKt.m150694a(cancellationExceptionMo148633i0)));
            }
            while (eventLoopM158652b.m158468X0()) {
            }
        } catch (Throwable th2) {
            try {
                dispatchedContinuation.m158447f(th2, null);
            } finally {
                eventLoopM158652b.m158461D0(true);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m159407c(Continuation continuation, Object obj, Function1 function1, int i3, Object obj2) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        m159406b(continuation, obj, function1);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m159408d(DispatchedContinuation dispatchedContinuation) {
        Unit unit = Unit.f175455a;
        EventLoop eventLoopM158652b = ThreadLocalEventLoop.f180811a.m158652b();
        if (eventLoopM158652b.m158466V0()) {
            return false;
        }
        if (eventLoopM158652b.m158465U0()) {
            dispatchedContinuation._state = unit;
            dispatchedContinuation.resumeMode = 1;
            eventLoopM158652b.m158462H0(dispatchedContinuation);
            return true;
        }
        eventLoopM158652b.m158464L0(true);
        try {
            dispatchedContinuation.run();
            do {
            } while (eventLoopM158652b.m158468X0());
        } catch (Throwable th) {
            try {
                dispatchedContinuation.m158447f(th, null);
            } finally {
                eventLoopM158652b.m158461D0(true);
            }
        }
        return false;
    }
}
