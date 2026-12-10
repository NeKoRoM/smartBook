package kotlinx.coroutines.scheduling;

import com.json.C13832nb;
import com.json.C14170v8;
import com.json.sdk.controller.InterfaceC14040f;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractTimeSource;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.internal.ResizableAtomicArray;
import kotlinx.coroutines.internal.Symbol;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0003VWXB+\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u00020\u00032\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\b\u0002\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0004\b!\u0010\"J+\u0010$\u001a\u0004\u0018\u00010\f*\b\u0018\u00010\u0011R\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\b\u0018\u00010\u0011R\u00020\u0000H\u0002¢\u0006\u0004\b&\u0010\u0013J)\u0010)\u001a\u00020\u00192\n\u0010\u0014\u001a\u00060\u0011R\u00020\u00002\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020\u0003¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u000e2\n\u0010\u0014\u001a\u00060\u0011R\u00020\u0000¢\u0006\u0004\b+\u0010,J\u001b\u00100\u001a\u00020\u00192\n\u0010/\u001a\u00060-j\u0002`.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00192\u0006\u00104\u001a\u00020\u0006¢\u0006\u0004\b5\u00106J-\u0010:\u001a\u00020\u00192\n\u00107\u001a\u00060-j\u0002`.2\b\b\u0002\u00109\u001a\u0002082\b\b\u0002\u0010#\u001a\u00020\u000e¢\u0006\u0004\b:\u0010;J!\u0010<\u001a\u00020\f2\n\u00107\u001a\u00060-j\u0002`.2\u0006\u00109\u001a\u000208¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0019¢\u0006\u0004\b>\u00103J\u000f\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b?\u0010@J\u0015\u0010A\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010CR\u0014\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010CR\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010H\u001a\u00020F8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b:\u0010GR\u0014\u0010J\u001a\u00020F8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u001e\u0010N\u001a\f\u0012\b\u0012\u00060\u0011R\u00020\u00000K8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0011\u0010O\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bO\u0010 R\u000b\u0010Q\u001a\u00020P8\u0002X\u0082\u0004R\u000b\u0010R\u001a\u00020P8\u0002X\u0082\u0004R\u000b\u0010T\u001a\u00020S8\u0002X\u0082\u0004¨\u0006Y"}, m150671d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler;", "Ljava/util/concurrent/Executor;", "Ljava/io/Closeable;", "", "corePoolSize", "maxPoolSize", "", "idleWorkerKeepAliveNs", "", "schedulerName", "<init>", "(IIJLjava/lang/String;)V", "Lkotlinx/coroutines/scheduling/Task;", "task", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/coroutines/scheduling/Task;)Z", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", C13832nb.f102296q, "()Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "worker", "l", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)I", "stateSnapshot", "skipUnpark", "", "v", "(JZ)V", "state", "J", "(J)Z", "Q", "()Z", "c", "()I", "tailDispatch", "x", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;Lkotlinx/coroutines/scheduling/Task;Z)Lkotlinx/coroutines/scheduling/Task;", "e", "oldIndex", "newIndex", "r", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;II)V", CampaignEx.JSON_KEY_AD_Q, "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;)Z", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", InterfaceC14040f.b.COMMAND, "execute", "(Ljava/lang/Runnable;)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "timeout", "t", "(J)V", "block", "Lkotlinx/coroutines/scheduling/TaskContext;", "taskContext", "g", "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;Z)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/Runnable;Lkotlinx/coroutines/scheduling/TaskContext;)Lkotlinx/coroutines/scheduling/Task;", "w", "toString", "()Ljava/lang/String;", "s", "(Lkotlinx/coroutines/scheduling/Task;)V", "I", "f", "Ljava/lang/String;", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "Lkotlinx/coroutines/scheduling/GlobalQueue;", "globalCpuQueue", "h", "globalBlockingQueue", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "i", "Lkotlinx/coroutines/internal/ResizableAtomicArray;", "workers", "isTerminated", "Lkotlinx/atomicfu/AtomicLong;", "parkedWorkersStack", "controlState", "Lkotlinx/atomicfu/AtomicBoolean;", "_isTerminated", "j", "Companion", "Worker", "WorkerState", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CoroutineScheduler implements Executor, Closeable {

    /* JADX INFO: renamed from: k */
    private static final /* synthetic */ AtomicLongFieldUpdater f182305k = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: l */
    private static final /* synthetic */ AtomicLongFieldUpdater f182306l = AtomicLongFieldUpdater.newUpdater(CoroutineScheduler.class, "controlState$volatile");

    /* JADX INFO: renamed from: m */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182307m = AtomicIntegerFieldUpdater.newUpdater(CoroutineScheduler.class, "_isTerminated$volatile");

    /* JADX INFO: renamed from: n */
    public static final Symbol f182308n = new Symbol("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int corePoolSize;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int maxPoolSize;
    private volatile /* synthetic */ long controlState$volatile;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long idleWorkerKeepAliveNs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String schedulerName;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final GlobalQueue globalCpuQueue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final GlobalQueue globalBlockingQueue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ResizableAtomicArray workers;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f182316a;

        static {
            int[] iArr = new int[WorkerState.values().length];
            try {
                iArr[WorkerState.PARKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkerState.BLOCKING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WorkerState.CPU_ACQUIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WorkerState.DORMANT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WorkerState.TERMINATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f182316a = iArr;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0015J\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b \u0010\u001cJ\u001d\u0010#\u001a\u0004\u0018\u00010\u000f2\n\u0010\"\u001a\u00060\u0004j\u0002`!H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00072\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010\fJ\u0015\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020\u0007¢\u0006\u0004\b.\u0010\u001fR*\u0010/\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0015R\u0014\u00106\u001a\u0002048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0016\u00105R\u001c\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u00108R\u0016\u0010;\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010:R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010=R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u0016\u0010F\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010=R\u0016\u0010G\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R\u0016\u0010-\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bB\u0010HR\b\u0010J\u001a\u00020I8\u0006¨\u0006K"}, m150671d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$Worker;", "Ljava/lang/Thread;", "<init>", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;)V", "", "index", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler;I)V", "", "s", "()Z", "", TtmlNode.TAG_P, "()V", "t", "l", "Lkotlinx/coroutines/scheduling/Task;", "task", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/coroutines/scheduling/Task;)V", "taskMode", "c", "(I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, C13832nb.f102296q, "w", C14170v8.a.f104004s, CampaignEx.JSON_KEY_AD_K, "f", "()Lkotlinx/coroutines/scheduling/Task;", "scanLocalQueue", "e", "(Z)Lkotlinx/coroutines/scheduling/Task;", "o", "Lkotlinx/coroutines/scheduling/StealingMode;", "stealingMode", "v", "(I)Lkotlinx/coroutines/scheduling/Task;", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "newState", "u", "(Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;)Z", "run", "upperBound", "m", "(I)I", "mayHaveLocalTasks", "g", "indexInArray", "I", "h", "()I", CampaignEx.JSON_KEY_AD_Q, "Lkotlinx/coroutines/scheduling/WorkQueue;", "Lkotlinx/coroutines/scheduling/WorkQueue;", "localQueue", "Lkotlin/jvm/internal/Ref$ObjectRef;", "Lkotlin/jvm/internal/Ref$ObjectRef;", "stolenTask", "Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "state", "", "J", "terminationDeadline", "", "nextParkedWorker", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "r", "(Ljava/lang/Object;)V", "minDelayUntilStealableTaskNs", "rngState", "Z", "Lkotlinx/atomicfu/AtomicInt;", "workerCtl", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public final class Worker extends Thread {

        /* JADX INFO: renamed from: k */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f182317k = AtomicIntegerFieldUpdater.newUpdater(Worker.class, "workerCtl$volatile");

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final WorkQueue localQueue;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Ref.ObjectRef stolenTask;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public WorkerState state;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private long terminationDeadline;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private long minDelayUntilStealableTaskNs;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private int rngState;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public boolean mayHaveLocalTasks;
        private volatile int indexInArray;

        @Nullable
        private volatile Object nextParkedWorker;
        private volatile /* synthetic */ int workerCtl$volatile;

        private Worker() {
            setDaemon(true);
            setContextClassLoader(CoroutineScheduler.this.getClass().getClassLoader());
            this.localQueue = new WorkQueue();
            this.stolenTask = new Ref.ObjectRef();
            this.state = WorkerState.DORMANT;
            this.nextParkedWorker = CoroutineScheduler.f182308n;
            int iNanoTime = (int) System.nanoTime();
            this.rngState = iNanoTime == 0 ? 42 : iNanoTime;
        }

        public Worker(CoroutineScheduler coroutineScheduler, int i3) {
            this();
            m159603q(i3);
        }

        /* JADX INFO: renamed from: b */
        private final void m159584b(int taskMode) {
            if (taskMode == 0) {
                return;
            }
            CoroutineScheduler.m159569i().addAndGet(CoroutineScheduler.this, -2097152L);
            if (this.state != WorkerState.TERMINATED) {
                this.state = WorkerState.DORMANT;
            }
        }

        /* JADX INFO: renamed from: c */
        private final void m159585c(int taskMode) {
            if (taskMode != 0 && m159605u(WorkerState.BLOCKING)) {
                CoroutineScheduler.this.m159582w();
            }
        }

        /* JADX INFO: renamed from: d */
        private final void m159586d(Task task) {
            int taskMode = task.taskContext.getTaskMode();
            m159590k(taskMode);
            m159585c(taskMode);
            CoroutineScheduler.this.m159580s(task);
            m159584b(taskMode);
        }

        /* JADX INFO: renamed from: e */
        private final Task m159587e(boolean scanLocalQueue) {
            Task taskM159593o;
            Task taskM159593o2;
            if (scanLocalQueue) {
                boolean z2 = m159602m(CoroutineScheduler.this.corePoolSize * 2) == 0;
                if (z2 && (taskM159593o2 = m159593o()) != null) {
                    return taskM159593o2;
                }
                Task taskM159631k = this.localQueue.m159631k();
                if (taskM159631k != null) {
                    return taskM159631k;
                }
                if (!z2 && (taskM159593o = m159593o()) != null) {
                    return taskM159593o;
                }
            } else {
                Task taskM159593o3 = m159593o();
                if (taskM159593o3 != null) {
                    return taskM159593o3;
                }
            }
            return m159597v(3);
        }

        /* JADX INFO: renamed from: f */
        private final Task m159588f() {
            Task taskM159632l = this.localQueue.m159632l();
            if (taskM159632l != null) {
                return taskM159632l;
            }
            Task task = (Task) CoroutineScheduler.this.globalBlockingQueue.m159462e();
            return task == null ? m159597v(1) : task;
        }

        /* JADX INFO: renamed from: k */
        private final void m159590k(int mode) {
            this.terminationDeadline = 0L;
            if (this.state == WorkerState.PARKING) {
                this.state = WorkerState.BLOCKING;
            }
        }

        /* JADX INFO: renamed from: l */
        private final boolean m159591l() {
            return this.nextParkedWorker != CoroutineScheduler.f182308n;
        }

        /* JADX INFO: renamed from: n */
        private final void m159592n() {
            if (this.terminationDeadline == 0) {
                this.terminationDeadline = System.nanoTime() + CoroutineScheduler.this.idleWorkerKeepAliveNs;
            }
            LockSupport.parkNanos(CoroutineScheduler.this.idleWorkerKeepAliveNs);
            if (System.nanoTime() - this.terminationDeadline >= 0) {
                this.terminationDeadline = 0L;
                m159598w();
            }
        }

        /* JADX INFO: renamed from: o */
        private final Task m159593o() {
            if (m159602m(2) == 0) {
                Task task = (Task) CoroutineScheduler.this.globalCpuQueue.m159462e();
                return task != null ? task : (Task) CoroutineScheduler.this.globalBlockingQueue.m159462e();
            }
            Task task2 = (Task) CoroutineScheduler.this.globalBlockingQueue.m159462e();
            return task2 != null ? task2 : (Task) CoroutineScheduler.this.globalCpuQueue.m159462e();
        }

        /* JADX INFO: renamed from: p */
        private final void m159594p() {
            loop0: while (true) {
                boolean z2 = false;
                while (true) {
                    if (CoroutineScheduler.this.isTerminated() || this.state == WorkerState.TERMINATED) {
                        break loop0;
                    }
                    Task taskM159599g = m159599g(this.mayHaveLocalTasks);
                    if (taskM159599g != null) {
                        this.minDelayUntilStealableTaskNs = 0L;
                        m159586d(taskM159599g);
                        break;
                    }
                    this.mayHaveLocalTasks = false;
                    if (this.minDelayUntilStealableTaskNs == 0) {
                        m159596t();
                    } else {
                        if (z2) {
                            m159605u(WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.minDelayUntilStealableTaskNs);
                            this.minDelayUntilStealableTaskNs = 0L;
                            break;
                        }
                        z2 = true;
                    }
                }
            }
            m159605u(WorkerState.TERMINATED);
        }

        /* JADX INFO: renamed from: s */
        private final boolean m159595s() {
            long j3;
            if (this.state == WorkerState.CPU_ACQUIRED) {
                return true;
            }
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            AtomicLongFieldUpdater atomicLongFieldUpdaterM159569i = CoroutineScheduler.m159569i();
            do {
                j3 = atomicLongFieldUpdaterM159569i.get(coroutineScheduler);
                if (((int) ((9223367638808264704L & j3) >> 42)) == 0) {
                    return false;
                }
            } while (!CoroutineScheduler.m159569i().compareAndSet(coroutineScheduler, j3, j3 - 4398046511104L));
            this.state = WorkerState.CPU_ACQUIRED;
            return true;
        }

        /* JADX INFO: renamed from: t */
        private final void m159596t() {
            if (!m159591l()) {
                CoroutineScheduler.this.m159578q(this);
                return;
            }
            f182317k.set(this, -1);
            while (m159591l() && f182317k.get(this) == -1 && !CoroutineScheduler.this.isTerminated() && this.state != WorkerState.TERMINATED) {
                m159605u(WorkerState.PARKING);
                Thread.interrupted();
                m159592n();
            }
        }

        /* JADX INFO: renamed from: v */
        private final Task m159597v(int stealingMode) {
            int i3 = (int) (CoroutineScheduler.m159569i().get(CoroutineScheduler.this) & 2097151);
            if (i3 < 2) {
                return null;
            }
            int iM159602m = m159602m(i3);
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            long jMin = Long.MAX_VALUE;
            for (int i4 = 0; i4 < i3; i4++) {
                iM159602m++;
                if (iM159602m > i3) {
                    iM159602m = 1;
                }
                Worker worker = (Worker) coroutineScheduler.workers.m159498b(iM159602m);
                if (worker != null && worker != this) {
                    long jM159633r = worker.localQueue.m159633r(stealingMode, this.stolenTask);
                    if (jM159633r == -1) {
                        Ref.ObjectRef objectRef = this.stolenTask;
                        Task task = (Task) objectRef.f175969b;
                        objectRef.f175969b = null;
                        return task;
                    }
                    if (jM159633r > 0) {
                        jMin = Math.min(jMin, jM159633r);
                    }
                }
            }
            if (jMin == Long.MAX_VALUE) {
                jMin = 0;
            }
            this.minDelayUntilStealableTaskNs = jMin;
            return null;
        }

        /* JADX INFO: renamed from: w */
        private final void m159598w() {
            CoroutineScheduler coroutineScheduler = CoroutineScheduler.this;
            synchronized (coroutineScheduler.workers) {
                try {
                    if (coroutineScheduler.isTerminated()) {
                        return;
                    }
                    if (((int) (CoroutineScheduler.m159569i().get(coroutineScheduler) & 2097151)) <= coroutineScheduler.corePoolSize) {
                        return;
                    }
                    if (f182317k.compareAndSet(this, -1, 1)) {
                        int i3 = this.indexInArray;
                        m159603q(0);
                        coroutineScheduler.m159579r(this, i3, 0);
                        int andDecrement = (int) (CoroutineScheduler.m159569i().getAndDecrement(coroutineScheduler) & 2097151);
                        if (andDecrement != i3) {
                            Object objM159498b = coroutineScheduler.workers.m159498b(andDecrement);
                            Intrinsics.m151741g(objM159498b);
                            Worker worker = (Worker) objM159498b;
                            coroutineScheduler.workers.m159499c(i3, worker);
                            worker.m159603q(i3);
                            coroutineScheduler.m159579r(worker, andDecrement, i3);
                        }
                        coroutineScheduler.workers.m159499c(andDecrement, null);
                        Unit unit = Unit.f175455a;
                        this.state = WorkerState.TERMINATED;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: g */
        public final Task m159599g(boolean mayHaveLocalTasks) {
            return m159595s() ? m159587e(mayHaveLocalTasks) : m159588f();
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final int getIndexInArray() {
            return this.indexInArray;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final Object getNextParkedWorker() {
            return this.nextParkedWorker;
        }

        /* JADX INFO: renamed from: m */
        public final int m159602m(int upperBound) {
            int i3 = this.rngState;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >> 17);
            int i6 = i5 ^ (i5 << 5);
            this.rngState = i6;
            int i7 = upperBound - 1;
            return (i7 & upperBound) == 0 ? i6 & i7 : (i6 & Integer.MAX_VALUE) % upperBound;
        }

        /* JADX INFO: renamed from: q */
        public final void m159603q(int i3) {
            StringBuilder sb = new StringBuilder();
            sb.append(CoroutineScheduler.this.schedulerName);
            sb.append("-worker-");
            sb.append(i3 == 0 ? "TERMINATED" : String.valueOf(i3));
            setName(sb.toString());
            this.indexInArray = i3;
        }

        /* JADX INFO: renamed from: r */
        public final void m159604r(Object obj) {
            this.nextParkedWorker = obj;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            m159594p();
        }

        /* JADX INFO: renamed from: u */
        public final boolean m159605u(WorkerState newState) {
            WorkerState workerState = this.state;
            boolean z2 = workerState == WorkerState.CPU_ACQUIRED;
            if (z2) {
                CoroutineScheduler.m159569i().addAndGet(CoroutineScheduler.this, 4398046511104L);
            }
            if (workerState != newState) {
                this.state = newState;
            }
            return z2;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m150671d2 = {"Lkotlinx/coroutines/scheduling/CoroutineScheduler$WorkerState;", "", "<init>", "(Ljava/lang/String;I)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "f", "g", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public enum WorkerState {
        CPU_ACQUIRED,
        BLOCKING,
        PARKING,
        DORMANT,
        TERMINATED;


        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f182332i = EnumEntriesKt.m151454a(m159606a());
    }

    public CoroutineScheduler(int i3, int i4, long j3, String str) {
        this.corePoolSize = i3;
        this.maxPoolSize = i4;
        this.idleWorkerKeepAliveNs = j3;
        this.schedulerName = str;
        if (i3 < 1) {
            throw new IllegalArgumentException(("Core pool size " + i3 + " should be at least 1").toString());
        }
        if (i4 < i3) {
            throw new IllegalArgumentException(("Max pool size " + i4 + " should be greater than or equals to core pool size " + i3).toString());
        }
        if (i4 > 2097150) {
            throw new IllegalArgumentException(("Max pool size " + i4 + " should not exceed maximal supported number of threads 2097150").toString());
        }
        if (j3 <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j3 + " must be positive").toString());
        }
        this.globalCpuQueue = new GlobalQueue();
        this.globalBlockingQueue = new GlobalQueue();
        this.workers = new ResizableAtomicArray((i3 + 1) * 2);
        this.controlState$volatile = ((long) i3) << 42;
        this._isTerminated$volatile = 0;
    }

    /* JADX INFO: renamed from: J */
    private final boolean m159561J(long state) {
        if (RangesKt.m151903d(((int) (2097151 & state)) - ((int) ((state & 4398044413952L) >> 21)), 0) < this.corePoolSize) {
            int iM159566c = m159566c();
            if (iM159566c == 1 && this.corePoolSize > 1) {
                m159566c();
            }
            if (iM159566c > 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: K */
    static /* synthetic */ boolean m159562K(CoroutineScheduler coroutineScheduler, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            j3 = f182306l.get(coroutineScheduler);
        }
        return coroutineScheduler.m159561J(j3);
    }

    /* JADX INFO: renamed from: Q */
    private final boolean m159563Q() {
        Worker workerM159573n;
        do {
            workerM159573n = m159573n();
            if (workerM159573n == null) {
                return false;
            }
        } while (!Worker.f182317k.compareAndSet(workerM159573n, -1, 0));
        LockSupport.unpark(workerM159573n);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m159565b(Task task) {
        return task.taskContext.getTaskMode() == 1 ? this.globalBlockingQueue.m159459a(task) : this.globalCpuQueue.m159459a(task);
    }

    /* JADX INFO: renamed from: c */
    private final int m159566c() {
        synchronized (this.workers) {
            try {
                if (isTerminated()) {
                    return -1;
                }
                long j3 = f182306l.get(this);
                int i3 = (int) (j3 & 2097151);
                int iD = RangesKt.m151903d(i3 - ((int) ((j3 & 4398044413952L) >> 21)), 0);
                if (iD >= this.corePoolSize) {
                    return 0;
                }
                if (i3 >= this.maxPoolSize) {
                    return 0;
                }
                int i4 = ((int) (m159569i().get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.workers.m159498b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                Worker worker = new Worker(this, i4);
                this.workers.m159499c(i4, worker);
                if (i4 != ((int) (2097151 & f182306l.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = iD + 1;
                worker.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private final Worker m159567e() {
        Thread threadCurrentThread = Thread.currentThread();
        Worker worker = threadCurrentThread instanceof Worker ? (Worker) threadCurrentThread : null;
        if (worker == null || !Intrinsics.m151739e(CoroutineScheduler.this, this)) {
            return null;
        }
        return worker;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m159568h(CoroutineScheduler coroutineScheduler, Runnable runnable, TaskContext taskContext, boolean z2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            taskContext = TasksKt.f182359g;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        coroutineScheduler.m159577g(runnable, taskContext, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater m159569i() {
        return f182306l;
    }

    /* JADX INFO: renamed from: l */
    private final int m159572l(Worker worker) {
        Object nextParkedWorker = worker.getNextParkedWorker();
        while (nextParkedWorker != f182308n) {
            if (nextParkedWorker == null) {
                return 0;
            }
            Worker worker2 = (Worker) nextParkedWorker;
            int indexInArray = worker2.getIndexInArray();
            if (indexInArray != 0) {
                return indexInArray;
            }
            nextParkedWorker = worker2.getNextParkedWorker();
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    private final Worker m159573n() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f182305k;
        while (true) {
            long j3 = atomicLongFieldUpdater.get(this);
            Worker worker = (Worker) this.workers.m159498b((int) (2097151 & j3));
            if (worker == null) {
                return null;
            }
            long j4 = (2097152 + j3) & (-2097152);
            int iM159572l = m159572l(worker);
            if (iM159572l >= 0 && f182305k.compareAndSet(this, j3, ((long) iM159572l) | j4)) {
                worker.m159604r(f182308n);
                return worker;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private final void m159574v(long stateSnapshot, boolean skipUnpark) {
        if (skipUnpark || m159563Q() || m159561J(stateSnapshot)) {
            return;
        }
        m159563Q();
    }

    /* JADX INFO: renamed from: x */
    private final Task m159575x(Worker worker, Task task, boolean z2) {
        if (worker == null || worker.state == WorkerState.TERMINATED) {
            return task;
        }
        if (task.taskContext.getTaskMode() == 0 && worker.state == WorkerState.BLOCKING) {
            return task;
        }
        worker.mayHaveLocalTasks = true;
        return worker.localQueue.m159628a(task, z2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws InterruptedException {
        m159581t(10000L);
    }

    /* JADX INFO: renamed from: d */
    public final Task m159576d(Runnable block, TaskContext taskContext) {
        long jMo159612a = TasksKt.f182358f.mo159612a();
        if (!(block instanceof Task)) {
            return new TaskImpl(block, jMo159612a, taskContext);
        }
        Task task = (Task) block;
        task.submissionTime = jMo159612a;
        task.taskContext = taskContext;
        return task;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        m159568h(this, command, null, false, 6, null);
    }

    /* JADX INFO: renamed from: g */
    public final void m159577g(Runnable block, TaskContext taskContext, boolean tailDispatch) {
        AbstractTimeSource abstractTimeSource = AbstractTimeSourceKt.f180665a;
        if (abstractTimeSource != null) {
            abstractTimeSource.m158255d();
        }
        Task taskM159576d = m159576d(block, taskContext);
        boolean z2 = false;
        boolean z3 = taskM159576d.taskContext.getTaskMode() == 1;
        long jAddAndGet = z3 ? f182306l.addAndGet(this, 2097152L) : 0L;
        Worker workerM159567e = m159567e();
        Task taskM159575x = m159575x(workerM159567e, taskM159576d, tailDispatch);
        if (taskM159575x != null && !m159565b(taskM159575x)) {
            throw new RejectedExecutionException(this.schedulerName + " was terminated");
        }
        if (tailDispatch && workerM159567e != null) {
            z2 = true;
        }
        if (z3) {
            m159574v(jAddAndGet, z2);
        } else {
            if (z2) {
                return;
            }
            m159582w();
        }
    }

    public final boolean isTerminated() {
        return f182307m.get(this) != 0;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m159578q(Worker worker) {
        long j3;
        int indexInArray;
        if (worker.getNextParkedWorker() != f182308n) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f182305k;
        do {
            j3 = atomicLongFieldUpdater.get(this);
            indexInArray = worker.getIndexInArray();
            worker.m159604r(this.workers.m159498b((int) (2097151 & j3)));
        } while (!f182305k.compareAndSet(this, j3, ((2097152 + j3) & (-2097152)) | ((long) indexInArray)));
        return true;
    }

    /* JADX INFO: renamed from: r */
    public final void m159579r(Worker worker, int oldIndex, int newIndex) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f182305k;
        while (true) {
            long j3 = atomicLongFieldUpdater.get(this);
            int iM159572l = (int) (2097151 & j3);
            long j4 = (2097152 + j3) & (-2097152);
            if (iM159572l == oldIndex) {
                iM159572l = newIndex == 0 ? m159572l(worker) : newIndex;
            }
            if (iM159572l >= 0 && f182305k.compareAndSet(this, j3, j4 | ((long) iM159572l))) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m159580s(Task task) {
        AbstractTimeSource abstractTimeSource;
        try {
            task.run();
            abstractTimeSource = AbstractTimeSourceKt.f180665a;
            if (abstractTimeSource == null) {
                return;
            }
        } catch (Throwable th) {
            try {
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                abstractTimeSource = AbstractTimeSourceKt.f180665a;
                if (abstractTimeSource == null) {
                    return;
                }
            } catch (Throwable th2) {
                AbstractTimeSource abstractTimeSource2 = AbstractTimeSourceKt.f180665a;
                if (abstractTimeSource2 != null) {
                    abstractTimeSource2.m158256e();
                }
                throw th2;
            }
        }
        abstractTimeSource.m158256e();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: t */
    public final void m159581t(long timeout) throws InterruptedException {
        int i3;
        Task taskM159599g;
        if (f182307m.compareAndSet(this, 0, 1)) {
            Worker workerM159567e = m159567e();
            synchronized (this.workers) {
                i3 = (int) (m159569i().get(this) & 2097151);
            }
            if (1 <= i3) {
                int i4 = 1;
                while (true) {
                    Object objM159498b = this.workers.m159498b(i4);
                    Intrinsics.m151741g(objM159498b);
                    Worker worker = (Worker) objM159498b;
                    if (worker != workerM159567e) {
                        while (worker.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(worker);
                            worker.join(timeout);
                        }
                        worker.localQueue.m159630j(this.globalBlockingQueue);
                    }
                    if (i4 == i3) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            this.globalBlockingQueue.m159460b();
            this.globalCpuQueue.m159460b();
            while (true) {
                if (workerM159567e == null) {
                    taskM159599g = (Task) this.globalCpuQueue.m159462e();
                    if (taskM159599g == null && (taskM159599g = (Task) this.globalBlockingQueue.m159462e()) == null) {
                        break;
                    }
                } else {
                    taskM159599g = workerM159567e.m159599g(true);
                    if (taskM159599g == null) {
                        taskM159599g = (Task) this.globalCpuQueue.m159462e();
                        if (taskM159599g == null) {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
                m159580s(taskM159599g);
            }
            if (workerM159567e != null) {
                workerM159567e.m159605u(WorkerState.TERMINATED);
            }
            f182305k.set(this, 0L);
            f182306l.set(this, 0L);
        }
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        int iM159497a = this.workers.m159497a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < iM159497a; i8++) {
            Worker worker = (Worker) this.workers.m159498b(i8);
            if (worker != null) {
                int iM159629i = worker.localQueue.m159629i();
                int i9 = WhenMappings.f182316a[worker.state.ordinal()];
                if (i9 == 1) {
                    i5++;
                } else if (i9 == 2) {
                    i4++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iM159629i);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i9 == 3) {
                    i3++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iM159629i);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i9 == 4) {
                    i6++;
                    if (iM159629i > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iM159629i);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i9 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i7++;
                }
            }
        }
        long j3 = f182306l.get(this);
        return this.schedulerName + '@' + DebugStringsKt.m158421b(this) + "[Pool Size {core = " + this.corePoolSize + ", max = " + this.maxPoolSize + "}, Worker States {CPU = " + i3 + ", blocking = " + i4 + ", parked = " + i5 + ", dormant = " + i6 + ", terminated = " + i7 + "}, running workers queues = " + arrayList + ", global CPU queue size = " + this.globalCpuQueue.m159461c() + ", global blocking queue size = " + this.globalBlockingQueue.m159461c() + ", Control State {created workers= " + ((int) (2097151 & j3)) + ", blocking tasks = " + ((int) ((4398044413952L & j3) >> 21)) + ", CPUs acquired = " + (this.corePoolSize - ((int) ((9223367638808264704L & j3) >> 42))) + "}]";
    }

    /* JADX INFO: renamed from: w */
    public final void m159582w() {
        if (m159563Q() || m159562K(this, 0L, 1, null)) {
            return;
        }
        m159563Q();
    }
}
