package kotlinx.coroutines.flow;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowKt;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.internal.Symbol;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\"\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00028\u00000\u00042\b\u0012\u0004\u0012\u00028\u00000\u00052\b\u0012\u0004\u0012\u00028\u00000\u0006:\u0001tB\u001f\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ9\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u001e2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00132\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J/\u0010.\u001a\u00020\u00132\u0006\u0010*\u001a\u00020\u00162\u0006\u0010+\u001a\u00020\u00162\u0006\u0010,\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0016H\u0002¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0002¢\u0006\u0004\b0\u0010\u0015J\u0019\u0010\u0001\u001a\u0004\u0018\u00010\u001a2\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0001\u00102J\u0017\u00103\u001a\u00020\u00162\u0006\u00101\u001a\u00020\u0003H\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u0004\u0018\u00010\u001a2\u0006\u00105\u001a\u00020\u0016H\u0002¢\u0006\u0004\b6\u00107J\u0018\u00108\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b8\u00109J3\u0010<\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001e2\u0014\u0010;\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001eH\u0002¢\u0006\u0004\b<\u0010=J\u001e\u0010A\u001a\u00020@2\f\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000>H\u0096@¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\bC\u0010\u0011J\u0018\u0010D\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00028\u0000H\u0096@¢\u0006\u0004\bD\u0010%J\u000f\u0010E\u001a\u00020\u0016H\u0000¢\u0006\u0004\bE\u0010FJ%\u0010H\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010:0\u001e2\u0006\u0010G\u001a\u00020\u0016H\u0000¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0003H\u0014¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u001e2\u0006\u0010L\u001a\u00020\u0007H\u0014¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0013H\u0016¢\u0006\u0004\bO\u0010\u0015J-\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00000S2\u0006\u0010Q\u001a\u00020P2\u0006\u0010R\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\bT\u0010UR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010WR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR \u0010]\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0016\u0010`\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010_R\u0016\u0010d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010WR\u0016\u0010f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010WR\u0014\u0010g\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b_\u0010FR\u0014\u0010j\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010l\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010m\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010FR\u0014\u0010o\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bn\u0010FR\u001a\u0010s\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\br\u0010\u0015\u001a\u0004\bp\u0010q¨\u0006u"}, m150671d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "", "replay", "bufferCapacity", "Lkotlinx/coroutines/channels/BufferOverflow;", "onBufferOverflow", "<init>", "(IILkotlinx/coroutines/channels/BufferOverflow;)V", "value", "", "Q", "(Ljava/lang/Object;)Z", "R", "", "D", "()V", "", "newHead", "A", "(J)V", "", "item", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/Object;)V", "", "curBuffer", "curSize", "newSize", "P", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "F", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "emitter", "x", "(Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;)V", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "U", "(JJJJ)V", "y", "slot", "(Lkotlinx/coroutines/flow/SharedFlowSlot;)Ljava/lang/Object;", "S", "(Lkotlinx/coroutines/flow/SharedFlowSlot;)J", "index", "L", "(J)Ljava/lang/Object;", "w", "(Lkotlinx/coroutines/flow/SharedFlowSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "resumesIn", "H", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "emit", "W", "()J", "oldIndex", "V", "(J)[Lkotlin/coroutines/Continuation;", "B", "()Lkotlinx/coroutines/flow/SharedFlowSlot;", "size", "C", "(I)[Lkotlinx/coroutines/flow/SharedFlowSlot;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/coroutines/CoroutineContext;", "context", "capacity", "Lkotlinx/coroutines/flow/Flow;", "a", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)Lkotlinx/coroutines/flow/Flow;", "g", "I", "h", "i", "Lkotlinx/coroutines/channels/BufferOverflow;", "j", "[Ljava/lang/Object;", "buffer", CampaignEx.JSON_KEY_AD_K, "J", "replayIndex", "l", "minCollectorIndex", "m", "bufferSize", C13832nb.f102296q, "queueSize", TtmlNode.TAG_HEAD, "N", "()I", "replaySize", "O", "totalSize", "bufferEndIndex", "M", "queueEndIndex", "K", "()Ljava/lang/Object;", "getLastReplayedLocked$annotations", "lastReplayedLocked", "Emitter", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class SharedFlowImpl<T> extends AbstractSharedFlow<SharedFlowSlot> implements MutableSharedFlow<T>, CancellableFlow<T>, FusibleFlow<T> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final int replay;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final int bufferCapacity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final BufferOverflow onBufferOverflow;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private Object[] buffer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private long replayIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private long minCollectorIndex;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private int bufferSize;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private int queueSize;

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B3\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "flow", "", "index", "", "value", "Lkotlin/coroutines/Continuation;", "", "cont", "<init>", "(Lkotlinx/coroutines/flow/SharedFlowImpl;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlinx/coroutines/flow/SharedFlowImpl;", "c", "J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Object;", "f", "Lkotlin/coroutines/Continuation;", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    private static final class Emitter implements DisposableHandle {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final SharedFlowImpl flow;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public long index;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Object value;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final Continuation cont;

        public Emitter(SharedFlowImpl sharedFlowImpl, long j3, Object obj, Continuation continuation) {
            this.flow = sharedFlowImpl;
            this.index = j3;
            this.value = obj;
            this.cont = continuation;
        }

        @Override // kotlinx.coroutines.DisposableHandle
        public void dispose() {
            this.flow.m159272x(this);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f181993a;

        static {
            int[] iArr = new int[BufferOverflow.values().length];
            try {
                iArr[BufferOverflow.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BufferOverflow.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f181993a = iArr;
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.flow.SharedFlowImpl$collect$1 */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "kotlinx.coroutines.flow.SharedFlowImpl", m151441f = "SharedFlow.kt", m151442l = {387, 394, 397}, m151443m = "collect$suspendImpl")
    static final class C252071<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: l */
        Object f181994l;

        /* JADX INFO: renamed from: m */
        Object f181995m;

        /* JADX INFO: renamed from: n */
        Object f181996n;

        /* JADX INFO: renamed from: o */
        Object f181997o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f181998p;

        /* JADX INFO: renamed from: r */
        int f182000r;

        C252071(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.f181998p = obj;
            this.f182000r |= Integer.MIN_VALUE;
            return SharedFlowImpl.m159274z(SharedFlowImpl.this, null, this);
        }
    }

    public SharedFlowImpl(int i3, int i4, BufferOverflow bufferOverflow) {
        this.replay = i3;
        this.bufferCapacity = i4;
        this.onBufferOverflow = bufferOverflow;
    }

    /* JADX INFO: renamed from: A */
    private final void m159243A(long newHead) {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        if (((AbstractSharedFlow) this).nCollectors != 0 && (abstractSharedFlowSlotArr = ((AbstractSharedFlow) this).slots) != null) {
            for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                if (abstractSharedFlowSlot != null) {
                    SharedFlowSlot sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot;
                    long j3 = sharedFlowSlot.index;
                    if (j3 >= 0 && j3 < newHead) {
                        sharedFlowSlot.index = newHead;
                    }
                }
            }
        }
        this.minCollectorIndex = newHead;
    }

    /* JADX INFO: renamed from: D */
    private final void m159244D() {
        Object[] objArr = this.buffer;
        Intrinsics.m151741g(objArr);
        SharedFlowKt.m159288g(objArr, m159250J(), null);
        this.bufferSize--;
        long jM159250J = m159250J() + 1;
        if (this.replayIndex < jM159250J) {
            this.replayIndex = jM159250J;
        }
        if (this.minCollectorIndex < jM159250J) {
            m159243A(jM159250J);
        }
    }

    /* JADX INFO: renamed from: E */
    static /* synthetic */ Object m159245E(SharedFlowImpl sharedFlowImpl, Object obj, Continuation continuation) {
        Object objM159246F;
        return (!sharedFlowImpl.mo159240c(obj) && (objM159246F = sharedFlowImpl.m159246F(obj, continuation)) == IntrinsicsKt.m151432f()) ? objM159246F : Unit.f175455a;
    }

    /* JADX INFO: renamed from: F */
    private final Object m159246F(Object obj, Continuation continuation) {
        Continuation[] continuationArrM159248H;
        Emitter emitter;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        Continuation[] continuationArrM159248H2 = AbstractSharedFlowKt.f182064a;
        synchronized (this) {
            try {
                if (m159256Q(obj)) {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m150685b(Unit.f175455a));
                    continuationArrM159248H = m159248H(continuationArrM159248H2);
                    emitter = null;
                } else {
                    Emitter emitter2 = new Emitter(this, ((long) m159254O()) + m159250J(), obj, cancellableContinuationImpl);
                    m159247G(emitter2);
                    this.queueSize++;
                    if (this.bufferCapacity == 0) {
                        continuationArrM159248H2 = m159248H(continuationArrM159248H2);
                    }
                    continuationArrM159248H = continuationArrM159248H2;
                    emitter = emitter2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (emitter != null) {
            CancellableContinuationKt.m158347a(cancellableContinuationImpl, emitter);
        }
        for (Continuation continuation2 : continuationArrM159248H) {
            if (continuation2 != null) {
                Result.Companion companion2 = Result.INSTANCE;
                continuation2.resumeWith(Result.m150685b(Unit.f175455a));
            }
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public final void m159247G(Object item) {
        int iM159254O = m159254O();
        Object[] objArrM159255P = this.buffer;
        if (objArrM159255P == null) {
            objArrM159255P = m159255P(null, 0, 2);
        } else if (iM159254O >= objArrM159255P.length) {
            objArrM159255P = m159255P(objArrM159255P, iM159254O, objArrM159255P.length * 2);
        }
        SharedFlowKt.m159288g(objArrM159255P, m159250J() + ((long) iM159254O), item);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [kotlin.coroutines.Continuation[]] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX INFO: renamed from: H */
    public final Continuation[] m159248H(Continuation[] resumesIn) {
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        SharedFlowSlot sharedFlowSlot;
        Continuation continuation;
        int length = resumesIn.length;
        if (((AbstractSharedFlow) this).nCollectors != 0 && (abstractSharedFlowSlotArr = ((AbstractSharedFlow) this).slots) != null) {
            int length2 = abstractSharedFlowSlotArr.length;
            int i3 = 0;
            resumesIn = resumesIn;
            while (i3 < length2) {
                AbstractSharedFlowSlot abstractSharedFlowSlot = abstractSharedFlowSlotArr[i3];
                if (abstractSharedFlowSlot != null && (continuation = (sharedFlowSlot = (SharedFlowSlot) abstractSharedFlowSlot).cont) != null && m159258S(sharedFlowSlot) >= 0) {
                    int length3 = resumesIn.length;
                    resumesIn = resumesIn;
                    if (length >= length3) {
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) resumesIn, Math.max(2, resumesIn.length * 2));
                        Intrinsics.m151743i(objArrCopyOf, "copyOf(...)");
                        resumesIn = objArrCopyOf;
                    }
                    ((Continuation[]) resumesIn)[length] = continuation;
                    sharedFlowSlot.cont = null;
                    length++;
                }
                i3++;
                resumesIn = resumesIn;
            }
        }
        return (Continuation[]) resumesIn;
    }

    /* JADX INFO: renamed from: I */
    private final long m159249I() {
        return m159250J() + ((long) this.bufferSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final long m159250J() {
        return Math.min(this.minCollectorIndex, this.replayIndex);
    }

    /* JADX INFO: renamed from: L */
    private final Object m159251L(long index) {
        Object[] objArr = this.buffer;
        Intrinsics.m151741g(objArr);
        Object objM159287f = SharedFlowKt.m159287f(objArr, index);
        return objM159287f instanceof Emitter ? ((Emitter) objM159287f).value : objM159287f;
    }

    /* JADX INFO: renamed from: M */
    private final long m159252M() {
        return m159250J() + ((long) this.bufferSize) + ((long) this.queueSize);
    }

    /* JADX INFO: renamed from: N */
    private final int m159253N() {
        return (int) ((m159250J() + ((long) this.bufferSize)) - this.replayIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public final int m159254O() {
        return this.bufferSize + this.queueSize;
    }

    /* JADX INFO: renamed from: P */
    private final Object[] m159255P(Object[] curBuffer, int curSize, int newSize) {
        if (newSize <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr = new Object[newSize];
        this.buffer = objArr;
        if (curBuffer == null) {
            return objArr;
        }
        long jM159250J = m159250J();
        for (int i3 = 0; i3 < curSize; i3++) {
            long j3 = ((long) i3) + jM159250J;
            SharedFlowKt.m159288g(objArr, j3, SharedFlowKt.m159287f(curBuffer, j3));
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final boolean m159256Q(Object value) {
        if (getNCollectors() == 0) {
            return m159257R(value);
        }
        if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            int i3 = WhenMappings.f181993a[this.onBufferOverflow.ordinal()];
            if (i3 == 1) {
                return false;
            }
            if (i3 == 2) {
                return true;
            }
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
        }
        m159247G(value);
        int i4 = this.bufferSize + 1;
        this.bufferSize = i4;
        if (i4 > this.bufferCapacity) {
            m159244D();
        }
        if (m159253N() > this.replay) {
            m159260U(this.replayIndex + 1, this.minCollectorIndex, m159249I(), m159252M());
        }
        return true;
    }

    /* JADX INFO: renamed from: R */
    private final boolean m159257R(Object value) {
        if (this.replay == 0) {
            return true;
        }
        m159247G(value);
        int i3 = this.bufferSize + 1;
        this.bufferSize = i3;
        if (i3 > this.replay) {
            m159244D();
        }
        this.minCollectorIndex = m159250J() + ((long) this.bufferSize);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final long m159258S(SharedFlowSlot slot) {
        long j3 = slot.index;
        if (j3 < m159249I()) {
            return j3;
        }
        if (this.bufferCapacity <= 0 && j3 <= m159250J() && this.queueSize != 0) {
            return j3;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: T */
    private final Object m159259T(SharedFlowSlot slot) {
        Object obj;
        Continuation[] continuationArrM159278V = AbstractSharedFlowKt.f182064a;
        synchronized (this) {
            try {
                long jM159258S = m159258S(slot);
                if (jM159258S < 0) {
                    obj = SharedFlowKt.f182001a;
                } else {
                    long j3 = slot.index;
                    Object objM159251L = m159251L(jM159258S);
                    slot.index = jM159258S + 1;
                    continuationArrM159278V = m159278V(j3);
                    obj = objM159251L;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Continuation continuation : continuationArrM159278V) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m150685b(Unit.f175455a));
            }
        }
        return obj;
    }

    /* JADX INFO: renamed from: U */
    private final void m159260U(long newReplayIndex, long newMinCollectorIndex, long newBufferEndIndex, long newQueueEndIndex) {
        long jMin = Math.min(newMinCollectorIndex, newReplayIndex);
        for (long jM159250J = m159250J(); jM159250J < jMin; jM159250J++) {
            Object[] objArr = this.buffer;
            Intrinsics.m151741g(objArr);
            SharedFlowKt.m159288g(objArr, jM159250J, null);
        }
        this.replayIndex = newReplayIndex;
        this.minCollectorIndex = newMinCollectorIndex;
        this.bufferSize = (int) (newBufferEndIndex - jMin);
        this.queueSize = (int) (newQueueEndIndex - newBufferEndIndex);
    }

    /* JADX INFO: renamed from: w */
    private final Object m159271w(SharedFlowSlot sharedFlowSlot, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        synchronized (this) {
            try {
                if (m159258S(sharedFlowSlot) < 0) {
                    sharedFlowSlot.cont = cancellableContinuationImpl;
                } else {
                    Result.Companion companion = Result.INSTANCE;
                    cancellableContinuationImpl.resumeWith(Result.m150685b(Unit.f175455a));
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m159272x(Emitter emitter) {
        synchronized (this) {
            if (emitter.index < m159250J()) {
                return;
            }
            Object[] objArr = this.buffer;
            Intrinsics.m151741g(objArr);
            if (SharedFlowKt.m159287f(objArr, emitter.index) != emitter) {
                return;
            }
            SharedFlowKt.m159288g(objArr, emitter.index, SharedFlowKt.f182001a);
            m159273y();
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: y */
    private final void m159273y() {
        if (this.bufferCapacity != 0 || this.queueSize > 1) {
            Object[] objArr = this.buffer;
            Intrinsics.m151741g(objArr);
            while (this.queueSize > 0 && SharedFlowKt.m159287f(objArr, (m159250J() + ((long) m159254O())) - 1) == SharedFlowKt.f182001a) {
                this.queueSize--;
                SharedFlowKt.m159288g(objArr, m159250J() + ((long) m159254O()), null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: z */
    static /* synthetic */ Object m159274z(SharedFlowImpl sharedFlowImpl, FlowCollector flowCollector, Continuation continuation) throws Throwable {
        C252071 c252071;
        SharedFlowImpl sharedFlowImpl2;
        Throwable th;
        SharedFlowSlot sharedFlowSlot;
        FlowCollector flowCollector2;
        Job job;
        if (continuation instanceof C252071) {
            c252071 = (C252071) continuation;
            int i3 = c252071.f182000r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c252071.f182000r = i3 - Integer.MIN_VALUE;
            } else {
                c252071 = new C252071(continuation);
            }
        } else {
            c252071 = new C252071(continuation);
        }
        Object obj = c252071.f181998p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = c252071.f182000r;
        if (i4 != 0) {
            if (i4 == 1) {
                sharedFlowSlot = (SharedFlowSlot) c252071.f181996n;
                FlowCollector flowCollector3 = (FlowCollector) c252071.f181995m;
                SharedFlowImpl sharedFlowImpl3 = (SharedFlowImpl) c252071.f181994l;
                try {
                    ResultKt.m150695b(obj);
                    flowCollector2 = flowCollector3;
                    sharedFlowImpl = sharedFlowImpl3;
                    try {
                        job = (Job) c252071.getF175397b().get(Job.INSTANCE);
                    } catch (Throwable th2) {
                        sharedFlowImpl2 = sharedFlowImpl;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sharedFlowImpl2 = sharedFlowImpl3;
                }
            } else {
                if (i4 != 2 && i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Job job2 = (Job) c252071.f181997o;
                sharedFlowSlot = (SharedFlowSlot) c252071.f181996n;
                FlowCollector flowCollector4 = (FlowCollector) c252071.f181995m;
                sharedFlowImpl2 = (SharedFlowImpl) c252071.f181994l;
                try {
                    ResultKt.m150695b(obj);
                    flowCollector2 = flowCollector4;
                    job = job2;
                    sharedFlowImpl = sharedFlowImpl2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            sharedFlowImpl2.m159323j(sharedFlowSlot);
            throw th;
        }
        ResultKt.m150695b(obj);
        SharedFlowSlot sharedFlowSlot2 = (SharedFlowSlot) sharedFlowImpl.m159322g();
        try {
            if (flowCollector instanceof SubscribedFlowCollector) {
                c252071.f181994l = sharedFlowImpl;
                c252071.f181995m = flowCollector;
                c252071.f181996n = sharedFlowSlot2;
                c252071.f182000r = 1;
                if (((SubscribedFlowCollector) flowCollector).m159318a(c252071) == objF) {
                    return objF;
                }
            }
            flowCollector2 = flowCollector;
            sharedFlowSlot = sharedFlowSlot2;
            job = (Job) c252071.getF175397b().get(Job.INSTANCE);
        } catch (Throwable th5) {
            sharedFlowImpl2 = sharedFlowImpl;
            th = th5;
            sharedFlowSlot = sharedFlowSlot2;
        }
        while (true) {
            Object objM159259T = sharedFlowImpl.m159259T(sharedFlowSlot);
            if (objM159259T == SharedFlowKt.f182001a) {
                c252071.f181994l = sharedFlowImpl;
                c252071.f181995m = flowCollector2;
                c252071.f181996n = sharedFlowSlot;
                c252071.f181997o = job;
                c252071.f182000r = 2;
                if (sharedFlowImpl.m159271w(sharedFlowSlot, c252071) == objF) {
                    return objF;
                }
            } else {
                if (job != null) {
                    JobKt.m158534m(job);
                }
                c252071.f181994l = sharedFlowImpl;
                c252071.f181995m = flowCollector2;
                c252071.f181996n = sharedFlowSlot;
                c252071.f181997o = job;
                c252071.f182000r = 3;
                if (flowCollector2.emit(objM159259T, c252071) == objF) {
                    return objF;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public SharedFlowSlot mo159280h() {
        return new SharedFlowSlot();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.coroutines.flow.internal.AbstractSharedFlow
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public SharedFlowSlot[] mo159281i(int size) {
        return new SharedFlowSlot[size];
    }

    /* JADX INFO: renamed from: K */
    protected final Object m159277K() {
        Object[] objArr = this.buffer;
        Intrinsics.m151741g(objArr);
        return SharedFlowKt.m159287f(objArr, (this.replayIndex + ((long) m159253N())) - 1);
    }

    /* JADX INFO: renamed from: V */
    public final Continuation[] m159278V(long oldIndex) {
        long j3;
        long j4;
        long j5;
        AbstractSharedFlowSlot[] abstractSharedFlowSlotArr;
        if (oldIndex > this.minCollectorIndex) {
            return AbstractSharedFlowKt.f182064a;
        }
        long jM159250J = m159250J();
        long j6 = ((long) this.bufferSize) + jM159250J;
        if (this.bufferCapacity == 0 && this.queueSize > 0) {
            j6++;
        }
        if (((AbstractSharedFlow) this).nCollectors != 0 && (abstractSharedFlowSlotArr = ((AbstractSharedFlow) this).slots) != null) {
            for (AbstractSharedFlowSlot abstractSharedFlowSlot : abstractSharedFlowSlotArr) {
                if (abstractSharedFlowSlot != null) {
                    long j7 = ((SharedFlowSlot) abstractSharedFlowSlot).index;
                    if (j7 >= 0 && j7 < j6) {
                        j6 = j7;
                    }
                }
            }
        }
        if (j6 <= this.minCollectorIndex) {
            return AbstractSharedFlowKt.f182064a;
        }
        long jM159249I = m159249I();
        int iMin = getNCollectors() > 0 ? Math.min(this.queueSize, this.bufferCapacity - ((int) (jM159249I - j6))) : this.queueSize;
        Continuation[] continuationArr = AbstractSharedFlowKt.f182064a;
        long j8 = ((long) this.queueSize) + jM159249I;
        if (iMin > 0) {
            continuationArr = new Continuation[iMin];
            Object[] objArr = this.buffer;
            Intrinsics.m151741g(objArr);
            long j9 = jM159249I;
            int i3 = 0;
            while (true) {
                if (jM159249I >= j8) {
                    j3 = j6;
                    j4 = j8;
                    break;
                }
                Object objM159287f = SharedFlowKt.m159287f(objArr, jM159249I);
                j3 = j6;
                Symbol symbol = SharedFlowKt.f182001a;
                if (objM159287f != symbol) {
                    Intrinsics.m151742h(objM159287f, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    Emitter emitter = (Emitter) objM159287f;
                    int i4 = i3 + 1;
                    j4 = j8;
                    continuationArr[i3] = emitter.cont;
                    SharedFlowKt.m159288g(objArr, jM159249I, symbol);
                    SharedFlowKt.m159288g(objArr, j9, emitter.value);
                    j5 = 1;
                    j9++;
                    if (i4 >= iMin) {
                        break;
                    }
                    i3 = i4;
                } else {
                    j4 = j8;
                    j5 = 1;
                }
                jM159249I += j5;
                j6 = j3;
                j8 = j4;
            }
            jM159249I = j9;
        } else {
            j3 = j6;
            j4 = j8;
        }
        int i5 = (int) (jM159249I - jM159250J);
        long j10 = getNCollectors() == 0 ? jM159249I : j3;
        long jMax = Math.max(this.replayIndex, jM159249I - ((long) Math.min(this.replay, i5)));
        if (this.bufferCapacity == 0 && jMax < j4) {
            Object[] objArr2 = this.buffer;
            Intrinsics.m151741g(objArr2);
            if (Intrinsics.m151739e(SharedFlowKt.m159287f(objArr2, jMax), SharedFlowKt.f182001a)) {
                jM159249I++;
                jMax++;
            }
        }
        m159260U(jMax, j10, jM159249I, j4);
        m159273y();
        return !(continuationArr.length == 0) ? m159248H(continuationArr) : continuationArr;
    }

    /* JADX INFO: renamed from: W */
    public final long m159279W() {
        long j3 = this.replayIndex;
        if (j3 < this.minCollectorIndex) {
            this.minCollectorIndex = j3;
        }
        return j3;
    }

    @Override // kotlinx.coroutines.flow.internal.FusibleFlow
    /* JADX INFO: renamed from: a */
    public Flow mo159242a(CoroutineContext context, int capacity, BufferOverflow onBufferOverflow) {
        return SharedFlowKt.m159286e(this, context, capacity, onBufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    /* JADX INFO: renamed from: b */
    public void mo159239b() {
        synchronized (this) {
            m159260U(m159249I(), this.minCollectorIndex, m159249I(), m159252M());
            Unit unit = Unit.f175455a;
        }
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow
    /* JADX INFO: renamed from: c */
    public boolean mo159240c(Object value) {
        int i3;
        boolean z2;
        Continuation[] continuationArrM159248H = AbstractSharedFlowKt.f182064a;
        synchronized (this) {
            if (m159256Q(value)) {
                continuationArrM159248H = m159248H(continuationArrM159248H);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        for (Continuation continuation : continuationArrM159248H) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m150685b(Unit.f175455a));
            }
        }
        return z2;
    }

    @Override // kotlinx.coroutines.flow.SharedFlow, kotlinx.coroutines.flow.Flow
    public Object collect(FlowCollector flowCollector, Continuation continuation) {
        return m159274z(this, flowCollector, continuation);
    }

    @Override // kotlinx.coroutines.flow.MutableSharedFlow, kotlinx.coroutines.flow.FlowCollector
    public Object emit(Object obj, Continuation continuation) {
        return m159245E(this, obj, continuation);
    }
}
