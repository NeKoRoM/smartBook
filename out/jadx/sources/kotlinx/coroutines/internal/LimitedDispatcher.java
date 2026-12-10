package kotlinx.coroutines.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u00019B!\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\n\u0018\u00010\rj\u0004\u0018\u0001`\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0096\u0001¢\u0006\u0004\b\u0016\u0010\u0017J,\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0018\u001a\u00060\rj\u0002`\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u00060\rj\u0002`\u000eH\u0016¢\u0006\u0004\b \u0010!J#\u0010\"\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\n\u0010\u0018\u001a\u00060\rj\u0002`\u000eH\u0017¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u0018\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0011H\u0097A¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001e\u00101\u001a\f\u0012\b\u0012\u00060\rj\u0002`\u000e0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00106\u001a\u000602j\u0002`38\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u000b\u00108\u001a\u0002078\u0002X\u0082\u0004¨\u0006:"}, m150671d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "dispatcher", "", "parallelism", "", "name", "<init>", "(Lkotlinx/coroutines/CoroutineDispatcher;ILjava/lang/String;)V", "", "K0", "()Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "H0", "()Ljava/lang/Runnable;", "", "timeMillis", "Lkotlinx/coroutines/CancellableContinuation;", "", "continuation", "t", "(JLkotlinx/coroutines/CancellableContinuation;)V", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/DisposableHandle;", "x", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "y0", "(ILjava/lang/String;)Lkotlinx/coroutines/CoroutineDispatcher;", "Q", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "h0", "toString", "()Ljava/lang/String;", "time", "delay", "(J)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CoroutineDispatcher;", "f", "I", "g", "Ljava/lang/String;", "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "h", "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "queue", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "i", "Ljava/lang/Object;", "workerAllocationLock", "Lkotlinx/atomicfu/AtomicInt;", "runningWorkers", "Worker", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LimitedDispatcher extends CoroutineDispatcher implements Delay {

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182239j = AtomicIntegerFieldUpdater.newUpdater(LimitedDispatcher.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: c */
    private final /* synthetic */ Delay f182240c;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final LockFreeTaskQueue queue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final Object workerAllocationLock;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\n\u0010\u0003\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00060\u0001j\u0002`\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher$Worker;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentTask", "<init>", "(Lkotlinx/coroutines/internal/LimitedDispatcher;Ljava/lang/Runnable;)V", "", "run", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private final class Worker implements Runnable {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private Runnable currentTask;

        public Worker(Runnable runnable) {
            this.currentTask = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i3 = 0;
            while (true) {
                try {
                    this.currentTask.run();
                } catch (Throwable th) {
                    CoroutineExceptionHandlerKt.m158401a(EmptyCoroutineContext.f175698b, th);
                }
                Runnable runnableM159437H0 = LimitedDispatcher.this.m159437H0();
                if (runnableM159437H0 == null) {
                    return;
                }
                this.currentTask = runnableM159437H0;
                i3++;
                if (i3 >= 16 && LimitedDispatcher.this.dispatcher.mo31394s0(LimitedDispatcher.this)) {
                    LimitedDispatcher.this.dispatcher.mo21117Q(LimitedDispatcher.this, this);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LimitedDispatcher(CoroutineDispatcher coroutineDispatcher, int i3, String str) {
        Delay delay = coroutineDispatcher instanceof Delay ? (Delay) coroutineDispatcher : null;
        this.f182240c = delay == null ? DefaultExecutorKt.m158432a() : delay;
        this.dispatcher = coroutineDispatcher;
        this.parallelism = i3;
        this.name = str;
        this.queue = new LockFreeTaskQueue(false);
        this.workerAllocationLock = new Object();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final Runnable m159437H0() {
        while (true) {
            Runnable runnable = (Runnable) this.queue.m159462e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.workerAllocationLock) {
                f182239j.decrementAndGet(this);
                if (this.queue.m159461c() == 0) {
                    return null;
                }
                f182239j.incrementAndGet(this);
            }
        }
    }

    /* JADX INFO: renamed from: K0 */
    private final boolean m159438K0() {
        synchronized (this.workerAllocationLock) {
            if (f182239j.get(this) >= this.parallelism) {
                return false;
            }
            f182239j.incrementAndGet(this);
            return true;
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: Q */
    public void mo21117Q(CoroutineContext context, Runnable block) {
        Runnable runnableM159437H0;
        this.queue.m159459a(block);
        if (f182239j.get(this) >= this.parallelism || !m159438K0() || (runnableM159437H0 = m159437H0()) == null) {
            return;
        }
        this.dispatcher.mo21117Q(this, new Worker(runnableM159437H0));
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: h0 */
    public void mo158392h0(CoroutineContext context, Runnable block) {
        Runnable runnableM159437H0;
        this.queue.m159459a(block);
        if (f182239j.get(this) >= this.parallelism || !m159438K0() || (runnableM159437H0 = m159437H0()) == null) {
            return;
        }
        this.dispatcher.mo158392h0(this, new Worker(runnableM159437H0));
    }

    @Override // kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: t */
    public void mo158435t(long timeMillis, CancellableContinuation continuation) {
        this.f182240c.mo158435t(timeMillis, continuation);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return this.dispatcher + ".limitedParallelism(" + this.parallelism + ')';
    }

    @Override // kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: x */
    public DisposableHandle mo158431x(long timeMillis, Runnable block, CoroutineContext context) {
        return this.f182240c.mo158431x(timeMillis, block, context);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: y0 */
    public CoroutineDispatcher mo158394y0(int parallelism, String name) {
        LimitedDispatcherKt.m159439a(parallelism);
        return parallelism >= this.parallelism ? LimitedDispatcherKt.m159440b(this, name) : super.mo158394y0(parallelism, name);
    }
}
