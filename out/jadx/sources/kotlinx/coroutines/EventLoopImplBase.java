package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractC1864a;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00020\u00012\u00020\u0002:\u0004@ABCB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0004J%\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\r0\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u00132\n\u0010 \u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J!\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\n\u0010 \u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b(\u0010)J\u001b\u0010*\u001a\u00020\r2\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010,\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0004¢\u0006\u0004\b.\u0010\u0004R$\u00104\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u0014\u00106\u001a\u00020\b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b5\u00101R\u0014\u00108\u001a\u00020\u00138TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b7\u0010%R\u0013\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010:098\u0002X\u0082\u0004R\u0013\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010<098\u0002X\u0082\u0004R\u000b\u0010?\u001a\u00020>8\u0002X\u0082\u0004¨\u0006D"}, m150671d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;", "<init>", "()V", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "task", "", "w1", "(Ljava/lang/Runnable;)Z", "o1", "()Ljava/lang/Runnable;", "", "s1", "m1", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "X1", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "", "now", "delayedTask", "", "O1", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "C1", "shutdown", "timeMillis", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "t", "(JLkotlinx/coroutines/CancellableContinuation;)V", "block", "Lkotlinx/coroutines/DisposableHandle;", "R1", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "W0", "()J", "Lkotlin/coroutines/CoroutineContext;", "context", "Q", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "r1", "(Ljava/lang/Runnable;)V", "K1", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "H1", "value", C13832nb.f102296q, "()Z", "T1", "(Z)V", "isCompleted", "B1", "isEmpty", "K0", "nextTime", "Lkotlinx/atomicfu/AtomicRef;", "", "_queue", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "_delayed", "Lkotlinx/atomicfu/AtomicBoolean;", "_isCompleted", "DelayedTask", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTaskQueue", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay {

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180745g = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: h */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f180746h = AtomicReferenceFieldUpdater.newUpdater(EventLoopImplBase.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: i */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f180747i = AtomicIntegerFieldUpdater.newUpdater(EventLoopImplBase.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "", "nanoTime", "Lkotlinx/coroutines/CancellableContinuation;", "", "cont", "<init>", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "()V", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/CancellableContinuation;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    private final class DelayedResumeTask extends DelayedTask {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final CancellableContinuation cont;

        public DelayedResumeTask(long j3, CancellableContinuation cancellableContinuation) {
            super(j3);
            this.cont = cancellableContinuation;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.cont.mo158300X(EventLoopImplBase.this, Unit.f175455a);
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.DelayedTask
        public String toString() {
            return super.toString() + this.cont;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m150671d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "", "nanoTime", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "<init>", "(JLjava/lang/Runnable;)V", "", "run", "()V", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private static final class DelayedRunnableTask extends DelayedTask {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final Runnable block;

        public DelayedRunnableTask(long j3, Runnable runnable) {
            super(j3);
            this.block = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.block.run();
        }

        @Override // kotlinx.coroutines.EventLoopImplBase.DelayedTask
        public String toString() {
            return super.toString() + this.block;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u00052\u00060\u0006j\u0002`\u0007B\u000f\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010*\u001a\u00020\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R0\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+2\f\u0010,\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010-\"\u0004\b.\u0010/¨\u00061"}, m150671d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "", "nanoTime", "<init>", "(J)V", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "now", "", "g", "(J)Z", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "delayed", "Lkotlinx/coroutines/EventLoopImplBase;", "eventLoop", "e", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;Lkotlinx/coroutines/EventLoopImplBase;)I", "", "dispose", "()V", "", "toString", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "_heap", "Ljava/lang/Object;", "c", "I", "getIndex", "()I", "setIndex", "(I)V", "index", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "value", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "a", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "heap", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static abstract class DelayedTask implements Runnable, Comparable<DelayedTask>, DisposableHandle, ThreadSafeHeapNode {

        @Nullable
        private volatile Object _heap;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public long nanoTime;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private int index = -1;

        public DelayedTask(long j3) {
            this.nanoTime = j3;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* JADX INFO: renamed from: a */
        public void mo158487a(ThreadSafeHeap threadSafeHeap) {
            if (this._heap == EventLoop_commonKt.f180754a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = threadSafeHeap;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        /* JADX INFO: renamed from: c */
        public ThreadSafeHeap mo158488c() {
            Object obj = this._heap;
            if (obj instanceof ThreadSafeHeap) {
                return (ThreadSafeHeap) obj;
            }
            return null;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int compareTo(DelayedTask other) {
            long j3 = this.nanoTime - other.nanoTime;
            if (j3 > 0) {
                return 1;
            }
            return j3 < 0 ? -1 : 0;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    if (obj == EventLoop_commonKt.f180754a) {
                        return;
                    }
                    DelayedTaskQueue delayedTaskQueue = obj instanceof DelayedTaskQueue ? (DelayedTaskQueue) obj : null;
                    if (delayedTaskQueue != null) {
                        delayedTaskQueue.m159549h(this);
                    }
                    this._heap = EventLoop_commonKt.f180754a;
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final int m158490e(long now, DelayedTaskQueue delayed, EventLoopImplBase eventLoop) {
            synchronized (this) {
                if (this._heap == EventLoop_commonKt.f180754a) {
                    return 2;
                }
                synchronized (delayed) {
                    try {
                        DelayedTask delayedTask = (DelayedTask) delayed.m159545b();
                        if (eventLoop.m158477n()) {
                            return 1;
                        }
                        if (delayedTask == null) {
                            delayed.timeNow = now;
                        } else {
                            long j3 = delayedTask.nanoTime;
                            if (j3 - now < 0) {
                                now = j3;
                            }
                            if (now - delayed.timeNow > 0) {
                                delayed.timeNow = now;
                            }
                        }
                        long j4 = this.nanoTime;
                        long j5 = delayed.timeNow;
                        if (j4 - j5 < 0) {
                            this.nanoTime = j5;
                        }
                        delayed.m159544a(this);
                        return 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final boolean m158491g(long now) {
            return now - this.nanoTime >= 0;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public int getIndex() {
            return this.index;
        }

        @Override // kotlinx.coroutines.internal.ThreadSafeHeapNode
        public void setIndex(int i3) {
            this.index = i3;
        }

        public String toString() {
            return "Delayed[nanos=" + this.nanoTime + ']';
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "", "timeNow", "<init>", "(J)V", "c", "J", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DelayedTaskQueue extends ThreadSafeHeap<DelayedTask> {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long timeNow;

        public DelayedTaskQueue(long j3) {
            this.timeNow = j3;
        }
    }

    /* JADX INFO: renamed from: C1 */
    private final void m158471C1() {
        DelayedTask delayedTask;
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        long jM158252a = abstractTimeSource != null ? abstractTimeSource.m158252a() : System.nanoTime();
        while (true) {
            DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) f180746h.get(this);
            if (delayedTaskQueue == null || (delayedTask = (DelayedTask) delayedTaskQueue.m159551j()) == null) {
                return;
            } else {
                mo158429i1(jM158252a, delayedTask);
            }
        }
    }

    /* JADX INFO: renamed from: O1 */
    private final int m158472O1(long now, DelayedTask delayedTask) {
        if (m158477n()) {
            return 1;
        }
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) f180746h.get(this);
        if (delayedTaskQueue == null) {
            AbstractC1864a.m23946a(f180746h, this, null, new DelayedTaskQueue(now));
            Object obj = f180746h.get(this);
            Intrinsics.m151741g(obj);
            delayedTaskQueue = (DelayedTaskQueue) obj;
        }
        return delayedTask.m158490e(now, delayedTaskQueue, this);
    }

    /* JADX INFO: renamed from: T1 */
    private final void m158473T1(boolean z2) {
        f180747i.set(this, z2 ? 1 : 0);
    }

    /* JADX INFO: renamed from: X1 */
    private final boolean m158474X1(DelayedTask task) {
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) f180746h.get(this);
        return (delayedTaskQueue != null ? (DelayedTask) delayedTaskQueue.m159548f() : null) == task;
    }

    /* JADX INFO: renamed from: m1 */
    private final void m158476m1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180745g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                if (AbstractC1864a.m23946a(f180745g, this, null, EventLoop_commonKt.f180755b)) {
                    return;
                }
            } else if (obj instanceof LockFreeTaskQueueCore) {
                ((LockFreeTaskQueueCore) obj).m159472d();
                return;
            } else {
                if (obj == EventLoop_commonKt.f180755b) {
                    return;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore = new LockFreeTaskQueueCore(8, true);
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.lang.Runnable");
                lockFreeTaskQueueCore.m159471a((Runnable) obj);
                if (AbstractC1864a.m23946a(f180745g, this, obj, lockFreeTaskQueueCore)) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final boolean m158477n() {
        return f180747i.get(this) != 0;
    }

    /* JADX INFO: renamed from: o1 */
    private final Runnable m158478o1() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180745g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                return null;
            }
            if (obj instanceof LockFreeTaskQueueCore) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) obj;
                Object objM159476m = lockFreeTaskQueueCore.m159476m();
                if (objM159476m != LockFreeTaskQueueCore.f182256h) {
                    return (Runnable) objM159476m;
                }
                AbstractC1864a.m23946a(f180745g, this, obj, lockFreeTaskQueueCore.m159475l());
            } else {
                if (obj == EventLoop_commonKt.f180755b) {
                    return null;
                }
                if (AbstractC1864a.m23946a(f180745g, this, obj, null)) {
                    Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.lang.Runnable");
                    return (Runnable) obj;
                }
            }
        }
    }

    /* JADX INFO: renamed from: s1 */
    private final void m158479s1() {
        ThreadSafeHeapNode threadSafeHeapNodeM159550i;
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) f180746h.get(this);
        if (delayedTaskQueue == null || delayedTaskQueue.m159547e()) {
            return;
        }
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        long jM158252a = abstractTimeSource != null ? abstractTimeSource.m158252a() : System.nanoTime();
        do {
            synchronized (delayedTaskQueue) {
                try {
                    ThreadSafeHeapNode threadSafeHeapNodeM159545b = delayedTaskQueue.m159545b();
                    threadSafeHeapNodeM159550i = null;
                    if (threadSafeHeapNodeM159545b != null) {
                        DelayedTask delayedTask = (DelayedTask) threadSafeHeapNodeM159545b;
                        threadSafeHeapNodeM159550i = delayedTask.m158491g(jM158252a) ? m158480w1(delayedTask) : false ? delayedTaskQueue.m159550i(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (((DelayedTask) threadSafeHeapNodeM159550i) != null);
    }

    /* JADX INFO: renamed from: w1 */
    private final boolean m158480w1(Runnable task) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f180745g;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (m158477n()) {
                return false;
            }
            if (obj == null) {
                if (AbstractC1864a.m23946a(f180745g, this, null, task)) {
                    return true;
                }
            } else if (obj instanceof LockFreeTaskQueueCore) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable>");
                LockFreeTaskQueueCore lockFreeTaskQueueCore = (LockFreeTaskQueueCore) obj;
                int iM159471a = lockFreeTaskQueueCore.m159471a(task);
                if (iM159471a == 0) {
                    return true;
                }
                if (iM159471a == 1) {
                    AbstractC1864a.m23946a(f180745g, this, obj, lockFreeTaskQueueCore.m159475l());
                } else if (iM159471a == 2) {
                    return false;
                }
            } else {
                if (obj == EventLoop_commonKt.f180755b) {
                    return false;
                }
                LockFreeTaskQueueCore lockFreeTaskQueueCore2 = new LockFreeTaskQueueCore(8, true);
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.lang.Runnable");
                lockFreeTaskQueueCore2.m159471a((Runnable) obj);
                lockFreeTaskQueueCore2.m159471a(task);
                if (AbstractC1864a.m23946a(f180745g, this, obj, lockFreeTaskQueueCore2)) {
                    return true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: B1 */
    protected boolean m158483B1() {
        if (!m158466V0()) {
            return false;
        }
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) f180746h.get(this);
        if (delayedTaskQueue != null && !delayedTaskQueue.m159547e()) {
            return false;
        }
        Object obj = f180745g.get(this);
        if (obj != null) {
            if (obj instanceof LockFreeTaskQueueCore) {
                return ((LockFreeTaskQueueCore) obj).m159474j();
            }
            if (obj != EventLoop_commonKt.f180755b) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: H1 */
    protected final void m158484H1() {
        f180745g.set(this, null);
        f180746h.set(this, null);
    }

    @Override // kotlinx.coroutines.EventLoop
    /* JADX INFO: renamed from: K0 */
    protected long mo158463K0() {
        DelayedTask delayedTask;
        if (super.mo158463K0() == 0) {
            return 0L;
        }
        Object obj = f180745g.get(this);
        if (obj != null) {
            if (!(obj instanceof LockFreeTaskQueueCore)) {
                return obj == EventLoop_commonKt.f180755b ? Long.MAX_VALUE : 0L;
            }
            if (!((LockFreeTaskQueueCore) obj).m159474j()) {
                return 0L;
            }
        }
        DelayedTaskQueue delayedTaskQueue = (DelayedTaskQueue) f180746h.get(this);
        if (delayedTaskQueue == null || (delayedTask = (DelayedTask) delayedTaskQueue.m159548f()) == null) {
            return Long.MAX_VALUE;
        }
        long j3 = delayedTask.nanoTime;
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        return RangesKt.m151904e(j3 - (abstractTimeSource != null ? abstractTimeSource.m158252a() : System.nanoTime()), 0L);
    }

    /* JADX INFO: renamed from: K1 */
    public final void m158485K1(long now, DelayedTask delayedTask) {
        int iM158472O1 = m158472O1(now, delayedTask);
        if (iM158472O1 == 0) {
            if (m158474X1(delayedTask)) {
                m158492j1();
            }
        } else if (iM158472O1 == 1) {
            mo158429i1(now, delayedTask);
        } else if (iM158472O1 != 2) {
            throw new IllegalStateException("unexpected result");
        }
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: Q */
    public final void mo21117Q(CoroutineContext context, Runnable block) {
        mo158430r1(block);
    }

    /* JADX INFO: renamed from: R1 */
    protected final DisposableHandle m158486R1(long timeMillis, Runnable block) {
        long jM158498d = EventLoop_commonKt.m158498d(timeMillis);
        if (jM158498d >= 4611686018427387903L) {
            return NonDisposableHandle.f180805b;
        }
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        long jM158252a = abstractTimeSource != null ? abstractTimeSource.m158252a() : System.nanoTime();
        DelayedRunnableTask delayedRunnableTask = new DelayedRunnableTask(jM158498d + jM158252a, block);
        m158485K1(jM158252a, delayedRunnableTask);
        return delayedRunnableTask;
    }

    @Override // kotlinx.coroutines.EventLoop
    /* JADX INFO: renamed from: W0 */
    public long mo158467W0() {
        if (m158468X0()) {
            return 0L;
        }
        m158479s1();
        Runnable runnableM158478o1 = m158478o1();
        if (runnableM158478o1 == null) {
            return mo158463K0();
        }
        runnableM158478o1.run();
        return 0L;
    }

    /* JADX INFO: renamed from: r1 */
    public void mo158430r1(Runnable task) {
        m158479s1();
        if (m158480w1(task)) {
            m158492j1();
        } else {
            DefaultExecutor.f180725j.mo158430r1(task);
        }
    }

    @Override // kotlinx.coroutines.EventLoop
    public void shutdown() {
        ThreadLocalEventLoop.f180811a.m158653c();
        m158473T1(true);
        m158476m1();
        while (mo158467W0() <= 0) {
        }
        m158471C1();
    }

    @Override // kotlinx.coroutines.Delay
    /* JADX INFO: renamed from: t */
    public void mo158435t(long timeMillis, CancellableContinuation continuation) {
        long jM158498d = EventLoop_commonKt.m158498d(timeMillis);
        if (jM158498d < 4611686018427387903L) {
            AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
            long jM158252a = abstractTimeSource != null ? abstractTimeSource.m158252a() : System.nanoTime();
            DelayedResumeTask delayedResumeTask = new DelayedResumeTask(jM158498d + jM158252a, continuation);
            m158485K1(jM158252a, delayedResumeTask);
            CancellableContinuationKt.m158347a(continuation, delayedResumeTask);
        }
    }

    /* JADX INFO: renamed from: x */
    public DisposableHandle mo158431x(long j3, Runnable runnable, CoroutineContext coroutineContext) {
        return Delay.DefaultImpls.m158436a(this, j3, runnable, coroutineContext);
    }
}
