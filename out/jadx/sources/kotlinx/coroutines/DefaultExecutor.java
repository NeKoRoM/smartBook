package kotlinx.coroutines;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\t\bÀ\u0002\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u0005J\u001b\u0010\u0010\u001a\u00020\u00062\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0005J+\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00122\n\u0010\u001a\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0014\u0010&\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001e\u0010'\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b'\u0010(\u0012\u0004\b)\u0010\u0005R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\rR\u0014\u00100\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\rR\u0014\u00102\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\n¨\u00063"}, m150671d2 = {"Lkotlinx/coroutines/DefaultExecutor;", "Lkotlinx/coroutines/EventLoopImplBase;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "<init>", "()V", "", "j2", "Ljava/lang/Thread;", "b2", "()Ljava/lang/Thread;", "", "i2", "()Z", "a2", "task", "r1", "(Ljava/lang/Runnable;)V", "", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "i1", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "shutdown", "timeMillis", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "Lkotlinx/coroutines/DisposableHandle;", "x", "(JLjava/lang/Runnable;Lkotlin/coroutines/CoroutineContext;)Lkotlinx/coroutines/DisposableHandle;", "run", "", "toString", "()Ljava/lang/String;", CampaignEx.JSON_KEY_AD_K, "J", "KEEP_ALIVE_NANOS", "_thread", "Ljava/lang/Thread;", "get_thread$annotations", "", "debugStatus", "I", "f2", "isShutDown", "h2", "isShutdownRequested", "h1", "thread", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class DefaultExecutor extends EventLoopImplBase implements Runnable {

    @Nullable
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: j */
    public static final DefaultExecutor f180725j;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private static final long KEEP_ALIVE_NANOS;

    static {
        Long l2;
        DefaultExecutor defaultExecutor = new DefaultExecutor();
        f180725j = defaultExecutor;
        EventLoop.m158460M0(defaultExecutor, false, 1, null);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        KEEP_ALIVE_NANOS = timeUnit.toNanos(l2.longValue());
    }

    private DefaultExecutor() {
    }

    /* JADX INFO: renamed from: a2 */
    private final synchronized void m158423a2() {
        if (m158426h2()) {
            debugStatus = 3;
            m158484H1();
            Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: b2 */
    private final synchronized Thread m158424b2() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(f180725j.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    /* JADX INFO: renamed from: f2 */
    private final boolean m158425f2() {
        return debugStatus == 4;
    }

    /* JADX INFO: renamed from: h2 */
    private final boolean m158426h2() {
        int i3 = debugStatus;
        return i3 == 2 || i3 == 3;
    }

    /* JADX INFO: renamed from: i2 */
    private final synchronized boolean m158427i2() {
        if (m158426h2()) {
            return false;
        }
        debugStatus = 1;
        Intrinsics.m151742h(this, "null cannot be cast to non-null type java.lang.Object");
        notifyAll();
        return true;
    }

    /* JADX INFO: renamed from: j2 */
    private final void m158428j2() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    /* JADX INFO: renamed from: h1 */
    protected Thread getThread() {
        Thread thread = _thread;
        return thread == null ? m158424b2() : thread;
    }

    @Override // kotlinx.coroutines.EventLoopImplPlatform
    /* JADX INFO: renamed from: i1 */
    protected void mo158429i1(long now, EventLoopImplBase.DelayedTask delayedTask) {
        m158428j2();
    }

    @Override // kotlinx.coroutines.EventLoopImplBase
    /* JADX INFO: renamed from: r1 */
    public void mo158430r1(Runnable task) {
        if (m158425f2()) {
            m158428j2();
        }
        super.mo158430r1(task);
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM158483B1;
        ThreadLocalEventLoop.f180811a.m158654d(this);
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        if (abstractTimeSource != null) {
            abstractTimeSource.m158254c();
        }
        try {
            if (!m158427i2()) {
                if (zM158483B1) {
                    return;
                } else {
                    return;
                }
            }
            long j3 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jMo158467W0 = mo158467W0();
                if (jMo158467W0 == Long.MAX_VALUE) {
                    AbstractTimeSource abstractTimeSource2 = AbstractTimeSourceKt.f180665a;
                    long jM158252a = abstractTimeSource2 != null ? abstractTimeSource2.m158252a() : System.nanoTime();
                    if (j3 == Long.MAX_VALUE) {
                        j3 = KEEP_ALIVE_NANOS + jM158252a;
                    }
                    long j4 = j3 - jM158252a;
                    if (j4 <= 0) {
                        if (zM158483B1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    jMo158467W0 = RangesKt.m151908i(jMo158467W0, j4);
                } else {
                    j3 = Long.MAX_VALUE;
                }
                if (jMo158467W0 > 0) {
                    if (m158426h2()) {
                        if (zM158483B1) {
                            return;
                        } else {
                            return;
                        }
                    }
                    AbstractTimeSource abstractTimeSource3 = AbstractTimeSourceKt.f180665a;
                    if (abstractTimeSource3 != null) {
                        abstractTimeSource3.m158253b(this, jMo158467W0);
                    } else {
                        LockSupport.parkNanos(this, jMo158467W0);
                    }
                }
            }
        } finally {
            _thread = null;
            m158423a2();
            AbstractTimeSource abstractTimeSource4 = AbstractTimeSourceKt.f180665a;
            if (abstractTimeSource4 != null) {
                abstractTimeSource4.m158258g();
            }
            if (!m158483B1()) {
                getThread();
            }
        }
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.EventLoop
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: toString */
    public String getName() {
        return "DefaultExecutor";
    }

    @Override // kotlinx.coroutines.EventLoopImplBase, kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: x */
    public DisposableHandle mo158431x(long timeMillis, Runnable block, CoroutineContext context) {
        return m158486R1(timeMillis, block);
    }
}
