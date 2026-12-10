package kotlinx.coroutines.intrinsics;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.internal.DispatchedContinuationKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001ax\u0010\u000e\u001a\u00020\f\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00022\u0006\u0010\u0005\u001a\u00028\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032%\b\u0002\u0010\r\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0011\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\f0\u00032\n\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0014\u001a\u00020\f2\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"R", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "receiver", "completion", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "onCancellation", "c", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Lkotlin/coroutines/Continuation;Lkotlin/jvm/functions/Function1;)V", "fatalCompletion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;Lkotlin/coroutines/Continuation;)V", "e", "a", "(Lkotlin/coroutines/Continuation;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CancellableKt {
    /* JADX INFO: renamed from: a */
    private static final void m159554a(Continuation continuation, Throwable th) throws Throwable {
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m150685b(ResultKt.m150694a(th)));
        throw th;
    }

    /* JADX INFO: renamed from: b */
    public static final void m159555b(Continuation continuation, Continuation continuation2) throws Throwable {
        try {
            Continuation continuationC = IntrinsicsKt.m151429c(continuation);
            Result.Companion companion = Result.INSTANCE;
            DispatchedContinuationKt.m159407c(continuationC, Result.m150685b(Unit.f175455a), null, 2, null);
        } catch (Throwable th) {
            m159554a(continuation2, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m159556c(Function2 function2, Object obj, Continuation continuation, Function1 function1) throws Throwable {
        try {
            Continuation continuationC = IntrinsicsKt.m151429c(IntrinsicsKt.m151427a(function2, obj, continuation));
            Result.Companion companion = Result.INSTANCE;
            DispatchedContinuationKt.m159406b(continuationC, Result.m150685b(Unit.f175455a), function1);
        } catch (Throwable th) {
            m159554a(continuation, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m159557d(Function2 function2, Object obj, Continuation continuation, Function1 function1, int i3, Object obj2) throws Throwable {
        if ((i3 & 4) != 0) {
            function1 = null;
        }
        m159556c(function2, obj, continuation, function1);
    }
}
