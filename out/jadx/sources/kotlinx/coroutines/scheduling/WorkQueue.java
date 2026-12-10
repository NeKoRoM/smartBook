package kotlinx.coroutines.scheduling;

import androidx.concurrent.futures.AbstractC1864a;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.pool.AbstractC24756a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\u0010\n\u001a\u00060\bj\u0002`\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0017\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\u00020\u001f*\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\"\u0010\u001eJ!\u0010$\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010#\u001a\u00020\r¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020\u00162\n\u0010\n\u001a\u00060\bj\u0002`\t2\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0014¢\u0006\u0004\b&\u0010\u0018J\u000f\u0010'\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b'\u0010\u001eJ\u0015\u0010)\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u0019¢\u0006\u0004\b)\u0010*R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010,R\u0014\u00100\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010/R\u0013\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004038\u0002X\u0082\u0004R\u000b\u00106\u001a\u0002058\u0002X\u0082\u0004R\u000b\u00107\u001a\u0002058\u0002X\u0082\u0004R\u000b\u00108\u001a\u0002058\u0002X\u0082\u0004¨\u00069"}, m150671d2 = {"Lkotlinx/coroutines/scheduling/WorkQueue;", "", "<init>", "()V", "Lkotlinx/coroutines/scheduling/Task;", "task", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/scheduling/Task;)Lkotlinx/coroutines/scheduling/Task;", "", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", TtmlNode.TAG_P, "(I)Lkotlinx/coroutines/scheduling/Task;", "", "onlyBlocking", "o", "(Z)Lkotlinx/coroutines/scheduling/Task;", "index", CampaignEx.JSON_KEY_AD_Q, "(IZ)Lkotlinx/coroutines/scheduling/Task;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTaskRef", "", "s", "(ILkotlin/jvm/internal/Ref$ObjectRef;)J", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "queue", C13832nb.f102296q, "(Lkotlinx/coroutines/scheduling/GlobalQueue;)Z", "m", "()Lkotlinx/coroutines/scheduling/Task;", "", "c", "(Lkotlinx/coroutines/scheduling/Task;)V", CampaignEx.JSON_KEY_AD_K, "fair", "a", "(Lkotlinx/coroutines/scheduling/Task;Z)Lkotlinx/coroutines/scheduling/Task;", "r", "l", "globalQueue", "j", "(Lkotlinx/coroutines/scheduling/GlobalQueue;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "buffer", "e", "()I", "bufferSize", "i", "size", "Lkotlinx/atomicfu/AtomicRef;", "lastScheduledTask", "Lkotlinx/atomicfu/AtomicInt;", "producerIndex", "consumerIndex", "blockingTasksInBuffer", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WorkQueue {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182362b = AtomicReferenceFieldUpdater.newUpdater(WorkQueue.class, Object.class, "lastScheduledTask$volatile");

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182363c = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "producerIndex$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182364d = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "consumerIndex$volatile");

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182365e = AtomicIntegerFieldUpdater.newUpdater(WorkQueue.class, "blockingTasksInBuffer$volatile");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AtomicReferenceArray buffer = new AtomicReferenceArray(128);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    /* JADX INFO: renamed from: b */
    private final Task m159615b(Task task) {
        if (m159618e() == 127) {
            return task;
        }
        if (task.taskContext.getTaskMode() == 1) {
            f182365e.incrementAndGet(this);
        }
        int i3 = f182363c.get(this) & 127;
        while (this.buffer.get(i3) != null) {
            Thread.yield();
        }
        this.buffer.lazySet(i3, task);
        f182363c.incrementAndGet(this);
        return null;
    }

    /* JADX INFO: renamed from: c */
    private final void m159616c(Task task) {
        if (task == null || task.taskContext.getTaskMode() != 1) {
            return;
        }
        f182365e.decrementAndGet(this);
    }

    /* JADX INFO: renamed from: e */
    private final int m159618e() {
        return f182363c.get(this) - f182364d.get(this);
    }

    /* JADX INFO: renamed from: m */
    private final Task m159622m() {
        Task task;
        while (true) {
            int i3 = f182364d.get(this);
            if (i3 - f182363c.get(this) == 0) {
                return null;
            }
            int i4 = i3 & 127;
            if (f182364d.compareAndSet(this, i3, i3 + 1) && (task = (Task) this.buffer.getAndSet(i4, null)) != null) {
                m159616c(task);
                return task;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    private final boolean m159623n(GlobalQueue queue) {
        Task taskM159622m = m159622m();
        if (taskM159622m == null) {
            return false;
        }
        queue.m159459a(taskM159622m);
        return true;
    }

    /* JADX INFO: renamed from: o */
    private final Task m159624o(boolean onlyBlocking) {
        Task task;
        do {
            task = (Task) f182362b.get(this);
            if (task != null) {
                if ((task.taskContext.getTaskMode() == 1) == onlyBlocking) {
                }
            }
            int i3 = f182364d.get(this);
            int i4 = f182363c.get(this);
            while (i3 != i4) {
                if (onlyBlocking && f182365e.get(this) == 0) {
                    return null;
                }
                i4--;
                Task taskM159626q = m159626q(i4, onlyBlocking);
                if (taskM159626q != null) {
                    return taskM159626q;
                }
            }
            return null;
        } while (!AbstractC1864a.m23946a(f182362b, this, task, null));
        return task;
    }

    /* JADX INFO: renamed from: p */
    private final Task m159625p(int stealingMode) {
        int i3 = f182364d.get(this);
        int i4 = f182363c.get(this);
        boolean z2 = stealingMode == 1;
        while (i3 != i4) {
            if (z2 && f182365e.get(this) == 0) {
                return null;
            }
            int i5 = i3 + 1;
            Task taskM159626q = m159626q(i3, z2);
            if (taskM159626q != null) {
                return taskM159626q;
            }
            i3 = i5;
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    private final Task m159626q(int index, boolean onlyBlocking) {
        int i3 = index & 127;
        Task task = (Task) this.buffer.get(i3);
        if (task != null) {
            if ((task.taskContext.getTaskMode() == 1) == onlyBlocking && AbstractC24756a.m149191a(this.buffer, i3, task, null)) {
                if (onlyBlocking) {
                    f182365e.decrementAndGet(this);
                }
                return task;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private final long m159627s(int stealingMode, Ref.ObjectRef stolenTaskRef) {
        Task task;
        do {
            task = (Task) f182362b.get(this);
            if (task == null) {
                return -2L;
            }
            if (((task.taskContext.getTaskMode() != 1 ? 2 : 1) & stealingMode) == 0) {
                return -2L;
            }
            long jMo159612a = TasksKt.f182358f.mo159612a() - task.submissionTime;
            long j3 = TasksKt.f182354b;
            if (jMo159612a < j3) {
                return j3 - jMo159612a;
            }
        } while (!AbstractC1864a.m23946a(f182362b, this, task, null));
        stolenTaskRef.f175969b = task;
        return -1L;
    }

    /* JADX INFO: renamed from: a */
    public final Task m159628a(Task task, boolean fair) {
        if (fair) {
            return m159615b(task);
        }
        Task task2 = (Task) f182362b.getAndSet(this, task);
        if (task2 == null) {
            return null;
        }
        return m159615b(task2);
    }

    /* JADX INFO: renamed from: i */
    public final int m159629i() {
        return f182362b.get(this) != null ? m159618e() + 1 : m159618e();
    }

    /* JADX INFO: renamed from: j */
    public final void m159630j(GlobalQueue globalQueue) {
        Task task = (Task) f182362b.getAndSet(this, null);
        if (task != null) {
            globalQueue.m159459a(task);
        }
        while (m159623n(globalQueue)) {
        }
    }

    /* JADX INFO: renamed from: k */
    public final Task m159631k() {
        Task task = (Task) f182362b.getAndSet(this, null);
        return task == null ? m159622m() : task;
    }

    /* JADX INFO: renamed from: l */
    public final Task m159632l() {
        return m159624o(true);
    }

    /* JADX INFO: renamed from: r */
    public final long m159633r(int stealingMode, Ref.ObjectRef stolenTaskRef) {
        Task taskM159622m = stealingMode == 3 ? m159622m() : m159625p(stealingMode);
        if (taskM159622m == null) {
            return m159627s(stealingMode, stolenTaskRef);
        }
        stolenTaskRef.f175969b = taskM159622m;
        return -1L;
    }
}
