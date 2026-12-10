package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0017\u001a\n \u0014*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u000b\u0010!\u001a\u00020 8\u0002X\u0082\u0004¨\u0006\""}, m150671d2 = {"Lkotlinx/coroutines/ThreadState;", "Lkotlinx/coroutines/JobNode;", "<init>", "()V", "", "state", "", "A", "(I)Ljava/lang/Void;", "Lkotlinx/coroutines/Job;", "job", "", "B", "(Lkotlinx/coroutines/Job;)V", "x", "", "cause", "v", "(Ljava/lang/Throwable;)V", "Ljava/lang/Thread;", "kotlin.jvm.PlatformType", "g", "Ljava/lang/Thread;", "targetThread", "Lkotlinx/coroutines/DisposableHandle;", "h", "Lkotlinx/coroutines/DisposableHandle;", "cancelHandle", "", "u", "()Z", "onCancelling", "Lkotlinx/atomicfu/AtomicInt;", "_state", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class ThreadState extends JobNode {

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f180813i = AtomicIntegerFieldUpdater.newUpdater(ThreadState.class, "_state$volatile");
    private volatile /* synthetic */ int _state$volatile;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Thread targetThread = Thread.currentThread();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private DisposableHandle cancelHandle;

    /* JADX INFO: renamed from: A */
    private final Void m158655A(int state) {
        throw new IllegalStateException(("Illegal state " + state).toString());
    }

    /* JADX INFO: renamed from: B */
    public final void m158657B(Job job) {
        int i3;
        this.cancelHandle = JobKt__JobKt.m158554o(job, false, this, 1, null);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f180813i;
        do {
            i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 != 0) {
                if (i3 == 2 || i3 == 3) {
                    return;
                }
                m158655A(i3);
                throw new KotlinNothingValueException();
            }
        } while (!f180813i.compareAndSet(this, i3, 0));
    }

    @Override // kotlinx.coroutines.JobNode
    /* JADX INFO: renamed from: u */
    public boolean mo158268u() {
        return true;
    }

    @Override // kotlinx.coroutines.JobNode
    /* JADX INFO: renamed from: v */
    public void mo158269v(Throwable cause) {
        int i3;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f180813i;
        do {
            i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 != 0) {
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    return;
                }
                m158655A(i3);
                throw new KotlinNothingValueException();
            }
        } while (!f180813i.compareAndSet(this, i3, 2));
        this.targetThread.interrupt();
        f180813i.set(this, 3);
    }

    /* JADX INFO: renamed from: x */
    public final void m158658x() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f180813i;
        while (true) {
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 != 0) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        Thread.interrupted();
                        return;
                    } else {
                        m158655A(i3);
                        throw new KotlinNothingValueException();
                    }
                }
            } else if (f180813i.compareAndSet(this, i3, 1)) {
                DisposableHandle disposableHandle = this.cancelHandle;
                if (disposableHandle != null) {
                    disposableHandle.dispose();
                    return;
                }
                return;
            }
        }
    }
}
