package androidx.compose.runtime;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0003J\u0015\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, m150671d2 = {"Landroidx/compose/runtime/ProduceFrameSignal;", "", "<init>", "()V", "lock", "", "c", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Lkotlin/coroutines/Continuation;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lkotlin/coroutines/Continuation;", "a", "Ljava/lang/Object;", "pendingFrameContinuation", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ProduceFrameSignal {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Object pendingFrameContinuation;

    /* JADX INFO: renamed from: c */
    public final Object m15378c(Object obj, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl;
        synchronized (obj) {
            if (this.pendingFrameContinuation == RecomposerKt.f24998a) {
                this.pendingFrameContinuation = RecomposerKt.f24999b;
                return Unit.f175455a;
            }
            Unit unit = Unit.f175455a;
            CancellableContinuationImpl cancellableContinuationImpl2 = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
            cancellableContinuationImpl2.m158328C();
            synchronized (obj) {
                try {
                    if (this.pendingFrameContinuation == RecomposerKt.f24998a) {
                        this.pendingFrameContinuation = RecomposerKt.f24999b;
                        cancellableContinuationImpl = cancellableContinuationImpl2;
                    } else {
                        this.pendingFrameContinuation = cancellableContinuationImpl2;
                        cancellableContinuationImpl = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (cancellableContinuationImpl != null) {
                Result.Companion companion = Result.INSTANCE;
                cancellableContinuationImpl.resumeWith(Result.m150685b(Unit.f175455a));
            }
            Object objM158345v = cancellableContinuationImpl2.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Continuation m15379d() {
        Object obj = this.pendingFrameContinuation;
        if (obj instanceof Continuation) {
            this.pendingFrameContinuation = RecomposerKt.f24999b;
            return (Continuation) obj;
        }
        if (!(Intrinsics.m151739e(obj, RecomposerKt.f24998a) ? true : Intrinsics.m151739e(obj, RecomposerKt.f24999b))) {
            if (obj != null) {
                throw new IllegalStateException(("invalid pendingFrameContinuation " + obj).toString());
            }
            this.pendingFrameContinuation = RecomposerKt.f24998a;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final void m15380e() {
        if (!(this.pendingFrameContinuation == RecomposerKt.f24999b)) {
            PreconditionsKt.m15369b("frame not pending");
        }
        this.pendingFrameContinuation = null;
    }
}
