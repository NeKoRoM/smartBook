package kotlinx.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.intrinsics.UndispatchedKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aT\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0086@\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0004\b\t\u0010\n\u001aI\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0086@¢\u0006\u0004\b\u000b\u0010\n\u001a^\u0010\u000f\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\f\"\b\b\u0001\u0010\u0000*\u00028\u00002\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "timeMillis", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "U", "Lkotlinx/coroutines/TimeoutCoroutine;", "coroutine", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/TimeoutCoroutine;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "time", "Lkotlinx/coroutines/Delay;", "delay", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/TimeoutCancellationException;", "a", "(JLkotlinx/coroutines/Delay;Lkotlinx/coroutines/Job;)Lkotlinx/coroutines/TimeoutCancellationException;", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TimeoutKt {
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:9:0x0018, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public static final TimeoutCancellationException m158660a(long j3, Delay delay, Job job) {
        String strM158442h;
        DelayWithTimeoutDiagnostics delayWithTimeoutDiagnostics = delay instanceof DelayWithTimeoutDiagnostics ? (DelayWithTimeoutDiagnostics) delay : null;
        if (delayWithTimeoutDiagnostics != null) {
            Duration.Companion companion = Duration.INSTANCE;
            strM158442h = delayWithTimeoutDiagnostics.m158442h(DurationKt.m158180t(j3, DurationUnit.MILLISECONDS));
            if (strM158442h == null) {
                strM158442h = "Timed out waiting for " + j3 + " ms";
            }
        } else {
            strM158442h = "Timed out waiting for " + j3 + " ms";
        }
        return new TimeoutCancellationException(strM158442h, job);
    }

    /* JADX INFO: renamed from: b */
    private static final Object m158661b(TimeoutCoroutine timeoutCoroutine, Function2 function2) {
        JobKt.m158532k(timeoutCoroutine, DelayKt.m158440d(timeoutCoroutine.uCont.getF175397b()).mo158431x(timeoutCoroutine.time, timeoutCoroutine, timeoutCoroutine.getF175397b()));
        return UndispatchedKt.m159560c(timeoutCoroutine, timeoutCoroutine, function2);
    }

    /* JADX INFO: renamed from: c */
    public static final Object m158662c(long j3, Function2 function2, Continuation continuation) {
        if (j3 <= 0) {
            throw new TimeoutCancellationException("Timed out immediately");
        }
        Object objM158661b = m158661b(new TimeoutCoroutine(j3, continuation), function2);
        if (objM158661b == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158661b;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m158663d(long j3, Function2 function2, Continuation continuation) {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref.ObjectRef objectRef;
        if (continuation instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) continuation;
            int i3 = timeoutKt$withTimeoutOrNull$1.f180822p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.f180822p = i3 - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuation);
            }
        } else {
            timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(continuation);
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.f180821o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = timeoutKt$withTimeoutOrNull$1.f180822p;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            if (j3 <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                timeoutKt$withTimeoutOrNull$1.f180819m = function2;
                timeoutKt$withTimeoutOrNull$1.f180820n = objectRef2;
                timeoutKt$withTimeoutOrNull$1.f180818l = j3;
                timeoutKt$withTimeoutOrNull$1.f180822p = 1;
                TimeoutCoroutine timeoutCoroutine = new TimeoutCoroutine(j3, timeoutKt$withTimeoutOrNull$1);
                objectRef2.f175969b = timeoutCoroutine;
                Object objM158661b = m158661b(timeoutCoroutine, function2);
                if (objM158661b == IntrinsicsKt.m151432f()) {
                    DebugProbesKt.m151451c(timeoutKt$withTimeoutOrNull$1);
                }
                return objM158661b == objF ? objF : objM158661b;
            } catch (TimeoutCancellationException e3) {
                e = e3;
                objectRef = objectRef2;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) timeoutKt$withTimeoutOrNull$1.f180820n;
            try {
                ResultKt.m150695b(obj);
                return obj;
            } catch (TimeoutCancellationException e4) {
                e = e4;
            }
        }
        if (e.coroutine == objectRef.f175969b) {
            return null;
        }
        throw e;
    }
}
