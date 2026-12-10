package kotlinx.atomicfu;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00162\u00020\u0001:\u0001\u001aB\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m150671d2 = {"Lkotlinx/atomicfu/AtomicBoolean;", "", "", "v", "Lkotlinx/atomicfu/TraceBase;", "trace", "<init>", "(ZLkotlinx/atomicfu/TraceBase;)V", "expect", "update", "a", "(ZZ)Z", "", "toString", "()Ljava/lang/String;", "Lkotlinx/atomicfu/TraceBase;", "getTrace", "()Lkotlinx/atomicfu/TraceBase;", "", "_value", "I", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Z", "c", "(Z)V", "Companion", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AtomicBoolean {

    /* JADX INFO: renamed from: b */
    private static final Companion f180642b = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final AtomicIntegerFieldUpdater f180643c = AtomicIntegerFieldUpdater.newUpdater(AtomicBoolean.class, "_value");
    private volatile int _value;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final TraceBase trace;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R2\u0010\u0003\u001a&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Lkotlinx/atomicfu/AtomicBoolean$Companion;", "", "()V", "FU", "Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;", "Lkotlinx/atomicfu/AtomicBoolean;", "kotlin.jvm.PlatformType", "atomicfu"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public AtomicBoolean(boolean z2, TraceBase trace) {
        Intrinsics.m151744j(trace, "trace");
        this.trace = trace;
        this._value = z2 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m158214a(boolean expect, boolean update) {
        TraceBase traceBase;
        boolean zCompareAndSet = f180643c.compareAndSet(this, expect ? 1 : 0, update ? 1 : 0);
        if (zCompareAndSet && (traceBase = this.trace) != TraceBase.None.f180656a) {
            traceBase.mo158241a("CAS(" + expect + ", " + update + ')');
        }
        return zCompareAndSet;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m158215b() {
        return this._value != 0;
    }

    /* JADX INFO: renamed from: c */
    public final void m158216c(boolean z2) {
        this._value = z2 ? 1 : 0;
        TraceBase traceBase = this.trace;
        if (traceBase != TraceBase.None.f180656a) {
            traceBase.mo158241a("set(" + z2 + ')');
        }
    }

    public String toString() {
        return String.valueOf(m158215b());
    }
}
