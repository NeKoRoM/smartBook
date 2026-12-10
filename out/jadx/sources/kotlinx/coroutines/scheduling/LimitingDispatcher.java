package kotlinx.coroutines.scheduling;

import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003J#\u0010\n\u001a\u00020\t2\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\u00020\t2\n\u0010\f\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u00112\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0010R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u0004\u0018\u00010\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010(\u001a\u00020\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00040)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u000b\u00101\u001a\u0002008\u0002X\u0082\u0004¨\u00062"}, m150671d2 = {"Lkotlinx/coroutines/scheduling/LimitingDispatcher;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/scheduling/TaskContext;", "Ljava/util/concurrent/Executor;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "tailDispatch", "", "F0", "(Ljava/lang/Runnable;Z)V", InterfaceC14040f.b.COMMAND, "execute", "(Ljava/lang/Runnable;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "Lkotlin/coroutines/CoroutineContext;", "context", "Q", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "h0", "", "toString", "()Ljava/lang/String;", "l", "Lkotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlinx/coroutines/scheduling/ExperimentalCoroutineDispatcher;", "dispatcher", "", "f", "I", "parallelism", "g", "Ljava/lang/String;", "name", "h", "J", "()I", "taskMode", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "i", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "queue", "D0", "()Ljava/util/concurrent/Executor;", "executor", "Lkotlinx/atomicfu/AtomicInt;", "inFlightTasks", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
final class LimitingDispatcher extends ExecutorCoroutineDispatcher implements TaskContext, Executor {

    /* JADX INFO: renamed from: j */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182337j = AtomicIntegerFieldUpdater.newUpdater(LimitingDispatcher.class, "inFlightTasks$volatile");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ExperimentalCoroutineDispatcher dispatcher;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int parallelism;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String name;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int taskMode;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ConcurrentLinkedQueue queue;
    private volatile /* synthetic */ int inFlightTasks$volatile;

    /* JADX INFO: renamed from: F0 */
    private final void m159608F0(Runnable block, boolean tailDispatch) {
        while (f182337j.incrementAndGet(this) > this.parallelism) {
            this.queue.add(block);
            if (f182337j.decrementAndGet(this) >= this.parallelism || (block = (Runnable) this.queue.poll()) == null) {
                return;
            }
        }
        this.dispatcher.m159607F0(block, this, tailDispatch);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher
    /* JADX INFO: renamed from: D0 */
    public Executor getExecutor() {
        return this;
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    /* JADX INFO: renamed from: J, reason: from getter */
    public int getTaskMode() {
        return this.taskMode;
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: Q */
    public void mo21117Q(CoroutineContext context, Runnable block) {
        m159608F0(block, false);
    }

    @Override // kotlinx.coroutines.ExecutorCoroutineDispatcher, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new IllegalStateException("Close cannot be invoked on LimitingBlockingDispatcher");
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        m159608F0(command, false);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: h0 */
    public void mo158392h0(CoroutineContext context, Runnable block) {
        m159608F0(block, true);
    }

    @Override // kotlinx.coroutines.scheduling.TaskContext
    /* JADX INFO: renamed from: l */
    public void mo159611l() {
        Runnable runnable = (Runnable) this.queue.poll();
        if (runnable != null) {
            this.dispatcher.m159607F0(runnable, this, true);
            return;
        }
        f182337j.decrementAndGet(this);
        Runnable runnable2 = (Runnable) this.queue.poll();
        if (runnable2 == null) {
            return;
        }
        m159608F0(runnable2, true);
    }

    @Override // kotlinx.coroutines.CoroutineDispatcher
    /* JADX INFO: renamed from: toString */
    public String getName() {
        String str = this.name;
        if (str != null) {
            return str;
        }
        return super.getName() + "[dispatcher = " + this.dispatcher + ']';
    }
}
