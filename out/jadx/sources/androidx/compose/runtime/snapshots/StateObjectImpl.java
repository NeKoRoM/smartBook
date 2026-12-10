package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.AtomicInt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/StateObjectImpl;", "Landroidx/compose/runtime/snapshots/StateObject;", "<init>", "()V", "Landroidx/compose/runtime/snapshots/ReaderKind;", "reader", "", "z", "(I)V", "", "y", "(I)Z", "Landroidx/compose/runtime/AtomicInt;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/AtomicInt;", "readerKind", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class StateObjectImpl implements StateObject {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AtomicInt readerKind = new AtomicInt(0);

    @Override // androidx.compose.runtime.snapshots.StateObject
    /* JADX INFO: renamed from: k */
    public /* synthetic */ StateRecord mo7970k(StateRecord stateRecord, StateRecord stateRecord2, StateRecord stateRecord3) {
        return AbstractC1433c.m16894a(this, stateRecord, stateRecord2, stateRecord3);
    }

    /* JADX INFO: renamed from: y */
    public final boolean m16870y(int reader) {
        return (reader & ReaderKind.m16641a(this.readerKind.get())) != 0;
    }

    /* JADX INFO: renamed from: z */
    public final void m16871z(int reader) {
        int iM16641a;
        do {
            iM16641a = ReaderKind.m16641a(this.readerKind.get());
            if ((iM16641a & reader) != 0) {
                return;
            }
        } while (!this.readerKind.compareAndSet(iM16641a, ReaderKind.m16641a(iM16641a | reader)));
    }
}
