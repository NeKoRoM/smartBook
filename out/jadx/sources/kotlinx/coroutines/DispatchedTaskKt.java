package kotlinx.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/DispatchedTask;", "", C14170v8.a.f104004s, "", "a", "(Lkotlinx/coroutines/DispatchedTask;I)V", "Lkotlin/coroutines/Continuation;", "delegate", "", "undispatched", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/DispatchedTask;Lkotlin/coroutines/Continuation;Z)V", "e", "(Lkotlinx/coroutines/DispatchedTask;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Z", "isCancellableMode", "c", "isReusableMode", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DispatchedTaskKt {
    /* JADX INFO: renamed from: a */
    public static final void m158448a(DispatchedTask dispatchedTask, int i3) {
        Continuation delegate = dispatchedTask.getDelegate();
        boolean z2 = i3 == 4;
        if (z2 || !(delegate instanceof DispatchedContinuation) || m158449b(i3) != m158449b(dispatchedTask.resumeMode)) {
            m158451d(dispatchedTask, delegate, z2);
            return;
        }
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) delegate;
        CoroutineDispatcher coroutineDispatcher = dispatchedContinuation.dispatcher;
        CoroutineContext f175397b = dispatchedContinuation.getContext();
        if (coroutineDispatcher.mo31394s0(f175397b)) {
            coroutineDispatcher.mo21117Q(f175397b, dispatchedTask);
        } else {
            m158452e(dispatchedTask);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m158449b(int i3) {
        return i3 == 1 || i3 == 2;
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m158450c(int i3) {
        return i3 == 2;
    }

    /* JADX INFO: renamed from: d */
    public static final void m158451d(DispatchedTask dispatchedTask, Continuation continuation, boolean z2) {
        Object objMo158339e;
        Object objMo158340g = dispatchedTask.mo158340g();
        Throwable thMo158338d = dispatchedTask.mo158338d(objMo158340g);
        if (thMo158338d != null) {
            Result.Companion companion = Result.INSTANCE;
            objMo158339e = ResultKt.m150694a(thMo158338d);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objMo158339e = dispatchedTask.mo158339e(objMo158340g);
        }
        Object objM150685b = Result.m150685b(objMo158339e);
        if (!z2) {
            continuation.resumeWith(objM150685b);
            return;
        }
        Intrinsics.m151742h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        DispatchedContinuation dispatchedContinuation = (DispatchedContinuation) continuation;
        Continuation continuation2 = dispatchedContinuation.continuation;
        Object obj = dispatchedContinuation.countOrElement;
        CoroutineContext f175397b = continuation2.getContext();
        Object objM159536i = ThreadContextKt.m159536i(f175397b, obj);
        UndispatchedCoroutine undispatchedCoroutineM158390m = objM159536i != ThreadContextKt.f182282a ? CoroutineContextKt.m158390m(continuation2, f175397b, objM159536i) : null;
        try {
            dispatchedContinuation.continuation.resumeWith(objM150685b);
            Unit unit = Unit.f175455a;
        } finally {
            if (undispatchedCoroutineM158390m == null || undispatchedCoroutineM158390m.m158664C1()) {
                ThreadContextKt.m159533f(f175397b, objM159536i);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static final void m158452e(DispatchedTask dispatchedTask) {
        EventLoop eventLoopM158652b = ThreadLocalEventLoop.f180811a.m158652b();
        if (eventLoopM158652b.m158465U0()) {
            eventLoopM158652b.m158462H0(dispatchedTask);
            return;
        }
        eventLoopM158652b.m158464L0(true);
        try {
            m158451d(dispatchedTask, dispatchedTask.getDelegate(), true);
            do {
            } while (eventLoopM158652b.m158468X0());
        } catch (Throwable th) {
            try {
                dispatchedTask.m158447f(th, null);
            } finally {
                eventLoopM158652b.m158461D0(true);
            }
        }
    }
}
