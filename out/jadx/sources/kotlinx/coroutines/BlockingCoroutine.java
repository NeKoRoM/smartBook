package kotlinx.coroutines;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m150671d2 = {"Lkotlinx/coroutines/BlockingCoroutine;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/AbstractCoroutine;", "Lkotlin/coroutines/CoroutineContext;", "parentContext", "Ljava/lang/Thread;", "blockedThread", "Lkotlinx/coroutines/EventLoop;", "eventLoop", "<init>", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Thread;Lkotlinx/coroutines/EventLoop;)V", "", "state", "", "e0", "(Ljava/lang/Object;)V", "C1", "()Ljava/lang/Object;", "f", "Ljava/lang/Thread;", "g", "Lkotlinx/coroutines/EventLoop;", "", "U0", "()Z", "isScopedCoroutine", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
final class BlockingCoroutine<T> extends AbstractCoroutine<T> {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Thread blockedThread;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final EventLoop eventLoop;

    public BlockingCoroutine(CoroutineContext coroutineContext, Thread thread, EventLoop eventLoop) {
        super(coroutineContext, true, true);
        this.blockedThread = thread;
        this.eventLoop = eventLoop;
    }

    /* JADX INFO: renamed from: C1 */
    public final Object m158278C1() throws Throwable {
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        if (abstractTimeSource != null) {
            abstractTimeSource.m158254c();
        }
        try {
            EventLoop eventLoop = this.eventLoop;
            if (eventLoop != null) {
                EventLoop.m158460M0(eventLoop, false, 1, null);
            }
            while (!Thread.interrupted()) {
                try {
                    EventLoop eventLoop2 = this.eventLoop;
                    long jMo158467W0 = eventLoop2 != null ? eventLoop2.mo158467W0() : Long.MAX_VALUE;
                    if (mo148634n()) {
                        EventLoop eventLoop3 = this.eventLoop;
                        if (eventLoop3 != null) {
                            EventLoop.m158458F0(eventLoop3, false, 1, null);
                        }
                        AbstractTimeSource abstractTimeSource2 = AbstractTimeSourceKt.f180665a;
                        if (abstractTimeSource2 != null) {
                            abstractTimeSource2.m158258g();
                        }
                        Object objM158642h = JobSupportKt.m158642h(m158600N0());
                        CompletedExceptionally completedExceptionally = objM158642h instanceof CompletedExceptionally ? (CompletedExceptionally) objM158642h : null;
                        if (completedExceptionally == null) {
                            return objM158642h;
                        }
                        throw completedExceptionally.cause;
                    }
                    AbstractTimeSource abstractTimeSource3 = AbstractTimeSourceKt.f180665a;
                    if (abstractTimeSource3 != null) {
                        abstractTimeSource3.m158253b(this, jMo158467W0);
                    } else {
                        LockSupport.parkNanos(this, jMo158467W0);
                    }
                } catch (Throwable th) {
                    EventLoop eventLoop4 = this.eventLoop;
                    if (eventLoop4 != null) {
                        EventLoop.m158458F0(eventLoop4, false, 1, null);
                    }
                    throw th;
                }
            }
            InterruptedException interruptedException = new InterruptedException();
            m158610m0(interruptedException);
            throw interruptedException;
        } catch (Throwable th2) {
            AbstractTimeSource abstractTimeSource4 = AbstractTimeSourceKt.f180665a;
            if (abstractTimeSource4 != null) {
                abstractTimeSource4.m158258g();
            }
            throw th2;
        }
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: U0 */
    protected boolean mo158279U0() {
        return true;
    }

    @Override // kotlinx.coroutines.JobSupport
    /* JADX INFO: renamed from: e0 */
    protected void mo158280e0(Object state) {
        if (Intrinsics.m151739e(Thread.currentThread(), this.blockedThread)) {
            return;
        }
        Thread thread = this.blockedThread;
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        if (abstractTimeSource != null) {
            abstractTimeSource.m158257f(thread);
        } else {
            LockSupport.unpark(thread);
        }
    }
}
