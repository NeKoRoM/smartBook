package kotlinx.coroutines;

import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@InternalCoroutinesApi
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lkotlinx/coroutines/Delay;", "", "", "timeMillis", "Lkotlinx/coroutines/CancellableContinuation;", "", "continuation", "t", "(JLkotlinx/coroutines/CancellableContinuation;)V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/DisposableHandle;", "x", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Delay {

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static DisposableHandle m158436a(Delay delay, long j3, Runnable runnable, CoroutineContext coroutineContext) {
            return DefaultExecutorKt.m158432a().mo158431x(j3, runnable, coroutineContext);
        }
    }

    /* JADX INFO: renamed from: t */
    void mo158435t(long timeMillis, CancellableContinuation continuation);

    /* JADX INFO: renamed from: x */
    DisposableHandle mo158431x(long timeMillis, Runnable block, CoroutineContext context);
}
