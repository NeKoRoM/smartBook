package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\r\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0000H&¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0011\u001a\u00020\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0016\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\t\"\u0004\b\u0015\u0010\u0007¨\u0006\u0017"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/StateRecord;", "", "<init>", "()V", "value", "", "c", "(Landroidx/compose/runtime/snapshots/StateRecord;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/runtime/snapshots/StateRecord;", "", "a", "I", "f", "()I", "h", "(I)V", "snapshotId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/snapshots/StateRecord;", "e", "g", "next", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public abstract class StateRecord {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private int snapshotId = SnapshotKt.m16712H().getId();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private StateRecord next;

    /* JADX INFO: renamed from: c */
    public abstract void mo7979c(StateRecord value);

    /* JADX INFO: renamed from: d */
    public abstract StateRecord mo7980d();

    /* JADX INFO: renamed from: e, reason: from getter */
    public final StateRecord getNext() {
        return this.next;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getSnapshotId() {
        return this.snapshotId;
    }

    /* JADX INFO: renamed from: g */
    public final void m16874g(StateRecord stateRecord) {
        this.next = stateRecord;
    }

    /* JADX INFO: renamed from: h */
    public final void m16875h(int i3) {
        this.snapshotId = i3;
    }
}
