package kotlinx.atomicfu;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000b2\u00020\u0001:\u0001\u001bB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Lkotlinx/atomicfu/AtomicLong;", "", "", "value", "Lkotlinx/atomicfu/TraceBase;", "trace", "<init>", "(JLkotlinx/atomicfu/TraceBase;)V", "expect", "update", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(JJ)Z", "delta", "a", "(J)J", "", "toString", "()Ljava/lang/String;", "Lkotlinx/atomicfu/TraceBase;", "getTrace", "()Lkotlinx/atomicfu/TraceBase;", "J", "c", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(J)V", "Companion", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AtomicLong {

    /* JADX INFO: renamed from: b */
    private static final Companion f180648b = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final AtomicLongFieldUpdater f180649c = AtomicLongFieldUpdater.newUpdater(AtomicLong.class, "value");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TraceBase trace;
    private volatile long value;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lkotlinx/atomicfu/AtomicLong$Companion;", "", "()V", "FU", "Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;", "Lkotlinx/atomicfu/AtomicLong;", "kotlin.jvm.PlatformType", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AtomicLong(long j3, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        this.trace = trace;
        this.value = j3;
    }

    /* JADX INFO: renamed from: a */
    public final long m158233a(long delta) {
        long jAddAndGet = f180649c.addAndGet(this, delta);
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("addAndGet(" + delta + "):" + jAddAndGet);
        }
        return jAddAndGet;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m158234b(long expect, long update) {
        TraceBase traceBase;
        boolean zCompareAndSet = f180649c.compareAndSet(this, expect, update);
        if (zCompareAndSet && (traceBase = this.trace) != TraceBase.None.f180656a) {
            traceBase.mo158241a("CAS(" + expect + ", " + update + ')');
        }
        return zCompareAndSet;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: d */
    public final void m158236d(long j3) {
        this.value = j3;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("set(" + j3 + ')');
        }
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
