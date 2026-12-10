package androidx.compose.runtime.snapshots;

import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u000b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/runtime/snapshots/NestedMutableSnapshot;", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "", "id", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "invalid", "Lkotlin/Function1;", "", "", "readObserver", "writeObserver", "parent", "<init>", "(ILandroidx/compose/runtime/snapshots/SnapshotIdSet;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/snapshots/MutableSnapshot;)V", "V", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "E", "()Landroidx/compose/runtime/snapshots/SnapshotApplyResult;", "s", "Landroidx/compose/runtime/snapshots/MutableSnapshot;", "getParent", "()Landroidx/compose/runtime/snapshots/MutableSnapshot;", "", "t", "Z", "deactivated", "runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NestedMutableSnapshot extends MutableSnapshot {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final MutableSnapshot parent;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private boolean deactivated;

    public NestedMutableSnapshot(int i3, SnapshotIdSet snapshotIdSet, Function1 function1, Function1 function2, MutableSnapshot mutableSnapshot) {
        super(i3, snapshotIdSet, function1, function2);
        this.parent = mutableSnapshot;
        mutableSnapshot.mo16598m(this);
    }

    /* JADX INFO: renamed from: V */
    private final void m16635V() {
        if (this.deactivated) {
            return;
        }
        this.deactivated = true;
        this.parent.mo16599n(this);
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot
    /* JADX INFO: renamed from: E */
    public SnapshotApplyResult mo16593E() {
        Map mapM16722R;
        if (this.parent.getApplied() || this.parent.getDisposed()) {
            return new SnapshotApplyResult.Failure(this);
        }
        MutableScatterSet modified = getModified();
        int id = getId();
        if (modified != null) {
            MutableSnapshot mutableSnapshot = this.parent;
            mapM16722R = SnapshotKt.m16722R(mutableSnapshot, this, mutableSnapshot.getInvalid());
        } else {
            mapM16722R = null;
        }
        synchronized (SnapshotKt.m16713I()) {
            try {
                SnapshotKt.m16744g0(this);
                if (modified == null || modified.get_size() == 0) {
                    m16650b();
                } else {
                    SnapshotApplyResult snapshotApplyResultM16620K = m16620K(this.parent.getId(), mapM16722R, this.parent.getInvalid());
                    if (!Intrinsics.m151739e(snapshotApplyResultM16620K, SnapshotApplyResult.Success.f25762a)) {
                        return snapshotApplyResultM16620K;
                    }
                    MutableScatterSet modified2 = this.parent.getModified();
                    if (modified2 != null) {
                        modified2.m2536j(modified);
                    } else {
                        this.parent.mo16626R(modified);
                        mo16626R(null);
                    }
                }
                if (this.parent.getId() < id) {
                    this.parent.m16614D();
                }
                MutableSnapshot mutableSnapshot2 = this.parent;
                mutableSnapshot2.mo16659v(mutableSnapshot2.getInvalid().m16698j(id).m16697h(getPreviousIds()));
                this.parent.m16621L(id);
                this.parent.m16623N(m16660y());
                this.parent.m16622M(getPreviousIds());
                this.parent.m16624O(getPreviousPinnedSnapshots());
                Unit unit = Unit.f175455a;
                m16625Q(true);
                m16635V();
                return SnapshotApplyResult.Success.f25762a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.compose.runtime.snapshots.MutableSnapshot, androidx.compose.runtime.snapshots.Snapshot
    /* JADX INFO: renamed from: d */
    public void mo16597d() {
        if (getDisposed()) {
            return;
        }
        super.mo16597d();
        m16635V();
    }
}
