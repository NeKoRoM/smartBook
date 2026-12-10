package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractC1864a;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import io.ktor.utils.p391io.pool.AbstractC24756a;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.Waiter;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.selects.SelectInstance;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\rH\u0005¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0015\u001a\u00020\n2\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0019\u0010\fJ\u000f\u0010\u001a\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b \u0010\tJ\u0013\u0010!\u001a\u00020\u0007*\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R,\u0010*\u001a\u001a\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\n0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010,\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001bR\u0011\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004R\u000b\u00101\u001a\u0002008\u0002X\u0082\u0004R\u0011\u00102\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004R\u000b\u00103\u001a\u0002008\u0002X\u0082\u0004R\u000b\u00105\u001a\u0002048\u0002X\u0082\u0004¨\u00066"}, m150671d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "Lkotlinx/coroutines/sync/Semaphore;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "v", "()Z", "", "c", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/CancellableContinuation;", "waiter", "h", "(Lkotlinx/coroutines/CancellableContinuation;)V", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "", "ignoredParam", "t", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", "release", "()V", "j", "m", "()I", "l", "Lkotlinx/coroutines/Waiter;", CampaignEx.JSON_KEY_AD_K, "(Lkotlinx/coroutines/Waiter;)Z", "x", "w", "(Ljava/lang/Object;)Z", "a", "I", "Lkotlin/Function3;", "", "Lkotlin/coroutines/CoroutineContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function3;", "onCancellationRelease", C13832nb.f102296q, "availablePermits", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/sync/SemaphoreSegment;", TtmlNode.TAG_HEAD, "Lkotlinx/atomicfu/AtomicLong;", "deqIdx", "tail", "enqIdx", "Lkotlinx/atomicfu/AtomicInt;", "_availablePermits", "kotlinx-coroutines-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class SemaphoreImpl implements Semaphore {

    /* JADX INFO: renamed from: c */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182455c = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: d */
    private static final /* synthetic */ AtomicLongFieldUpdater f182456d = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "deqIdx$volatile");

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f182457e = AtomicReferenceFieldUpdater.newUpdater(SemaphoreImpl.class, Object.class, "tail$volatile");

    /* JADX INFO: renamed from: f */
    private static final /* synthetic */ AtomicLongFieldUpdater f182458f = AtomicLongFieldUpdater.newUpdater(SemaphoreImpl.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: g */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f182459g = AtomicIntegerFieldUpdater.newUpdater(SemaphoreImpl.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int permits;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function3 onCancellationRelease;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public SemaphoreImpl(int i3, int i4) {
        this.permits = i3;
        if (i3 <= 0) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i3).toString());
        }
        if (i4 < 0 || i4 > i3) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i3).toString());
        }
        SemaphoreSegment semaphoreSegment = new SemaphoreSegment(0L, null, 2);
        this.head$volatile = semaphoreSegment;
        this.tail$volatile = semaphoreSegment;
        this._availablePermits$volatile = i3 - i4;
        this.onCancellationRelease = new Function3() { // from class: kotlinx.coroutines.sync.e
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return SemaphoreImpl.m159751u(this.f182482b, (Throwable) obj, (Unit) obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ Object m159741i(SemaphoreImpl semaphoreImpl, Continuation continuation) {
        Object objM159742j;
        return (semaphoreImpl.m159745m() <= 0 && (objM159742j = semaphoreImpl.m159742j(continuation)) == IntrinsicsKt.m151432f()) ? objM159742j : Unit.f175455a;
    }

    /* JADX INFO: renamed from: j */
    private final Object m159742j(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImplM158348b = CancellableContinuationKt.m158348b(IntrinsicsKt.m151429c(continuation));
        try {
            if (!m159743k(cancellableContinuationImplM158348b)) {
                m159754h(cancellableContinuationImplM158348b);
            }
            Object objM158345v = cancellableContinuationImplM158348b.m158345v();
            if (objM158345v == IntrinsicsKt.m151432f()) {
                DebugProbesKt.m151451c(continuation);
            }
            return objM158345v == IntrinsicsKt.m151432f() ? objM158345v : Unit.f175455a;
        } catch (Throwable th) {
            cancellableContinuationImplM158348b.m158332L();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final boolean m159743k(Waiter waiter) {
        Object objM159376c;
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) f182457e.get(this);
        long andIncrement = f182458f.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.f182462b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182457e;
        long j3 = andIncrement / ((long) SemaphoreKt.f182469f);
        loop0: while (true) {
            objM159376c = ConcurrentLinkedListKt.m159376c(semaphoreSegment, j3, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (!SegmentOrClosed.m159508e(objM159376c)) {
                Segment segmentM159506c = SegmentOrClosed.m159506c(objM159376c);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM159506c.id) {
                        break loop0;
                    }
                    if (!segmentM159506c.m159503u()) {
                        break;
                    }
                    if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, segment, segmentM159506c)) {
                        if (!segment.m159501p()) {
                            break loop0;
                        }
                        segment.m159389n();
                        break loop0;
                    }
                    if (segmentM159506c.m159501p()) {
                        segmentM159506c.m159389n();
                    }
                }
            } else {
                break;
            }
        }
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m159506c(objM159376c);
        int i3 = (int) (andIncrement % ((long) SemaphoreKt.f182469f));
        if (AbstractC24756a.m149191a(semaphoreSegment2.getF182474g(), i3, null, waiter)) {
            waiter.mo158336b(semaphoreSegment2, i3);
            return true;
        }
        if (!AbstractC24756a.m149191a(semaphoreSegment2.getF182474g(), i3, SemaphoreKt.f182465b, SemaphoreKt.f182466c)) {
            return false;
        }
        if (waiter instanceof CancellableContinuation) {
            Intrinsics.m151742h(waiter, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            ((CancellableContinuation) waiter).mo158296I(Unit.f175455a, this.onCancellationRelease);
        } else {
            if (!(waiter instanceof SelectInstance)) {
                throw new IllegalStateException(("unexpected: " + waiter).toString());
            }
            ((SelectInstance) waiter).mo159667d(Unit.f175455a);
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private final void m159744l() {
        int i3;
        do {
            i3 = f182459g.get(this);
            if (i3 <= this.permits) {
                return;
            }
        } while (!f182459g.compareAndSet(this, i3, this.permits));
    }

    /* JADX INFO: renamed from: m */
    private final int m159745m() {
        int andDecrement;
        do {
            andDecrement = f182459g.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Unit m159751u(SemaphoreImpl semaphoreImpl, Throwable th, Unit unit, CoroutineContext coroutineContext) {
        semaphoreImpl.release();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: w */
    private final boolean m159752w(Object obj) {
        if (!(obj instanceof CancellableContinuation)) {
            if (obj instanceof SelectInstance) {
                return ((SelectInstance) obj).mo159669f(this, Unit.f175455a);
            }
            throw new IllegalStateException(("unexpected: " + obj).toString());
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
        CancellableContinuation cancellableContinuation = (CancellableContinuation) obj;
        Object objMo158301a0 = cancellableContinuation.mo158301a0(Unit.f175455a, null, this.onCancellationRelease);
        if (objMo158301a0 == null) {
            return false;
        }
        cancellableContinuation.mo158297M(objMo158301a0);
        return true;
    }

    /* JADX INFO: renamed from: x */
    private final boolean m159753x() {
        Object objM159376c;
        SemaphoreSegment semaphoreSegment = (SemaphoreSegment) f182455c.get(this);
        long andIncrement = f182456d.getAndIncrement(this);
        long j3 = andIncrement / ((long) SemaphoreKt.f182469f);
        SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.f182463b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f182455c;
        loop0: while (true) {
            objM159376c = ConcurrentLinkedListKt.m159376c(semaphoreSegment, j3, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (SegmentOrClosed.m159508e(objM159376c)) {
                break;
            }
            Segment segmentM159506c = SegmentOrClosed.m159506c(objM159376c);
            while (true) {
                Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                if (segment.id >= segmentM159506c.id) {
                    break loop0;
                }
                if (!segmentM159506c.m159503u()) {
                    break;
                }
                if (AbstractC1864a.m23946a(atomicReferenceFieldUpdater, this, segment, segmentM159506c)) {
                    if (!segment.m159501p()) {
                        break loop0;
                    }
                    segment.m159389n();
                    break loop0;
                }
                if (segmentM159506c.m159501p()) {
                    segmentM159506c.m159389n();
                }
            }
        }
        SemaphoreSegment semaphoreSegment2 = (SemaphoreSegment) SegmentOrClosed.m159506c(objM159376c);
        semaphoreSegment2.m159383b();
        if (semaphoreSegment2.id > j3) {
            return false;
        }
        int i3 = (int) (andIncrement % ((long) SemaphoreKt.f182469f));
        Object andSet = semaphoreSegment2.getF182474g().getAndSet(i3, SemaphoreKt.f182465b);
        if (andSet != null) {
            if (andSet == SemaphoreKt.f182468e) {
                return false;
            }
            return m159752w(andSet);
        }
        int i4 = SemaphoreKt.f182464a;
        for (int i5 = 0; i5 < i4; i5++) {
            if (semaphoreSegment2.getF182474g().get(i3) == SemaphoreKt.f182466c) {
                return true;
            }
        }
        return !AbstractC24756a.m149191a(semaphoreSegment2.getF182474g(), i3, SemaphoreKt.f182465b, SemaphoreKt.f182467d);
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    /* JADX INFO: renamed from: c */
    public Object mo159738c(Continuation continuation) {
        return m159741i(this, continuation);
    }

    /* JADX INFO: renamed from: h */
    protected final void m159754h(CancellableContinuation waiter) {
        while (m159745m() <= 0) {
            Intrinsics.m151742h(waiter, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m159743k((Waiter) waiter)) {
                return;
            }
        }
        waiter.mo158296I(Unit.f175455a, this.onCancellationRelease);
    }

    /* JADX INFO: renamed from: n */
    public int m159755n() {
        return Math.max(f182459g.get(this), 0);
    }

    @Override // kotlinx.coroutines.sync.Semaphore
    public void release() {
        do {
            int andIncrement = f182459g.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                m159744l();
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!m159753x());
    }

    /* JADX INFO: renamed from: t */
    protected final void m159756t(SelectInstance select, Object ignoredParam) {
        while (m159745m() <= 0) {
            Intrinsics.m151742h(select, "null cannot be cast to non-null type kotlinx.coroutines.Waiter");
            if (m159743k((Waiter) select)) {
                return;
            }
        }
        select.mo159667d(Unit.f175455a);
    }

    /* JADX INFO: renamed from: v */
    public boolean m159757v() {
        while (true) {
            int i3 = f182459g.get(this);
            if (i3 > this.permits) {
                m159744l();
            } else {
                if (i3 <= 0) {
                    return false;
                }
                if (f182459g.compareAndSet(this, i3, i3 - 1)) {
                    return true;
                }
            }
        }
    }
}
