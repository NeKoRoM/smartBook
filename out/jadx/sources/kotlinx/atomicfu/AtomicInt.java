package kotlinx.atomicfu;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u001fB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, m150671d2 = {"Lkotlinx/atomicfu/AtomicInt;", "", "", "value", "Lkotlinx/atomicfu/TraceBase;", "trace", "<init>", "(ILkotlinx/atomicfu/TraceBase;)V", "expect", "update", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)Z", "e", "(I)I", "delta", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "a", "g", "()I", "c", "", "toString", "()Ljava/lang/String;", "Lkotlinx/atomicfu/TraceBase;", "getTrace", "()Lkotlinx/atomicfu/TraceBase;", "I", "f", "h", "(I)V", "Companion", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AtomicInt {

    /* JADX INFO: renamed from: b */
    private static final Companion f180645b = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final AtomicIntegerFieldUpdater f180646c = AtomicIntegerFieldUpdater.newUpdater(AtomicInt.class, "value");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TraceBase trace;
    private volatile int value;

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lkotlinx/atomicfu/AtomicInt$Companion;", "", "()V", "FU", "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "Lkotlinx/atomicfu/AtomicInt;", "kotlin.jvm.PlatformType", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AtomicInt(int i3, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        this.trace = trace;
        this.value = i3;
    }

    /* JADX INFO: renamed from: a */
    public final int m158225a(int delta) {
        int iAddAndGet = f180646c.addAndGet(this, delta);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("addAndGet(" + delta + "):" + iAddAndGet);
        }
        return iAddAndGet;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m158226b(int expect, int update) {
        TraceBase traceBase;
        boolean zCompareAndSet = f180646c.compareAndSet(this, expect, update);
        if (zCompareAndSet && (traceBase = this.trace) != TraceBase.None.f180656a) {
            traceBase.mo158241a("CAS(" + expect + ", " + update + ')');
        }
        return zCompareAndSet;
    }

    /* JADX INFO: renamed from: c */
    public final int m158227c() {
        int iDecrementAndGet = f180646c.decrementAndGet(this);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("decAndGet():" + iDecrementAndGet);
        }
        return iDecrementAndGet;
    }

    /* JADX INFO: renamed from: d */
    public final int m158228d(int delta) {
        int andAdd = f180646c.getAndAdd(this, delta);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("getAndAdd(" + delta + "):" + andAdd);
        }
        return andAdd;
    }

    /* JADX INFO: renamed from: e */
    public final int m158229e(int value) {
        int andSet = f180646c.getAndSet(this, value);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("getAndSet(" + value + "):" + andSet);
        }
        return andSet;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: g */
    public final int m158231g() {
        int iIncrementAndGet = f180646c.incrementAndGet(this);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("incAndGet():" + iIncrementAndGet);
        }
        return iIncrementAndGet;
    }

    /* JADX INFO: renamed from: h */
    public final void m158232h(int i3) {
        this.value = i3;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("set(" + i3 + ')');
        }
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
