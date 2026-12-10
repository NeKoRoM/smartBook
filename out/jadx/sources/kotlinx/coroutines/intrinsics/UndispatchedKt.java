package kotlinx.coroutines.intrinsics;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CompletedExceptionally;
import kotlinx.coroutines.JobSupportKt;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.internal.ScopeCoroutine;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aQ\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001aX\u0010\r\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aX\u0010\u000f\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0005\u001a\u00028\u00012'\u0010\f\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0002¢\u0006\u0002\b\u000bH\u0000¢\u0006\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, m150671d2 = {"R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "receiver", "completion", "", "a", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)V", "Lkotlinx/coroutines/internal/ScopeCoroutine;", "Lkotlin/ExtensionFunctionType;", "block", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/internal/ScopeCoroutine;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "c", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class UndispatchedKt {
    /* JADX INFO: renamed from: a */
    public static final void m159558a(Function2 function2, Object obj, Continuation continuation) {
        Continuation continuationM151449a = DebugProbesKt.m151449a(continuation);
        try {
            CoroutineContext context = continuationM151449a.getContext();
            Object objM159536i = ThreadContextKt.m159536i(context, null);
            try {
                kotlinx.coroutines.debug.internal.DebugProbesKt.m159059a(continuationM151449a);
                Object objD = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.m151430d(function2, obj, continuationM151449a) : ((Function2) TypeIntrinsics.m151802f(function2, 2)).invoke(obj, continuationM151449a);
                ThreadContextKt.m159533f(context, objM159536i);
                if (objD != IntrinsicsKt.m151432f()) {
                    continuationM151449a.resumeWith(Result.m150685b(objD));
                }
            } catch (Throwable th) {
                ThreadContextKt.m159533f(context, objM159536i);
                throw th;
            }
        } catch (Throwable th2) {
            Result.Companion companion = Result.INSTANCE;
            continuationM151449a.resumeWith(Result.m150685b(ResultKt.m150694a(th2)));
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m159559b(ScopeCoroutine scopeCoroutine, Object obj, Function2 function2) {
        Object completedExceptionally;
        Object objM158605Z0;
        try {
            completedExceptionally = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.m151430d(function2, obj, scopeCoroutine) : ((Function2) TypeIntrinsics.m151802f(function2, 2)).invoke(obj, scopeCoroutine);
        } catch (Throwable th) {
            completedExceptionally = new CompletedExceptionally(th, false, 2, null);
        }
        if (completedExceptionally != IntrinsicsKt.m151432f() && (objM158605Z0 = scopeCoroutine.m158605Z0(completedExceptionally)) != JobSupportKt.f180796b) {
            if (objM158605Z0 instanceof CompletedExceptionally) {
                throw ((CompletedExceptionally) objM158605Z0).cause;
            }
            return JobSupportKt.m158642h(objM158605Z0);
        }
        return IntrinsicsKt.m151432f();
    }

    /* JADX INFO: renamed from: c */
    public static final Object m159560c(ScopeCoroutine scopeCoroutine, Object obj, Function2 function2) throws Throwable {
        Object completedExceptionally;
        Object objM158605Z0;
        try {
            completedExceptionally = !(function2 instanceof BaseContinuationImpl) ? IntrinsicsKt.m151430d(function2, obj, scopeCoroutine) : ((Function2) TypeIntrinsics.m151802f(function2, 2)).invoke(obj, scopeCoroutine);
        } catch (Throwable th) {
            completedExceptionally = new CompletedExceptionally(th, false, 2, null);
        }
        if (completedExceptionally != IntrinsicsKt.m151432f() && (objM158605Z0 = scopeCoroutine.m158605Z0(completedExceptionally)) != JobSupportKt.f180796b) {
            if (objM158605Z0 instanceof CompletedExceptionally) {
                Throwable th2 = ((CompletedExceptionally) objM158605Z0).cause;
                if (!(th2 instanceof TimeoutCancellationException) || ((TimeoutCancellationException) th2).coroutine != scopeCoroutine) {
                    throw th2;
                }
                if (completedExceptionally instanceof CompletedExceptionally) {
                    throw ((CompletedExceptionally) completedExceptionally).cause;
                }
            } else {
                completedExceptionally = JobSupportKt.m158642h(objM158605Z0);
            }
            return completedExceptionally;
        }
        return IntrinsicsKt.m151432f();
    }
}
